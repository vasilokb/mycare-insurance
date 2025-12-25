package ru.astondevs.mycare.model.entity;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;
import ru.astondevs.mycare.model.enums.BlockTimeout;
import ru.astondevs.mycare.model.enums.Operation;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table("block")
public class Block {
    @Id
    @Column("block_id")
    private UUID blockId;

    @Column("user_id")
    private UUID userId;

    @Column("feedback_id")
    private UUID feedbackId;

    @Column("operation")
    private Operation operation;

    @Column("operation_datetime")
    private LocalDateTime operationDatetime;

    @Column("insurance_specialist_id")
    private UUID moderatorId;

    @Column("block_reason")
    private String blockReason;

    @Column("block_timeout")
    private BlockTimeout blockTimeout;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Block)) return false;
        Block block = (Block) o;
        return Objects.equals(blockId, block.blockId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(blockId);
    }

    @Override
    public String toString() {
        return "Block{id=" + blockId + ", userId=" + userId + ", operation=" + operation + "}";
    }
}
