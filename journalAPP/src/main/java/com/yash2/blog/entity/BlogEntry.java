package com.yash2.blog.entity;

import lombok.Data;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "blog_entries")
@Data
public class BlogEntry {


    @Id
    private ObjectId id;
    private String title;
    private String content;

    private LocalDateTime date;
}

