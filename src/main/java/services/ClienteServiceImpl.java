package services;

import entity.Cliente;

public class ClienteServiceImpl implements ClienteService {
    @Override
    public String buscarCliente(Cliente cliente) {
        return (
            "\nDADOS DO CLIENTE" +
            "\n----------------------" +
            cliente
        );
    }
}
