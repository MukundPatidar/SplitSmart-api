package com.splitsmart.splitsmart_api.dto;

import com.splitsmart.splitsmart_api.utils.enums.GroupType;

public record GroupResponse(
        Long id,
        String name,
        String description,
        GroupType groupType,
        String directPairKey,
        boolean isArchived
) {}
