package lk.randika.web.ejb.remote;

import jakarta.annotation.security.DenyAll;
import jakarta.annotation.security.RolesAllowed;
import jakarta.ejb.Stateless;

@Stateless
//@RolesAllowed("ADMIN")
public class AdminSessionBean {

    @DenyAll
    public void doAction(){
        System.out.println("UserSessionBean: doAction");
    }


}
