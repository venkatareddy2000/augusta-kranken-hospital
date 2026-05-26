package com.augusta.kranken.hospital.util;

import java.util.Locale;

import org.springframework.stereotype.Component;

import com.ibm.icu.text.RuleBasedNumberFormat;

@Component
public class AmountConverter {

	public String convertToWords(double amount) {

		long rupees = (long) amount;
		
		int paise = (int) ((amount - rupees) * 100);

		RuleBasedNumberFormat formatter = new RuleBasedNumberFormat(new Locale("en", "IN"),
				RuleBasedNumberFormat.SPELLOUT);

		String result = formatter.format(rupees) + " rupees";

		if (paise > 0) {
			result += " and " + formatter.format(paise) + " paise";
		}

		return result + " only";
	}
}
