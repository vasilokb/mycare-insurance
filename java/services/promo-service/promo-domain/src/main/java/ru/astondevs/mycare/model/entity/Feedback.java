package ru.astondevs.mycare.model.entity;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;
import ru.astondevs.mycare.model.enums.FeedbackStatus;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table("feedback")
public class Feedback {
  @Id
  @Column("feedback_id")
  private UUID feedbackId;

  @Column("is_individual")
  private Boolean isIndividual;

  @Column("user_id")
  private UUID userId;

  @Column("short_name")
  private String shortName;

  @Column("text")
  private String text;

  @Column("rating")
  private String rating;

  @Column("start_datetime")
  private LocalDateTime startDatetime;

  @Column("insurance_specialist_id")
  private UUID moderatorId;

  @Column("update_datetime")
  private LocalDateTime updateDatetime;

  @Column("ins_response")
  private String insResponse;

  @Column("status")
  private FeedbackStatus status;

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof Feedback)) return false;
    Feedback that = (Feedback) o;
    return Objects.equals(feedbackId, that.feedbackId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(feedbackId);
  }

  @Override
  public String toString() {
    return "Feedback{id=" + feedbackId + ", userId=" + userId + ", status=" + status + "}";
  }

}
