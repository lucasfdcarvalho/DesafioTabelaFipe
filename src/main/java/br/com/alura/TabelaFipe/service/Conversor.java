package br.com.alura.TabelaFipe.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.List;

public class Conversor {
    private ObjectMapper mapper = new ObjectMapper();

    public <T> List<T> converterDados(String json, Class<T> classe) {
        try {
            JavaType tipoLista = mapper.getTypeFactory()
                    .constructCollectionType(List.class, classe);

            return mapper.readValue(json, tipoLista);

        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    public <T> List<T> converterDadosModelos(String json, Class<T> classe) {
        try {
            JavaType tipoLista = mapper.getTypeFactory()
                    .constructCollectionType(List.class, classe);

            JsonNode raiz = mapper.readTree(json);
            JsonNode modelos = raiz.get("modelos");

            return mapper.convertValue(modelos, tipoLista);

        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    public <T> T converterObjeto(String json, Class<T> classe) {
        try {
            return mapper.readValue(json, classe);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

}
