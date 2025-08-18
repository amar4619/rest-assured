package com.learning.utils;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import java.util.Map;

public class JsonUtils {

    public static Object getTestData(String key) throws StreamReadException, DatabindException, IOException{
       return Base.map.get(key) == null? "": Base.map.get(key) ;
    }
}
