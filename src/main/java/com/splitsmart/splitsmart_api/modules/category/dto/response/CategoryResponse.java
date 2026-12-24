package com.splitsmart.splitsmart_api.modules.category.dto.response;

import com.splitsmart.splitsmart_api.modules.category.entity.Category;

import java.util.List;

public record CategoryResponse(
		Long id,
		String name,
		String icon
) {
	public static CategoryResponse fromCategory(Category category) {
		if (category == null) return null;

		return new CategoryResponse(
				category.getId(),
				category.getName(),
				category.getIcon()
		);
	}

	public static List<CategoryResponse> fromCategories(List<Category> categories) {
		if (categories == null) return null;

		return categories.stream().map(CategoryResponse::fromCategory).toList();
	}
}
