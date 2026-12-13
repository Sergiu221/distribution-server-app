package com.distribution.dtos;

import java.util.List;

public record HallDto(int id, String name, int size, int utilizableSize, List<CandidateDto> listCandidates) {
}
