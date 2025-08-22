public class ContaBancaria {

    private double saldo;

    private double chequeEspecialUsado;

    private double limiteChequeEspecial;


    public ContaBancaria(double saldo, double limiteChequeEspecial){
        this.saldo = saldo;
        this.limiteChequeEspecial = limiteChequeEspecial;
    }

    public ContaBancaria(double deposito){
        this.saldo = deposito;
        
        if(saldo <= 500){
            limiteChequeEspecial = 50;
        }else{
            limiteChequeEspecial = saldo * 0.5;
        }
    }

    public double consultarSaldo(){
        return saldo;
    }

    public double consultarChequeespecial(){
        return limiteChequeEspecial - chequeEspecialUsado;
    }
    

    public void depositar(double deposito){
        if(chequeEspecialUsado > 0){
            double taxa = chequeEspecialUsado * 0.2;
            double divida = chequeEspecialUsado + taxa;

            if (deposito >= divida) {
                deposito -= divida;
                chequeEspecialUsado = 0;
            } else{
                double dividaRestante = deposito / divida;
                chequeEspecialUsado -= chequeEspecialUsado * dividaRestante;
            }
        }
        saldo += deposito;
    }

    public boolean usoChequeEspecial(){
        return chequeEspecialUsado > 0;
    }

    public boolean sacar(double saque){
        if(saldo >= saque){
            saldo -= saque;
            return true;
        } else{
            double valorTotalDisponivel = saldo + (limiteChequeEspecial - chequeEspecialUsado);
            if (valorTotalDisponivel >= saque) {
                double dividaCheque = saque - saldo;
                saldo = 0;
                chequeEspecialUsado += dividaCheque;
                return true;
            }else{
                return false;     
            }
        }
    }

    public boolean pagarBoleto(double valor){
        if(saldo >= valor){
            saldo -= valor;
            return true;
        } else{
            double valorTotalDisponivel = saldo + (limiteChequeEspecial - chequeEspecialUsado);
            if (valorTotalDisponivel >= valor) {
                valorTotalDisponivel -= valor;
                double dividaCheque = valor - saldo;
                saldo = 0;
                chequeEspecialUsado += dividaCheque;
                return true;
            }else{
                return false;             
            }
        }
    }





}
