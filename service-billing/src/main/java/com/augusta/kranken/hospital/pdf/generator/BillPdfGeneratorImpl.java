package com.augusta.kranken.hospital.pdf.generator;

import java.io.ByteArrayOutputStream;
import java.util.List;

import org.springframework.stereotype.Component;

import com.augusta.kranken.hospital.dto.BillItemPdfData;
import com.augusta.kranken.hospital.dto.BillPdfData;
import com.augusta.kranken.hospital.dto.HospitalPdfData;
import com.augusta.kranken.hospital.dto.PatientPdfData;
import com.augusta.kranken.hospital.enums.Gender;
import com.itextpdf.kernel.colors.ColorConstants;
import com.itextpdf.kernel.colors.DeviceRgb;
import com.itextpdf.kernel.geom.PageSize;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.kernel.pdf.canvas.draw.SolidLine;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.borders.Border;
import com.itextpdf.layout.borders.SolidBorder;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.LineSeparator;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.element.Text;
import com.itextpdf.layout.properties.TextAlignment;
import com.itextpdf.layout.properties.UnitValue;
import com.itextpdf.layout.properties.VerticalAlignment;

@Component
public class BillPdfGeneratorImpl implements PdfGenerator {

	private static final DeviceRgb COLOR_BORDER = new DeviceRgb(0xBB, 0xBB, 0xBB);
	private static final DeviceRgb COLOR_LIGHT_GRAY = new DeviceRgb(0xF5, 0xF5, 0xF5);
	private static final DeviceRgb COLOR_DARK = new DeviceRgb(0x11, 0x11, 0x11);
	private static final DeviceRgb COLOR_GREEN = new DeviceRgb(0x1A, 0x7A, 0x3A);

	private static final float MARGIN = 28f;
	private static final float LEFT_RATIO = 0.48f;
	private static final float RIGHT_RATIO = 0.52f;

	@Override
	public byte[] generateBillPdf(BillPdfData billPdfData) {
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		PdfWriter writer = new PdfWriter(out);
		PdfDocument pdfDocument = new PdfDocument(writer);
		Document document = new Document(pdfDocument, PageSize.A4);

		document.setMargins(MARGIN, MARGIN, MARGIN, MARGIN);

		addTopRule(document);
		addHospitalHeader(document, billPdfData.getHospital());
		addBillReceiptBanner(document);
		addInfoBlock(document, billPdfData);
		addItemsTable(document, billPdfData.getItems());
		addTotals(document, billPdfData);
		addAmountInWords(document, billPdfData);
		addBottomRule(document);
		addFooter(document, billPdfData.getHospital());

		document.close();
		return out.toByteArray();
	}

	private void addTopRule(Document document) {
		LineSeparator line = new LineSeparator(new SolidLine(0.8f));
		line.setMarginBottom(10f);
		document.add(line);
	}

	private LineSeparator lightRule(float marginTop, float marginBottom) {
		LineSeparator line = new LineSeparator(new SolidLine(0.5f));
		line.setMarginTop(marginTop);
		line.setMarginBottom(marginBottom);
		return line;
	}

	private void addBottomRule(Document document) {
		document.add(lightRule(10f, 10f));
	}

	private void addHospitalHeader(Document document, HospitalPdfData hospital) {
		document.add(new Paragraph(nullSafe(hospital.getName())).setBold().setFontSize(18f)
				.setTextAlignment(TextAlignment.CENTER).setMarginBottom(3f));

		String contact = nullSafe(hospital.getAddress()) + "  |  Tel: " + nullSafe(hospital.getPhone()) + "  |  "
				+ nullSafe(hospital.getEmail());

		document.add(
				new Paragraph(contact).setFontSize(7.5f).setTextAlignment(TextAlignment.CENTER).setMarginBottom(2f));

		document.add(new Paragraph("License No: " + nullSafe(hospital.getLicenseNumber())).setFontSize(7f)
				.setTextAlignment(TextAlignment.CENTER).setMarginBottom(8f));
	}

	private void addBillReceiptBanner(Document document) {
		document.add(lightRule(0f, 6f));
		document.add(new Paragraph("BILL RECEIPT").setBold().setFontSize(11f).setTextAlignment(TextAlignment.CENTER)
				.setMarginBottom(10f));
	}

