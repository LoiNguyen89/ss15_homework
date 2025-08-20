package com.ra.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "questions")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Question {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long examId;

    @NotBlank(message = "không được để trống")
    @Size(max = 500, message = "Nội dung quá dài ")
    private String content;

    @NotBlank(message = "không được để trống")
    private String answerA;

    @NotBlank(message = "không được để trống")
    private String answerB;

    @NotBlank(message = "không được để trống")
    private String answerC;

    @NotBlank(message = "không được để trống")
    private String answerD;

    @NotBlank(message = "Phải chọn đáp án đúng")
    private String answerTrue;

    public Question(Long id, Long examId) {
        this.id = id;
        this.examId = examId;
    }
}
