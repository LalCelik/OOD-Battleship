package cs3500.pa04.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import cs3500.pa04.client.controller.ProxyController;
import cs3500.pa04.client.model.AiData;
import cs3500.pa04.client.model.AiPlayer;
import cs3500.pa04.client.model.GameBoard;
import cs3500.pa04.client.model.GameType;
import cs3500.pa04.json.Message.JoinJson;
import cs3500.pa04.json.Message.JsonUtils;
import cs3500.pa04.json.Message.MessageJson;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ProxyControllerTest {
  private ByteArrayOutputStream testLog;
  private ProxyController controller;
  private Mocket socket;

  @BeforeEach
  public void setup() {
    this.testLog = new ByteArrayOutputStream(10000);
    assertEquals("", logToString());
  }

  @Test
  public void testJoin() {
    JoinJson joinJson = new JoinJson("LalCelik", GameType.SINGLE);
    JsonNode message = createSampleMessage("join", joinJson);

    socket = new Mocket(this.testLog, List.of(message.toString()));

    this.controller = new ProxyController(socket);

    this.controller.play();
    responseToClass(JoinJson.class);
  }

  private <T> void responseToClass(@SuppressWarnings("SameParameterValue") Class<T> classRef) {
    try {
      JsonParser jsonParser = new ObjectMapper().createParser(logToString());
      jsonParser.readValueAs(classRef);
      socket.close();
    } catch (IOException e) {
      fail();
    }
  }

  private String logToString() {
    return testLog.toString(StandardCharsets.UTF_8);
  }

  private JsonNode createSampleMessage(String messageName, Record messageObject) {
    MessageJson messageJson = new MessageJson(messageName, JsonUtils.serializeRecord(messageObject));
    return JsonUtils.serializeRecord(messageJson);
  }

}
