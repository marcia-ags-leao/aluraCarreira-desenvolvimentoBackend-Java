package br.com.magsl.screenmatch.services;

public interface IDataConverter {

    public <T> T getData(String json, Class<T> returnedClass);

}
