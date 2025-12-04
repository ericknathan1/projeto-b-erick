package com.senac.projeto_b_erick.services;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;
import java.util.Random;

@Service
public class CoinTossServer {
    @RabbitListener(queues = "provac2ErickNathan") //
    public String processarLancamento(String mensagem) {
        System.out.println("Recebido pedido: " + mensagem);
        Random gerador = new Random();
        String moeda = gerador.nextBoolean() ? "CARA" : "COROA";
        System.out.println("Moeda jogada: "+moeda);
        return moeda;
    }
}
