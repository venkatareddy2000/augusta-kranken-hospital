package com.augusta.kranken.hospital.enums;

public enum ServiceName {

	BLOOD_TEST(Category.LAB_TEST), BIOCHEMISTRY(Category.LAB_TEST), MICROBIOLOGY(Category.LAB_TEST),

	X_RAY(Category.RADIOLOGY), MRI_SCAN(Category.RADIOLOGY),

	MEDICINE(Category.PHARMACY),

	OP_CONSULTATION(Category.OP_CONSULTATION);

	private final Category category;

	ServiceName(Category category) {
		this.category = category;
	}

	public Category getCategory() {
		return category;
	}
}
