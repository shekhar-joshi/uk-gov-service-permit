package com.uk.roadcut.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.uk.roadcut.constant.ApplicantType;
import com.uk.roadcut.dto.RoadCutRequestRecord;
import com.uk.roadcut.dto.Tenant;
import com.uk.roadcut.model.ApiResponse;
import com.uk.roadcut.model.RoadCutApprovalResponse;
import com.uk.roadcut.model.RoadCutRequestResponse;
import com.uk.roadcut.service.RoadCutService;

import lombok.AllArgsConstructor;

@CrossOrigin(origins = "http://localhost:4200", allowCredentials = "true")
@RestController
@AllArgsConstructor
@RequestMapping("//rcp/v1")
public class RoadCutRequestContoller {

	private RoadCutService roadCutService;

	@PostMapping("/_create")
		public ResponseEntity<ApiResponse> createRoadCutApplicatin(@RequestBody RoadCutRequestRecord req) {
		RoadCutRequestResponse res = roadCutService.createRoadCutApplicatin(req);
		ApiResponse<RoadCutRequestResponse> response = new ApiResponse<>("success", "User Application submit successfully", res,
				null);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	@PostMapping("/_calculate")
	public ResponseEntity<ApiResponse> getRoadCutFee(@RequestBody RoadCutRequestRecord req) {
		Double fee = roadCutService.getApplicationFee(req);
		ApiResponse<Double> response = new ApiResponse<>("success", "Fee Detials fetcged successfully", fee, null);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	@PostMapping("/_action")
  //@PreAuthorize("hasAuthority('ROLE_VERIFIER', 'ROLE_APPROVER'')")
	public ResponseEntity<ApiResponse> procesRoadCutApplicationApproval(@RequestBody Integer id) {
		// this object will baked by the request header key values data like jwt token payload  
		Tenant tenant = new Tenant(ApplicantType.VERIFIER, 11);
		RoadCutApprovalResponse res = roadCutService.procesRoadCutApplicatinApproval(tenant, id);
		ApiResponse<RoadCutApprovalResponse> response = new ApiResponse<>("success", "Approval flow initiated.", res,
				null);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	@PostMapping("/_search")
	public ResponseEntity<ApiResponse> searchSubmittedpplication(@RequestBody Tenant req) {
		List<RoadCutRequestResponse> res = roadCutService.getAppliationList(req);
		ApiResponse<List<RoadCutRequestResponse>> response = new ApiResponse<>("success", "User application list successfully", res,
				null);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

}