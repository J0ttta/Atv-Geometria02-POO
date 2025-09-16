
package dimensao;

import dimensao.bidimensional.TrianguloRetangulo;

public class Exerc02_Geometria {

    public static void main(String[] args) {
        TrianguloRetangulo tr1 = new TrianguloRetangulo();
        
        // TODO 4 apague as linhas de acesso direto aos atributos
        ///////// sabemos que este tipo de acesso é prejudical para o projeto, porque ... (complete)
        //// O acesso direto aos atributos de um objeto é prejudicial porque quebra o princípio do encapsulamento.
        tr1.setCateto1(6);
        tr1.setCateto2(5);
        tr1.setHipotenusa(7);
        tr1.setAlturaHipotenusa(4.5);

        
        // TODO 5 através do set, atribua valor 14.5 para o atributo cateto1
        tr1.setCateto1(14.5);

        // TODO 6 através do set, atribua valor 48.1 para o atributo cateto2
        tr1.setCateto2(48.1);

        // TODO 7 através do set, atribua valor 51.2 para o atributo hipotenusa
        tr1.setHipotenusa(51.2);

        // TODO 8 através do set, atribua valor 12.3 para o atributo alturaHipotenusa
        tr1.setAlturaHipotenusa(12.3);

        
        // TODO 9 comente: as atribuições deram certo? Por quê?
        //deu certo, porque usei o metodo set, que sao publicos
        
        // TODO 10 crie aqui uma variável double de nome areaTr1
        double areaTr1;

        // TODO 11 através do objeto tr1, acesse o método calcArea() da classe TrianguloRetangulo 
        ////////// e armazene o valor de retorno do método na variável areaTr1
        areaTr1 = tr1.calcArea();

        // TODO 12 imprima o valor da área da seguinte forma: "Área do triângulo tr1: <VALOR>"
        System.out.println("Área do triângulo tr1: " + areaTr1);

        // TODO 13 comente: por que está dando erro?
        //se desse erro seria porque o metodo nao existia ou estava private

        // TODO 14 comente: o que pode ser feito para resolver este erro?
        //para resolver so implementar o metodo calcArea() na classe
        // e deixar publico
        
        
        // TODO 16 crie aqui uma variável double de nome perimetroTr1
        double perimetroTr1;

        // TODO 17 através do objeto tr1, acesse o método calcPerimetro() da classe TrianguloRetangulo 
        ////////// e armazene o valor de retorno do método na variável perimetroTr1
        perimetroTr1 = tr1.calcPerimetro();

        // TODO 18 imprima o valor do perímetro da seguinte forma: "Perímetro do triângulo tr1: <VALOR>"
        System.out.println("Perímetro do triângulo tr1: " + perimetroTr1);

        // TODO 19 comente: por que está dando erro?
        //se desseerro seria pela mesma razão(metodo inexistente ou privado)

        // TODO 20 comente: o que pode ser feito para resolver este erro?
        //resolver implementando calcPerimetro() na classe
        
        // TODO 21 crie um outro objeto através do construtor, passando um valor inválido
        TrianguloRetangulo tr2 = tr2.calcArea()
        TrianguloRetangulo(-5, -3, -10, -2)

        // TODO 22 através do objeto da tarefa anterior, chame os métodos calcArea() e calcPerimetro()
        double areaTr2 = tr2.calcArea();
        double perimetroTr2 = tr2.calcPerimetro();

        // TODO 23 imprima os valores dos cálculos
        double areaTr2 = tr2.calcArea();
        double perimetroTr2 = tr2.calcPerimetro();

        
        // TODO 24 comente: o que acontece? o que fazer para consertar este problema?
        //Aconteceque ele aceita valores invalidos 
        //o que nao faz sentido em valores de triangulo
        //para consertar, seria preciso validar os valores dentro dos setters
        
    }
    
}
