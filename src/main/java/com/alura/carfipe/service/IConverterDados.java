package com.alura.carfipe.service;

import java.util.List;

public interface IConverterDados {
    <T> List<T> obterLista (String json, Class <T> classe);
    <T> T obterDados (String json, Class <T> classe);
}
