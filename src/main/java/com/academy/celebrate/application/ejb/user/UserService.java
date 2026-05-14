package com.academy.celebrate.application.ejb.user;

import com.academy.celebrate.application.ejb.AbstractDao;
import com.academy.celebrate.application.ejb.privilege.Privilege;
import com.academy.celebrate.application.ejb.privilege.PrivilegeServiceLocal;
import com.academy.celebrate.application.ejb.town.Town;
import com.academy.celebrate.application.ejb.town.TownServiceLocal;
import com.academy.celebrate.application.servlet.user.register.RegistrationModel;
import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import jakarta.security.enterprise.identitystore.Pbkdf2PasswordHash;

import java.util.List;

@Stateless
public class UserService extends AbstractDao<User> implements UserServiceLocal {
    @PersistenceContext(unitName = "celebrationPU")
    private EntityManager entityManager;


    //Jakarta EE -već ima hash algoritam i mi ćemo samo koristiti pbkdf2PasswordHash
    @Inject
    private Pbkdf2PasswordHash pbkdf2PasswordHash;

    @Inject
    private TownServiceLocal townServiceLocal;

    @Inject
    private PrivilegeServiceLocal privilegeServiceLocal;

    public UserService() {
        super(User.class);
    }

    @Override
    protected EntityManager entityManager() {
        return entityManager;
    }

    @Override
    public User register(RegistrationModel registrationModel) {
        User user = findByUsername(registrationModel.getUsername());
        if (user != null) {
            return null;
        }
        User registrationUser = new User();
        registrationUser.setUsername(registrationModel.getUsername());
        registrationUser.setEmail(registrationModel.getEmail());
        registrationUser.setName(registrationModel.getName());
        registrationUser.setSurname(registrationModel.getSurname());
        //"Loznica[14]"
        int townId = extractTownId(registrationModel);
        Town town = townServiceLocal.find(townId);
        registrationUser.setTown(town);
        Privilege privilege = privilegeServiceLocal.find(1);//CLIENT - default privilege
        registrationUser.setPrivilege(privilege);
        // plainPassword dobiti hashiranu verziju passworda i taj hashed pass snimiti u bazu
        char[] plainPassword = registrationModel.getPlainPassword().toCharArray();
        String hashedPassword = pbkdf2PasswordHash.generate(plainPassword);
        registrationUser.setPassword(hashedPassword);

        registrationUser.setContact(registrationModel.getContact());
        registrationUser.setActive(true);
        create(registrationUser);
        return registrationUser;
    }

    /**
     * if method return null instead user that means that username or plain password is wrongly passed
     *
     * @param username
     * @param plainPassword
     * @return user
     */
    @Override
    public User login(String username, String plainPassword) {
        try {
            User user = findByUsername(username);
            if (user == null) return null;
            String hashedPassword = user.getPassword();
            char[] plainPasswordArray = plainPassword.toCharArray();
            boolean verified = pbkdf2PasswordHash.verify(plainPasswordArray, hashedPassword);
            return verified ? user : null;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private int extractTownId(RegistrationModel registrationModel) {
        String townAsText = registrationModel.getTown();
        String townIdAsText = townAsText.substring(townAsText.indexOf('[') + 1, townAsText.indexOf(']'));
        return Integer.parseInt(townIdAsText);
    }

    private User findByUsername(String username) {
        try {
            Query query = entityManager.createNamedQuery("User.findByUsername", User.class);
            query.setParameter("username", username);
            List<User> users = query.getResultList();
            return !users.isEmpty() ? users.getFirst() : null;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
