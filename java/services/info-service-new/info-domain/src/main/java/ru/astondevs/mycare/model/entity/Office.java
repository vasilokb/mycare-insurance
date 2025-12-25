package ru.astondevs.mycare.model.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Objects;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.proxy.HibernateProxy;
import org.hibernate.type.SqlTypes;
import ru.astondevs.mycare.model.enums.WorkDays;


@Entity
@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Office {

  /**
   * ID офиса
   */
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID officeId;

  /**
   * Наименование филиала
   */
  @Column(nullable = false)
  private String officeName;

  /**
   * ID города
   */
  @ManyToOne
  @JoinColumn(name = "city_id", nullable = false)
  private City city;

  /**
   * Название улицы
   */
  @Column(nullable = false)
  private String street;

  /**
   * Номер дома
   */
  @Column(nullable = false, length = 10)
  private String houseNumber;

  /**
   * Номер корпуса или строения
   */
  @Column(nullable = false, length = 10)
  private String buildNumber;

  /**
   * Номер этажа
   */
  @Column(nullable = false, length = 10)
  private String floor;

  /**
   * Номер офиса
   */
  @Column(nullable = false, length = 10)
  private String apartmentNumber;

  /**
   * Географическая широта
   */
  @Column(nullable = false, length = 10)
  @Max(90)
  @Min(-90)
  private Double geoLat;

  /**
   * Географическая долгота
   */
  @Column(nullable = false, length = 10)
  @Max(180)
  @Min(-180)
  private Double geoLon;

  /**
   * Код страны
   */
  @Column(nullable = false)
  private String countryCode;

  /**
   * Номер телефона
   */
  @Column(nullable = false, length = 10)
  private String phoneNumber;

  /**
   * Электронная почта
   */
  @Column(nullable = false)
  private String email;

  /**
   * Дни работы
   */
  @Column(nullable = false)
  @JdbcTypeCode(SqlTypes.NAMED_ENUM)
  private WorkDays workDays;

  /**
   * Ссылка на фото офиса
   */
  private String photoUrl;

  /**
   * Время начала работы в будние дни
   */
  @Column(nullable = false)
  private LocalTime startTimeWeekday;

  /**
   * Время окончания работы в будние дни
   */
  @Column(nullable = false)
  private LocalTime endTimeWeekday;

  /**
   * Время начала обеденного перерыва в будние дни
   */
  private LocalTime lunchStartWeekday;

  /**
   * Время окончания обеденного перерыва в будние дни
   */
  private LocalTime lunchEndWeekday;

  /**
   * Время начала работы в выходные дни
   */
  private LocalTime startTimeWeekend;

  /**
   * Время окончания работы в выходные дни
   */
  private LocalTime endTimeWeekend;

  /**
   * Время начала обеденного перерыва в выходные дни
   */
  private LocalTime lunchStartWeekend;

  /**
   * Время окончания обеденного перерыва в выходные дни
   */
  private LocalTime lunchEndWeekend;

  /**
   * Дата и время создания офиса
   */
  @CreationTimestamp
  @Column(nullable = false)
  private LocalDateTime createdAt;

  /**
   * Дата и время последнего обновления офиса
   */
  @UpdateTimestamp
  @Column(nullable = false)
  private LocalDateTime updatedAt;

  @Override
  public final boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || this.getClass() != o.getClass()) {
      return false;
    }
    Class<?> oEffectiveClass =
        o instanceof HibernateProxy proxy ? proxy.getHibernateLazyInitializer()
            .getPersistentClass() : o.getClass();
    Class<?> thisEffectiveClass =
        this instanceof HibernateProxy proxy ? proxy.getHibernateLazyInitializer()
            .getPersistentClass() : this.getClass();
    if (thisEffectiveClass != oEffectiveClass) {
      return false;
    }
    Office office = (Office) o;
    return getOfficeId() != null && Objects.equals(getOfficeId(), office.getOfficeId());
  }

  @Override
  public final int hashCode() {
    return this instanceof HibernateProxy proxy ? proxy.getHibernateLazyInitializer()
        .getPersistentClass().hashCode() : getClass().hashCode();
  }
}
