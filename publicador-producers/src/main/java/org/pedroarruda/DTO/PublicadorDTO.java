package org.pedroarruda.DTO;

import java.time.LocalDateTime;
import java.util.UUID;

public record PublicadorDTO(UUID id,
                            String nome,
                            String cpf,
                            String email,
                            String telefone,
                            String funcao,
                            UUID grupoCampo,
                            UUID congregacao,
                            String endereco,
                            String password,
                            String emailAnciao,
                            Boolean anciao,
                            Boolean pioneiro,
                            Boolean status,
                            Boolean designacoesM,
                            Boolean designacoesVM,
                            Boolean discursos,
                            LocalDateTime created_at,
                            String grupoCampoNome,
                            Integer numeroCongregacao,
                            Boolean servoMinisterial) {
}
