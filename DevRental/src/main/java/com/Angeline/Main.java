package com.Angeline;
import com.Angeline.Controller.AlquilerController;
import com.Angeline.Repository.IVehiculoRepository;
import com.Angeline.Repository.MongoVehiculoRepository;
import com.Angeline.Service.VehiculoService;
public class Main {
    public static void main(String[] args) {
        IVehiculoRepository repository = new MongoVehiculoRepository();
        VehiculoService service = new VehiculoService(repository);
        AlquilerController controller = new AlquilerController(service);
        controller.registrarVehiculo("ABC123", "For", 2021, 100.250);

    }
}
