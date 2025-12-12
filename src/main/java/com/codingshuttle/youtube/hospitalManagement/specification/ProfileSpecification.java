package com.codingshuttle.youtube.hospitalManagement.specification;

import com.codingshuttle.youtube.hospitalManagement.entity.Profile;
import org.springframework.data.jpa.domain.Specification;

public class ProfileSpecification {

    public static Specification<Profile> hasName(String name) {
        return (root, query, cb) ->
                name == null ? null :
                        cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%");
    }

    public static Specification<Profile> hasCity(String city) {
        return (root, query, cb) ->
                city == null ? null :
                        cb.equal(root.get("city"), city);
    }

    public static Specification<Profile> hasGender(String gender) {
        return (root, query, cb) ->
                gender == null ? null :
                        cb.equal(root.get("gender"), gender);
    }

    public static Specification<Profile> hasMinAge(Integer minAge) {
        return (root, query, cb) ->
                minAge == null ? null :
                        cb.greaterThanOrEqualTo(root.get("age"), minAge);
    }
}
