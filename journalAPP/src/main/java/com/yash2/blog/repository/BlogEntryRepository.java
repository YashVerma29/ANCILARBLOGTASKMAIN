package com.yash2.blog.repository;


import com.yash2.blog.entity.BlogEntry;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface BlogEntryRepository extends MongoRepository<BlogEntry, ObjectId> {
}
