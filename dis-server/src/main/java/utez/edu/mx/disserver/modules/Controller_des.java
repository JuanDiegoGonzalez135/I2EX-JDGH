package utez.edu.mx.disserver.modules;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import utez.edu.mx.disserver.Utils.APIResponse;

@RestController
@CrossOrigin("*")
@RequestMapping("/api/descuento/")
public class Controller_des {
    @Autowired
    private Service_des serviceDes;

    @PostMapping()
    public ResponseEntity<APIResponse> descuento(@RequestBody DTODes dtoDes){
        APIResponse response = serviceDes.Descuento(dtoDes);
        return new ResponseEntity<>(response, response.getStatus());
    }
}
