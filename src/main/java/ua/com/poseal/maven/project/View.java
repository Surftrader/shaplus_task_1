package ua.com.poseal.maven.project;

import com.fasterxml.jackson.core.JsonProcessingException;

public interface View {
    void print(Message message) throws JsonProcessingException;
}
