package com.multi.board.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PageRequest {
    private int page = 1;
    private int size = 10;
    private String type;
    private String keyword;

    public int getOffset() {
        return (page - 1) * size;
    }
}
