package com.CableApp.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.Date;
import java.util.List;
import java.sql.Timestamp;
import java.time.Year;
import jakarta.persistence.Transient;

@Entity
@Table(name="cable_endpoints")
@Getter @Setter @NoArgsConstructor
public class CableEndpoint {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="cable_endpoint_id")
	private Integer cableEndpointId;
    
  	@Column(name="cable_id")
	private Integer cableId;
    
  	@Column(name="endpoint_type")
	private String endpointType;
    
  	@Column(name="device_reference")
	private String deviceReference;
    
  	@Column(name="port_reference")
	private String portReference;
    

}
