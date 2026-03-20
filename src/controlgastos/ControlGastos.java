package controlgastos;

import dao.GastoDAO;
import modelo.Gasto;
import java.util.Date;

public class ControlGastos {

    public static void main(String[] args) {
        GastoDAO dao = new GastoDAO();

        dao.insertar(new Gasto("Comida", 15000, new Date()));
        dao.listar();
        dao.actualizar(1, "Transporte", 10000);
        dao.eliminar(1);
    }
}