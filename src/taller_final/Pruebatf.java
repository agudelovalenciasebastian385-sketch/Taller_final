package taller_final;


import java.awt.event.ActionEvent;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd =e.getActionCommand();
        switch (cmd) {
            // SUMAR
            case "SUMAR":
                try {double n1 =validarCampo(txtNum1,"Número 1",true);
                    double n2 = validarCampo(txtNum2,"Número 2",true);
                    txtResultadoMat.setText(formatear(n1 + n2));
                } catch (Exception ignored) {}
                break;
            // RESTAR
            case "RESTAR":
                try {
                    double n1 = validarCampo(txtNum1,"Número 1",true);
                    double n2 = validarCampo( txtNum2,"Número 2", true);
                    txtResultadoMat.setText(formatear(n1 - n2));
                } catch (Exception ignored) {}
                break;
            // MULTIPLICAR
            case "MULTIPLICAR":
                try {
                    double n1 = validarCampo(txtNum1,"Número 1",true);
                    double n2 = validarCampo(txtNum2,"Número 2",true);
                    txtResultadoMat.setText(formatear(n1 * n2));
                } catch (Exception ignored) {}
                break;
            // DIVIDIR
            case "DIVIDIR":
                try {
                    double n1 = validarCampo(txtNum1,"Número 1",true);
                    double n2 = validarCampo(txtNum2,"Número 2",true);
                    if (n2 == 0) {
                        JOptionPane.showMessageDialog(this,"No se puede dividir por cero");
                        break;
                    }
                    txtResultadoMat.setText(formatear(n1 / n2));
                } catch (Exception ignored) {}
                break;
            // CELSIUS → FAHRENHEIT
            case "C_A_F":
                try {
                    double c = validarCampo(txtTempEntrada,"Temperatura",true);
                    double f =(c * 9 / 5) + 32;
                    txtResultadoTemp.setText(formatear(c) +" °C = " +formatear(f) +" °F");
                } catch (Exception ignored) {}
                break;
            // FAHRENHEIT → CELSIUS
            case "F_A_C":
                try {
                    double f = validarCampo(txtTempEntrada,"Temperatura",true);
                    double c = (f - 32) * 5 / 9;
                    txtResultadoTemp.setText(formatear(f) +" °F = " + formatear(c) +" °C");
                } catch (Exception ignored) {}
                break;
            // USD → COP
            case "USD_A_COP":
                try {
                    double usd = validarCampo(txtMonedaEntrada,"USD",false);
                    double cop = usd * TASA_COP;
                    txtResultadoMoneda.setText(formatearMoneda(cop)+ " COP");
                } catch (Exception ignored) {}
                break;
            // COP → USD
            case "COP_A_USD":
                try {
                    double cop = validarCampo(txtMonedaEntrada,"COP",false);
                    double usd = cop / TASA_COP;
                    txtResultadoMoneda.setText(formatear(usd)+ " USD");
                } catch (Exception ignored) {}
                break;
        }
    }
    // FORMATEAR
    private String formatear(double valor) {
        if (valor == Math.floor(valor)) {
            return String.valueOf(
                    (long) valor);
        }
        return String.format("%.2f",valor);
    }
    private String formatearMoneda(double valor) {
        return String.format( "%,.2f",valor);
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Taller_final();
        });
    }
}
