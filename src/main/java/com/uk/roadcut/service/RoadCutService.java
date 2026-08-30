package com.uk.roadcut.service;

import java.util.List;

import com.uk.roadcut.dto.RoadCutRequestRecord;
import com.uk.roadcut.dto.Tenant;
import com.uk.roadcut.model.RoadCutApprovalResponse;
import com.uk.roadcut.model.RoadCutRequestResponse;

public interface RoadCutService {

	public Double getApplicationFee(RoadCutRequestRecord req);

	public RoadCutRequestResponse createRoadCutApplicatin(RoadCutRequestRecord req);

	public RoadCutApprovalResponse procesRoadCutApplicatinApproval(Tenant req, Integer applicationId);

	public List<RoadCutRequestResponse> getAppliationList(Tenant req);

}
