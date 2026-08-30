package com.uk.roadcut.dto;

import java.util.Date;

public record RoadCutRequestRecord(Integer userId, Integer roadType, String applicantType, Integer city, Integer length, Integer width,
		Integer days, Date startDate) {

}