	private void addInfoBlock(Document document, BillPdfData billPdfData) {
		PatientPdfData patient = billPdfData.getPatient();

		float tw = PageSize.A4.getWidth() - 2 * MARGIN;
		float leftHalf = tw * LEFT_RATIO;
		float rightHalf = tw * RIGHT_RATIO;

		float[] lw = { leftHalf * 0.30f, leftHalf * 0.70f };
		Table leftTbl = buildInfoTable(lw, new String[] { "Name", "Gender", "Phone", "Address" },
				new String[] { nullSafe(patient.getName()), buildGender(patient), nullSafe(patient.getPhone()),
						nullSafe(patient.getAddress()) });

		float[] rw = { rightHalf * 0.40f, rightHalf * 0.60f };
		Table rightTbl = buildBillTable(rw, billPdfData);

		Table outer = new Table(UnitValue.createPointArray(new float[] { leftHalf, rightHalf }))
				.setWidth(UnitValue.createPercentValue(100)).setMarginBottom(8f);

		outer.addCell(new Cell().add(sectionHeader("PATIENT DETAILS", TextAlignment.LEFT)).add(leftTbl)
				.setBorder(Border.NO_BORDER).setPaddingRight(8f).setPaddingLeft(0f).setPaddingTop(0f)
				.setPaddingBottom(3f).setVerticalAlignment(VerticalAlignment.TOP));

		outer.addCell(new Cell().add(sectionHeader("BILL DETAILS", TextAlignment.RIGHT)).add(rightTbl)
				.setBorder(Border.NO_BORDER).setPaddingLeft(8f).setPaddingRight(0f).setPaddingTop(0f)
				.setPaddingBottom(3f).setVerticalAlignment(VerticalAlignment.TOP));

		document.add(outer);
	}

	private Table buildInfoTable(float[] colWidths, String[] labels, String[] values) {
		Table table = new Table(UnitValue.createPointArray(colWidths)).setWidth(UnitValue.createPercentValue(100));

		for (int i = 0; i < labels.length; i++) {
			table.addCell(infoCell(labels[i], TextAlignment.LEFT));
			table.addCell(infoCell(values[i], TextAlignment.LEFT));
		}

		return table;
	}

	private Table buildBillTable(float[] colWidths, BillPdfData bill) {
		Table table = new Table(UnitValue.createPointArray(colWidths)).setWidth(UnitValue.createPercentValue(100));

		String[][] rows = { { "Bill No", formatBillNumber(bill.getBillId()) },
				{ "Date", bill.getBillDate() != null ? bill.getBillDate().toString() : "" },
				{ "Payment", nullSafe(bill.getPaymentMode()) }, { "Status", "PAID" } };

		for (int i = 0; i < rows.length; i++) {
			table.addCell(infoCell(rows[i][0], TextAlignment.RIGHT));

			if (i == rows.length - 1) {
				table.addCell(
						new Cell().add(new Paragraph(rows[i][1]).setFontSize(8f).setBold().setFontColor(COLOR_GREEN))
								.setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.RIGHT).setPaddingTop(2f)
								.setPaddingBottom(2f).setPaddingLeft(0f).setPaddingRight(0f));
			} else {
				table.addCell(infoCell(rows[i][1], TextAlignment.RIGHT));
			}
		}

