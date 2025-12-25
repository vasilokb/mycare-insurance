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
import ru.astondevs.mycare.model.enums.NewsStatus;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table("news")
public class News {
  @Id
  @Column("news_id")
  private UUID newsId;

  @Column("insurance_specialist_id")
  private UUID insuranceSpecialistId;

  @Column("publication_datetime")
  private LocalDateTime publicationDatetime;

  @Column("title")
  private String title;

  @Column("text")
  private String text;

  @Column("update_datetime")
  private LocalDateTime updateDatetime;

  @Column("status")
  private NewsStatus status;

  @Column("file")
  private String file;

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof News)) return false;
    News that = (News) o;
    return Objects.equals(newsId, that.newsId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(newsId);
  }

  @Override
  public String toString() {
    return "News{id=" + newsId + ", title='" + title + "', status=" + status + "}";
  }

}
