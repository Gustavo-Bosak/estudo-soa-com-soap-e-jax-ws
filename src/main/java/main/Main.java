package main;

import org.apache.cxf.jaxws.JaxWsServerFactoryBean;
import services.ClienteService;
import services.ClienteServiceImpl;

public class Main {
    public static void main(String[] args) {
        ClienteServiceImpl service = new ClienteServiceImpl();
        JaxWsServerFactoryBean factory = new JaxWsServerFactoryBean();

        factory.setServiceClass(ClienteService.class);
        factory.setAddress("http://localhost:8080/clientes");
        factory.setServiceBean(service);
        factory.create();
        System.out.println("Serviço publicado.");
    }
}
