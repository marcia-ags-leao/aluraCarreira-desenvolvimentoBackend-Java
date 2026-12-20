package br.com.magsl.screenmatch.services;

import tools.jackson.databind.ObjectMapper;

public class DataConverter implements IDataConverter {

    private ObjectMapper mapper = new ObjectMapper();

    @Override
    public <T> T getData(String json, Class<T> returnedClass) {
        return mapper.readValue(json, returnedClass);
    }

}
