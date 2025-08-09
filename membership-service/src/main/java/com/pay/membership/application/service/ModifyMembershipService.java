package com.pay.membership.application.service;

import javax.transaction.Transactional;

import org.springframework.stereotype.Service;

import com.pay.membership.adapter.out.persistence.MembershipJpaEntity;
import com.pay.membership.adapter.out.persistence.MembershipMapper;
import com.pay.membership.application.port.in.ModifyMembershipCommand;
import com.pay.membership.application.port.in.ModifyMembershipUseCase;
import com.pay.membership.application.port.out.ModifyMembershipPort;
import com.pay.membership.domain.Membership;

import lombok.RequiredArgsConstructor;

@Transactional
@RequiredArgsConstructor
@Service
public class ModifyMembershipService implements ModifyMembershipUseCase {

	private final MembershipMapper membershipMapper;
	private final ModifyMembershipPort modifyMembershipPort;

	@Override
	public Membership modifyMembership(ModifyMembershipCommand command) {
		MembershipJpaEntity jpaEntity = modifyMembershipPort.modifyMembership(
			new Membership.MembershipId(command.getMembershipId()),
			new Membership.MembershipName(command.getName()),
			new Membership.MembershipEmail(command.getEmail()),
			new Membership.MembershipAddress(command.getEmail()),
			new Membership.MembershipIsValid(command.isValid()),
			new Membership.MembershipIsCorp(command.isCorp())
		);
		return membershipMapper.mapToDomainEntity(jpaEntity);
	}
}
