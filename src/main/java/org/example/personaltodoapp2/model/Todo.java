package org.example.personaltodoapp2.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "todo")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Data
public class Todo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "nội dung ko để trống")
    private String content;
    @FutureOrPresent(message = "ngày hạn phải trong tương lai")
    private LocalDate dueDate;
    private String status;
    private String priority;
}
