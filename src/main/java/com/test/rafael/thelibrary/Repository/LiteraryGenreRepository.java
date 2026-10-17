package com.test.rafael.thelibrary.Repository;

import com.test.rafael.thelibrary.Entity.LiteraryGenre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LiteraryGenreRepository extends JpaRepository<LiteraryGenre, Long> {
}
