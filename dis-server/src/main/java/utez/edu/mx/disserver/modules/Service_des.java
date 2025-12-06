package utez.edu.mx.disserver.modules;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import utez.edu.mx.disserver.Utils.APIResponse;

@Service
public class Service_des {
    public APIResponse Descuento(DTODes dtoDes){
        try {
            double d = dtoDes.getCant() * dtoDes.getDes()/100;
            double resultado = dtoDes.getCant() - d;
            return new APIResponse(resultado, false, "Exsitoso", HttpStatus.OK);
        }catch (Exception e){
            e.printStackTrace();
            return new APIResponse(true, "Ocurrio un error", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
