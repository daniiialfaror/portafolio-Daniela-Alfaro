package portafolio_DanielaA.domain;
import jakarta.persistence.*; import jakarta.validation.constraints.*; import java.io.Serializable; import java.util.*; import lombok.Data;
@Data @Entity @Table(name="usuario") public class Usuario implements Serializable {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @Column(name="id_usuario") private Integer idUsuario;
 @Column(name="username",nullable=false,unique=true,length=30) @NotBlank @Size(max=30) private String username;
 @Column(name="password",nullable=false,length=255) @NotBlank private String password;
 @Column(name="nombre",length=50) private String nombre;
 @Column(name="apellidos",length=50) private String apellidos;
 @Column(name="correo",length=75) private String correo;
 @Column(name="telefono",length=20) private String telefono;
 @Column(name="ruta_imagen",length=1024) private String rutaImagen;
 @Column(name="activo") private Boolean activo=true;
 @ManyToMany(fetch=FetchType.EAGER)
 @JoinTable(name="usuario_rol",joinColumns=@JoinColumn(name="id_usuario"),inverseJoinColumns=@JoinColumn(name="id_rol"))
 private Set<Rol> roles=new HashSet<>();
}
