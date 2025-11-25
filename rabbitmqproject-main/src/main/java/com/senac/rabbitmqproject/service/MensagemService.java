package com.senac.rabbitmqproject.service;

import com.senac.rabbitmqproject.dto.MensagemDTO;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MensagemService {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @RabbitListener(queues = "fila-ecommerce")
    private void receberMenssagem(MensagemDTO mensagemDTO){
        System.out.println(mensagemDTO.getNome() + " " + mensagemDTO.getSobrenome());
    }
}
