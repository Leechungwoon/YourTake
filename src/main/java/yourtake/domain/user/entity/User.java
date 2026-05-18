package yourtake.domain.user.entity;

import jakarta.persistence.*;
import lombok.*;
import yourtake.common.global.BaseEntity;

@Entity
@Table(name = "users")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class User extends BaseEntity {  // ← extends BaseEntity 추가

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Role role;

    // createdAt, updatedAt 삭제 ← BaseEntity가 대신 처리

    public enum Role {
        USER, ADMIN
    }
}