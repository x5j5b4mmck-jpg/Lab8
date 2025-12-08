
package com.poly.coder;
import javax.websocket.DecodeException;
import javax.websocket.Decoder;
import javax.websocket.EndpointConfig;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.poly.model.Message;

import java.io.IOException;

public class MessageDecoder implements Decoder.Text<Message> {
    private static ObjectMapper mapper = new ObjectMapper();

    @Override
    public Message decode(String s) throws DecodeException {
        try {
            return mapper.readValue(s, Message.class);
        } catch (IOException e) {
            throw new DecodeException(s, "Unable to decode", e);
        }
    }

    @Override
    public boolean willDecode(String s) {
        // Kiểm tra xem chuỗi JSON có chứa key "type" và "text" không để đảm bảo đúng định dạng
        return (s != null) && (s.contains("\"type\"") && s.contains("\"text\""));
    }

    @Override
    public void init(EndpointConfig config) {}

    @Override
    public void destroy() {}
}