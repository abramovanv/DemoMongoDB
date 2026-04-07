package ru.netology.DemoMongoDB.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import ru.netology.DemoMongoDB.model.User;

@Repository
public interface UserRepository  extends MongoRepository<User, String> {
}
