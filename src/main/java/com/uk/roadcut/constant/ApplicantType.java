package com.uk.roadcut.constant;

public enum ApplicantType {
	APPLICANT(1, "Applicant"), VERIFIER(2, "Verifier"), APPROVER(3, "Approver");

	private final int code;
	private final String description;

	private ApplicantType(int code, String description) {
		this.code = code;
		this.description = description;
	}

	public int getCode() {
		return code;
	}

	public String getDescription() {
		return description;
	}
}