		return table;
	}

	private Cell infoCell(String text, TextAlignment align) {
		return new Cell().add(new Paragraph(text).setFontSize(8f)).setBorder(Border.NO_BORDER).setTextAlignment(align)
				.setPaddingTop(2f).setPaddingBottom(2f).setPaddingLeft(0f).setPaddingRight(0f);
	}

	private Paragraph sectionHeader(String text, TextAlignment align) {
		return new Paragraph(text).setBold().setFontSize(8.5f).setTextAlignment(align).setMarginBottom(4f);
	}

	private void addItemsTable(Document document, List<BillItemPdfData> items) {
		float tw = PageSize.A4.getWidth() - 2 * MARGIN;
		float[] colPct = { 0.04f, 0.42f, 0.09f, 0.225f, 0.225f };
		float[] colW = new float[colPct.length];

		for (int i = 0; i < colPct.length; i++) {
			colW[i] = tw * colPct[i];
		}

		Table table = new Table(UnitValue.createPointArray(colW)).setWidth(UnitValue.createPercentValue(100))
				.setMarginTop(6f).setMarginBottom(0f);

		String[] hTexts = { "#", "Description", "Qty", "Unit Price", "Total" };
		TextAlignment[] hAligns = { TextAlignment.CENTER, TextAlignment.LEFT, TextAlignment.CENTER, TextAlignment.RIGHT,
				TextAlignment.RIGHT };

		for (int i = 0; i < hTexts.length; i++) {
			table.addHeaderCell(new Cell().add(new Paragraph(hTexts[i]).setBold().setFontSize(8f))
					.setBackgroundColor(COLOR_LIGHT_GRAY).setPadding(5f).setTextAlignment(hAligns[i])
					.setBorder(new SolidBorder(COLOR_BORDER, 0.5f)));
		}

		for (int i = 0; i < items.size(); i++) {
			BillItemPdfData item = items.get(i);

			table.addCell(bodyCell(String.valueOf(i + 1), TextAlignment.CENTER));
			table.addCell(bodyCell(nullSafe(item.getService()), TextAlignment.LEFT));
			table.addCell(bodyCell(String.valueOf(item.getQuantity()), TextAlignment.CENTER));
			table.addCell(bodyCell("₹ " + fmt(item.getRate()), TextAlignment.RIGHT));
			table.addCell(bodyCell("₹ " + fmt(item.getAmount()), TextAlignment.RIGHT));
		}

		document.add(table);
	}

	private Cell bodyCell(String value, TextAlignment align) {
		return new Cell().add(new Paragraph(value).setFontSize(8f)).setPadding(5f).setTextAlignment(align)
				.setBorder(new SolidBorder(COLOR_BORDER, 0.5f)).setBackgroundColor(ColorConstants.WHITE);
	}

	private void addTotals(Document document, BillPdfData bill) {
		float tw = PageSize.A4.getWidth() - 2 * MARGIN;
		float blockW = tw * 0.32f;
		float labelW = blockW * 0.62f;
		float valueW = blockW * 0.38f;

		Table totals = new Table(UnitValue.createPointArray(new float[] { labelW, valueW })).setWidth(blockW);

		addTotalRow(totals, "Subtotal", bill.getSubTotal(), false);
		addTotalRow(totals, "GST (18%)", bill.getTax(), false);
		addTotalRow(totals, "Discount", bill.getDiscount(), false);
		addTotalRow(totals, "Total Amount", bill.getTotal(), true);

		float spacerW = tw - blockW;
		Table wrapper = new Table(UnitValue.createPointArray(new float[] { spacerW, blockW }))
				.setWidth(UnitValue.createPercentValue(100)).setMarginBottom(6f);

		wrapper.addCell(new Cell().setBorder(Border.NO_BORDER).setPadding(0));
		wrapper.addCell(new Cell().add(totals).setBorder(Border.NO_BORDER).setPadding(0));

		document.add(wrapper);
	}

	private void addTotalRow(Table table, String label, Object amount, boolean bold) {
		Paragraph lp = new Paragraph(label).setFontSize(8f);
		Paragraph vp = new Paragraph("₹ " + fmt(amount)).setFontSize(8f);

		if (bold) {
			lp.setBold();
			vp.setBold();
		}

		table.addCell(new Cell().add(lp).setPadding(4f).setBorder(new SolidBorder(COLOR_BORDER, 0.5f))
				.setBackgroundColor(bold ? COLOR_LIGHT_GRAY : ColorConstants.WHITE));

		table.addCell(new Cell().add(vp).setPadding(4f).setTextAlignment(TextAlignment.RIGHT)
				.setBorder(new SolidBorder(COLOR_BORDER, 0.5f))
				.setBackgroundColor(bold ? COLOR_LIGHT_GRAY : ColorConstants.WHITE));
	}

	private void addAmountInWords(Document document, BillPdfData bill) {
		String words = nullSafe(bill.getAmountInWords());

		if (words.isEmpty()) {
			return;
		}

		Paragraph para = new Paragraph().setFontSize(8f).setItalic().setMarginTop(4f).setMarginBottom(0f);

		para.add(new Text("Amount in words:  "));
		para.add(new Text(words).setBold());

		document.add(para);
	}

	private void addFooter(Document document, HospitalPdfData hospital) {
		float tw = PageSize.A4.getWidth() - 2 * MARGIN;
		float rightW = tw * 0.32f;
		float leftW = tw - rightW;

		Table footer = new Table(UnitValue.createPointArray(new float[] { leftW, rightW }))
				.setWidth(UnitValue.createPercentValue(100));

		Cell left = new Cell()
				.add(new Paragraph("Thank you for choosing " + nullSafe(hospital.getName())).setBold().setFontSize(8f)
						.setMarginBottom(2f))
				.add(new Paragraph("This is a computer generated bill and does not require a signature.")
						.setFontSize(7.5f).setMarginBottom(2f))
				.add(new Paragraph(
						"For queries: " + nullSafe(hospital.getEmail()) + "  |  " + nullSafe(hospital.getPhone()))
						.setFontSize(7.5f))
				.setBorder(Border.NO_BORDER).setPadding(0).setVerticalAlignment(VerticalAlignment.BOTTOM);

		Cell right = new Cell()
				.add(new Paragraph("Authorised Signatory").setFontSize(8f).setTextAlignment(TextAlignment.RIGHT)
						.setMarginTop(28f))
				.setBorder(Border.NO_BORDER).setBorderTop(new SolidBorder(COLOR_DARK, 0.5f)).setPaddingTop(4f)
				.setPaddingBottom(0f).setPaddingLeft(0f).setPaddingRight(0f)
				.setVerticalAlignment(VerticalAlignment.BOTTOM);

		footer.addCell(left);
		footer.addCell(right);

		document.add(footer);
	}

	private String buildGender(PatientPdfData patient) {
		Gender gender = patient.getGender();
		return gender != null ? gender.name() : "";
	}

	private String formatBillNumber(Object billId) {
		if (billId == null) {
			return "";
		}
		if (billId instanceof Number) {
			return String.format("BILL-2026-%05d", ((Number) billId).longValue());
		}
		return String.valueOf(billId);
	}

	private String fmt(Object value) {
		if (value instanceof Number) {
			return String.format("%,.2f", ((Number) value).doubleValue());
		}
		return String.valueOf(value);
	}

	private String nullSafe(Object value) {
		return value == null ? "" : String.valueOf(value);
	}
}