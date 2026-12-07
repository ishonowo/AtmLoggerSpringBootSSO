package com.infinity.app.service;

import static org.springframework.ldap.query.LdapQueryBuilder.query;

import java.util.Comparator;
import java.util.List;
import javax.naming.NamingException;
import javax.naming.directory.Attribute;
import javax.naming.directory.Attributes;
import org.springframework.ldap.core.LdapTemplate;
import org.springframework.ldap.query.ContainerCriteria;
import org.springframework.ldap.query.SearchScope;
import org.springframework.stereotype.Service;

import com.infinity.app.dto.LdapUserDto;

@Service
public class LdapUserService {

    private static final String USERS_BASE = "ou=users";

    private final LdapTemplate ldapTemplate;

    public LdapUserService(LdapTemplate ldapTemplate) {
        this.ldapTemplate = ldapTemplate;
    }

    public List<LdapUserDto> findContacts(String q) {
        String term = q == null ? "" : q.trim();

        ContainerCriteria criteria = query()
                .base(USERS_BASE)
                .searchScope(SearchScope.ONELEVEL)
                .countLimit(100)
                .attributes("cn", "sn", "mail", "telephoneNumber")
                .where("objectClass").is("inetOrgPerson")
                .and("mail").isPresent()
                .and("telephoneNumber").isPresent();

        if (!term.isEmpty()) {
        	criteria = criteria.and("cn").like("*" + term + "*");
        }

        return ldapTemplate
                .search(criteria, (Attributes a) -> new LdapUserDto(
                		attr(a, "cn"), attr(a, "sn"), attr(a, "mail"), attr(a, "telephoneNumber")))
                .stream()
                .sorted(Comparator.comparing(LdapUserDto::firstName, String.CASE_INSENSITIVE_ORDER))
                .toList();
    }

    private static String attr(Attributes attrs, String id) throws NamingException {
        Attribute a = attrs.get(id);
        return a == null ? "" : String.valueOf(a.get());
    }
}