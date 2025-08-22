package formBackend.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import org.springframework.data.mongodb.core.mapping.Document;
import jakarta.persistence.Id;
import lombok.Data;

@Document(collection = "devices")
@Data
public class Device {
    @Id
    private String id;

    private String componentName;
    private String ipAddress;
    private String macAddress;
    private String type; // Physical or Virtual
    private String location;
    private String status;
    private String manufacturer;
    private String serialNumber;
}

