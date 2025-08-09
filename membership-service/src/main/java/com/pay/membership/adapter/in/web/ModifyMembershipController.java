package com.pay.membership.adapter.in.web;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.pay.common.WebAdapter;
import com.pay.membership.application.port.in.ModifyMembershipCommand;
import com.pay.membership.application.port.in.ModifyMembershipUseCase;
import com.pay.membership.domain.Membership;

import lombok.RequiredArgsConstructor;

@WebAdapter
@RestController
@RequiredArgsConstructor
class ModifyMembershipController {

	private final ModifyMembershipUseCase modifyMembershipUseCase;

	@PostMapping(path = "/membership/modify/{membershipId}")
	ResponseEntity<Membership> modifyMembershipByMemberId(@RequestBody ModifyMembershipRequest request){

		ModifyMembershipCommand command = ModifyMembershipCommand.builder()
			.membershipId(request.getMembershipId())
			.name(request.getName())
			.address(request.getAddress())
			.email(request.getEmail())
			.isValid(request.isValid())
			.isCorp(request.isCorp())
			.build();
		return ResponseEntity.ok(modifyMembershipUseCase.modifyMembership(command));
	}

}
