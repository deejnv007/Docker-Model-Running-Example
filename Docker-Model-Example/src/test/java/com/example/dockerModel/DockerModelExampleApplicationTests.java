package com.example.dockerModel;

import com.example.dockerModel.tool.WeatherTool;
import org.junit.jupiter.api.Test;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class DockerModelExampleApplicationTests {

	@Autowired
	private WeatherTool weatherTool;

	@Test
	void getWeatherData(){
		var response = weatherTool.getWeatherByCity("Shanghai");
		System.out.println(response);
	}

}
