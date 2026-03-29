import java.util.Date;
import java.text.DateFormat;
import java.text.SimpleDateFormat;

public class Cuenta {
    private String codCuenta = "cta-";
    private double saldo;
    private String nombreCuentaHabiente;
    private String fechaCreacion;
    private int cantDepositosRealizados;
    private int cantRetirosExitososRealizados;
    private static int cantCuentasCreadas = 0;
    
    public Cuenta (String nombreCuentaHabiente, double pSaldo) {
        this.nombreCuentaHabiente = nombreCuentaHabiente;
        saldo = pSaldo;
        
        cantCuentasCreadas++;
        this.codCuenta = "cta-" + cantCuentasCreadas;
        
        Date fecha = new Date(System.currentTimeMillis());
        SimpleDateFormat formatoFecha = new SimpleDateFormat("dd/MM/yy HH:mm:ss");
        this.fechaCreacion = formatoFecha.format(fecha);
    }
    
    public Cuenta (double pSaldo){
        this("SIN_NOMBRE", pSaldo);
    }
    
    public void setNombreCuentaHabiente (String pNombreCuentaHabiente) {
        this.nombreCuentaHabiente = pNombreCuentaHabiente;
    }
    
    public String getCodCuenta(){
        return codCuenta;
    }
    
    public double getSaldo(){
        return saldo;
    }
    
    public double depositar(double monto){
        if (monto > 0) {
            this.saldo += monto;
            this.cantDepositosRealizados++;
        }
        return this.saldo;
    }
    
    public double retirar(double monto) {
        if (validarRetiro(monto)) {
            this.saldo -= monto;
            this.cantRetirosExitososRealizados++;
        }
        return this.saldo;
    }
    
    private boolean validarRetiro(double monto){
        return monto > 0 && monto <= this.saldo;
    }
    
    public static int getCantCuentasCreadas(){
        return cantCuentasCreadas;
    }
    
    public String toString(){
        return "Cuenta{" +
                "codCuenta='" + codCuenta + '\'' +
                ", nombreCuentaHabiente='" + nombreCuentaHabiente + '\'' +
                ", saldo=" + saldo +
                ", fechaCreacion='" + fechaCreacion + '\'' +
                ", cantDepositosRealizados=" + cantDepositosRealizados +
                ", cantRetirosExitososRealizados=" + cantRetirosExitososRealizados +
                '}';
    }
}
    
    
