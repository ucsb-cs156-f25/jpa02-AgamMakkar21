package edu.ucsb.cs156.spring.hello;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TeamTest {

    Team team;

    @BeforeEach
    public void setup() {
        team = new Team("test-team");    
    }

    @Test
    public void getName_returns_correct_name() {
       assert(team.getName().equals("test-team"));
    }

    @Test
    public void toString_returns_correct_string() {
        assertEquals("Team(name=test-team, members=[])", team.toString());
    }

    // Case 1: same object -> equals should be true
    @Test
    public void equals_same_object() {
        assertTrue(team.equals(team));
    }

    // Case 2: different class (and null) -> equals should be false
    @Test
    public void equals_different_class_and_null() {
        assertFalse(team.equals("not-a-team"));
        assertFalse(team.equals(null));
    }

    // Case 3: cover the two parts of the && in equals():
    //  - same name but different members -> false
    //  - different name but same members -> false
    //  - same name and same members -> true
    @Test
    public void equals_name_and_members_variations() {
        // same name, different members
        Team other1 = new Team("test-team");
        other1.addMember("alice");
        assertFalse(team.equals(other1));

        // different name, same members (both empty)
        Team other2 = new Team("other-team");
        assertFalse(team.equals(other2));

        // same name, same members -> true
        Team other3 = new Team("test-team");
        assertTrue(team.equals(other3));
    }
   
    // Implementation-specific test to lock in the current hashCode behavior.
    // This intentionally depends on the concrete implementation of hashCode()
    // (name.hashCode() | members.hashCode()) to prevent a mutation that
    // changes the formula from surviving. This over-specifies behavior and
    // may need updating if the implementation is intentionally changed.
    @Test
    public void hashCode_specific_value_for_foo_bar() {
        Team t = new Team();
        t.setName("foo");
        t.addMember("bar");

        int result = t.hashCode();
        int expectedResult = 130294; // computed from "foo".hashCode() | ["bar"].hashCode()

        assertEquals(expectedResult, result);
    }

}
