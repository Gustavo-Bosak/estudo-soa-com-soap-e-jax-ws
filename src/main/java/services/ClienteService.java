package services;

import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import entity.Cliente;

@WebService
public interface ClienteService {
    String buscarCliente (@WebParam(name="cliente") Cliente cliente);
}
