package com.uk.roadcut.constant;

import java.util.EnumSet;

public enum ApprovalStatus {

	APPLIED(1, "Applied"), VERIFY(2, "Verify"), PENDING_APPROVAL(3, "Pending_Approval"), APPROVE(4, "Approved"),
	REJECT(5, "Reject"), CANCEL(6, "Cancel");

	private final int code;
	private final String description;

	private ApprovalStatus(int code, String description) {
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
