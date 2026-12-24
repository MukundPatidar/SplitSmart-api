package com.splitsmart.splitsmart_api.modules.expense.dto.response;

import com.splitsmart.splitsmart_api.modules.category.dto.response.CategoryResponse;
import com.splitsmart.splitsmart_api.modules.expense_split.dto.response.ExpenseSplitResponse;
import com.splitsmart.splitsmart_api.modules.group_member.dto.response.GroupMemberResponse;
import com.splitsmart.splitsmart_api.modules.expense.entity.Expense;
import com.splitsmart.splitsmart_api.utils.enums.SplitType;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record ExpenseResponse(
		Long id,
		GroupMemberResponse paidBy,
		GroupMemberResponse createdBy,
		CategoryResponse category,
		String title,
		BigDecimal totalAmount,
		SplitType splitType,
		LocalDate expenseDate,
		String note,
		List<ExpenseSplitResponse> expenseSplits
) {
	public static ExpenseResponse fromExpense(Expense expense) {
		if (expense == null) return null;

		return new ExpenseResponse(
				expense.getId(),
				GroupMemberResponse.fromGroupMember(expense.getPaidBy()),
				GroupMemberResponse.fromGroupMember(expense.getCreatedBy()),
				CategoryResponse.fromCategory(expense.getCategory()),
				expense.getTitle(),
				expense.getTotalAmount(),
				expense.getSplitType(),
				expense.getExpenseDate(),
				expense.getNotes(),
				ExpenseSplitResponse.fromExpenseSplits(expense.getSplits())
		);
	}

	public static List<ExpenseResponse> fromExpenses(List<Expense> expenses) {
		if (expenses == null) return null;

		return expenses.stream().map(ExpenseResponse::fromExpense).toList();
	}
}
