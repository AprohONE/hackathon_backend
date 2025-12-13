package org.example.hackathon.adapter.chat;

import io.swagger.v3.oas.annotations.Operation;
import org.example.hackathon.application.message.MessageModel;
import org.example.hackathon.application.port.ChatPort;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@CrossOrigin("*")
@RestController
@RequestMapping("api/v1/chat")
public class RestChatAdapterIn {
    @Autowired
    private ChatPort chatPort;

    @Operation(summary = "Отправка сообщения")
    @PostMapping("/ask/{grade}/{category}/{type}")
    public MessageModel ask(@PathVariable String grade,
                            @PathVariable String category,
                            @PathVariable String type,
                            @RequestBody java.util.Map<String, String> body) {
        String content = body.get("content");
        return chatPort.sendToAI(grade, category, type, content);
    }

    @Operation(summary = "Получение истории чата")
    @GetMapping("/get_history/{grade}/{category}/{type}")
    public List<MessageModel> getHistory(@PathVariable String grade,
                                    @PathVariable String category,
                                    @PathVariable String type) {
        return chatPort.getHistory(grade, category, type);
    }

    @Operation(summary = "Очистка истории чата")
    @GetMapping("/clear/{grade}/{category}/{type}")
    public java.util.Map<String, String> clearHistory(@PathVariable String grade,
                                                      @PathVariable String category,
                                                      @PathVariable String type) {
        String message = chatPort.clearHistory(grade, category, type);
        return java.util.Map.of("message", message);
    }

}
