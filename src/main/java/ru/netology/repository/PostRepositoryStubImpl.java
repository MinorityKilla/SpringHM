package ru.netology.repository;

import org.springframework.stereotype.Repository;
import ru.netology.model.Post;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class PostRepositoryStubImpl implements PostRepository {
    private final ConcurrentHashMap<Long, Post> repository = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(0);

    @Override
    public List<Post> all() {
        return new ArrayList<>(repository.values());
    }

    @Override
    public Optional<Post> getById(long id) {
        return Optional.ofNullable(repository.get(id));
    }

    @Override
    public Post save(Post post) {
        if (post.getId() == 0) {
            long newId = idGenerator.incrementAndGet();
            post.setId(newId);
            repository.put(newId, post);
        } else {
            repository.put(post.getId(), post);
        }
        return post;
    }

    @Override
    public void removeById(long id) {
        repository.remove(id);
    }
}