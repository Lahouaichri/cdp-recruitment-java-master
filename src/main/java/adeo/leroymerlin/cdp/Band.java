package adeo.leroymerlin.cdp;

import jakarta.persistence.*;
import java.util.Set;

@Entity
public class Band {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String name;

    @OneToMany(fetch = FetchType.EAGER)
    private Set<Member> members;

    public Set<Member> getMembers() {
        return members;
    }

    public void setMembers(Set<Member> members) {
        this.members = members;
    }

    public String getName() {
        return String.format("%s [%d]", this.name, this.members!=null ? this.members.size() : 0);
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean haveMemberWithQuery(String query) {
        return this.members != null && this.members.stream().anyMatch(member -> member.containQuery(query));
    }
}
