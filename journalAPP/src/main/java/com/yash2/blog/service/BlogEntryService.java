package com.yash2.blog.service;

import com.yash2.blog.entity.BlogEntry;
import com.yash2.blog.repository.BlogEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BlogEntryService {

    @Autowired
    private BlogEntryRepository blogEntryRepository;

    public static Optional<BlogEntry> findbyId(ObjectId myId) {
        return null;
    }

    public void saveEntry(BlogEntry blogEntry) {
        blogEntryRepository.save(blogEntry);
    }

    public List<BlogEntry> getAll() {
        return blogEntryRepository.findAll();
    }

    public Optional<BlogEntry> findById(ObjectId id) {
        return blogEntryRepository.findById(id);
    }

    public void deleteById(ObjectId id) {
        blogEntryRepository.deleteById(id);
    }
}