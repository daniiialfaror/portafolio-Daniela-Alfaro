package portafolio_DanielaA.domain;
import jakarta.persistence.*; import jakarta.validation.constraints.*; import java.io.Serializable; import lombok.Data;
@Data @Entity @Table(name="constante") public class Constante implements Serializable {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @Column(name="id_constante") private Integer idConstante;
 @Column(name="atributo",nullable=false,unique=true,length=50) @NotBlank @Size(max=50) private String atributo;
 @Column(name="valor",length=1024) @Size(max=1024) private String valor;
}
