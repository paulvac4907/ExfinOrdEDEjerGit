import lombok.*;
@Data
@Setter
@Getter
public class Persona {
    String nif;
    String nombre;
   Persona (String nif, String nombre){
       this.nif=nif;
       this.nombre=nombre;
   }
}
