package com.uk.roadcut.dto;

import java.util.Date;

import com.uk.roadcut.constant.ApplicantType;

public record Tenant(ApplicantType applicantType, Integer userId) {

}
