package com.splitsmart.splitsmart_api.dto;

import com.splitsmart.splitsmart_api.entity.ExpenseSplit;
import com.splitsmart.splitsmart_api.entity.GroupMember;

import java.math.BigDecimal;
import java.util.List;

public record ExpenseSplitResponse(
		Long id,
		GroupMemberResponse member,
		BigDecimal owedAmount
) {
	public static ExpenseSplitResponse fromExpenseSplit(ExpenseSplit expenseSplit) {
		if (expenseSplit == null) return null;

		return new ExpenseSplitResponse(
				expenseSplit.getId(),
				GroupMemberResponse.fromGroupMember(expenseSplit.getMember()),
				expenseSplit.getOwedAmount()
		);
	}

	public static List<ExpenseSplitResponse> fromExpenseSplits(List<ExpenseSplit> expenseSplits) {
		if (expenseSplits == null) return null;

		return expenseSplits.stream().map(ExpenseSplitResponse::fromExpenseSplit).toList();
	}
}
