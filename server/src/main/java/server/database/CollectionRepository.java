package server.database;

import commons.Collection;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.Optional;

@Repository
public interface CollectionRepository extends JpaRepository<Collection, String> {
    Optional<Collection> findCollectionByCollectionId(Long id);
    Optional<Collection> findCollectionByName(String name);
    void deleteByName(String name);
    boolean existsByName(String name);
}
