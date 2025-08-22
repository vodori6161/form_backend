package formBackend.controller;


import formBackend.model.Device;
import formBackend.repository.DeviceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class DeviceController {

    @Autowired
    private DeviceRepository deviceRepository;

    @PostMapping("/addDevice")
    public Device addDevice(@RequestBody Device device){
        return deviceRepository.save(device);
    }


}
