package lk.randika.web.ejb.remote;

import jakarta.annotation.security.DeclareRoles;
import jakarta.annotation.security.DenyAll;
import jakarta.annotation.security.PermitAll;
import jakarta.annotation.security.RolesAllowed;
import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;

@Stateless
@DeclareRoles({"MANAGER"})
//@RolesAllowed("USER")
@PermitAll
public class UserSessionBean {

    @EJB
    private AdminSessionBean adminSessionBean;

    public void method1(){
        System.out.println("UserSessionBean: method1");
        adminSessionBean.doAction();
    }

    @RolesAllowed("ADMIN")
    public void method2(){
        System.out.println("UserSessionBean: method2");
    }

//    @PermitAll
    @DenyAll
    public void method3(){
        System.out.println("UserSessionBean: method3");
    }

}
