package com.test.rafael.thelibrary.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tb_literary_genre")
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Builder
public class LiteraryGenre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(length = 50, nullable = false)
    private String name;
}
