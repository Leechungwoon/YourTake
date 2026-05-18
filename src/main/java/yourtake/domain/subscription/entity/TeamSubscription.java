package yourtake.domain.subscription.entity;

import jakarta.persistence.*;
import lombok.*;
import yourtake.domain.user.entity.User;

import java.time.LocalDateTime;

@Entity
@Table(name = "team_subscriptions")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class TeamSubscription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private Integer apiTeamId;

    @Column(nullable = false)
    private String teamName;

    private String teamLogoUrl;

    @Column(nullable = false)
    private Integer apiLeagueId;

    @Column(nullable = false)
    private String leagueName;

    @Column(nullable = false)
    private LocalDateTime createdAt;
}
