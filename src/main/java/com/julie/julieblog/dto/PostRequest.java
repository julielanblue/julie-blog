package com.julie.julieblog.dto;

import lombok.Data;

@Data
public class PostRequest {
    private String title;
    private String content;
    private String author;
    private String imageUrl;
    private String tags;
}
