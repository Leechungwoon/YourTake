package yourtake.domain.notification.entity;

import jakarta.persistence.*;
import lombok.*;
import yourtake.domain.user.entity.User;

import java.time.LocalDateTime;

@Entity
@Table(name = "notification_settings")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class NotificationSetting {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private Boolean notifyBeforeMatch;

    @Column(nullable = false)
    private Boolean notifyMatchStart;

    @Column(nullable = false)
    private Boolean notifyGoal;

    @Column(nullable = false)
    private Boolean notifyCard;

    @Column(nullable = false)
    private Boolean notifySubstitution;

    @Column(nullable = false)
    private Boolean notifyMatchEnd;

    @Column(nullable = false)
    private String notifyMethod;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}
