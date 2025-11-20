package controlstatements;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class WeatherAdvisoryNestedLadderedIfElse {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Enter the current weather condition (sunny, rainy, cloudy, snowy, windy, snowing):\n");
        String weather = br.readLine();

        if (weather.equalsIgnoreCase("rainy")) {
            System.out.println("don't forget your umbrella\n");
        } else if (weather.equalsIgnoreCase("sunny")) {
            System.out.println("Don't forget to take the sunglasses\n");
            System.out.println("Whats the temperature, enter it in celsius ?\n");
              int temperature = Integer.parseInt(br.readLine());
              if (temperature > 30) {
                System.out.println("It's a hot sunny day, don't forget to take the sunglasses and a hat");
            }else if (temperature < 30) {
                System.out.println("It's little chilly, don't forget to take your light jacket and a muffler");
              }
        } else if (weather.equals("cloudy")) {
            System.out.println("It's cloudy! You might want to take a light jacket.");
        } else if (weather.equals("snowy")) {
            System.out.println("It's snowy! Don't forget to take a heavy jacket, gloves, and boots.");
        } else if (weather.equals("snowing")) {
            System.out.println("It's snowing! Bundle up with a heavy coat, scarf, gloves, and boots.");
        } else if (weather.equals("windy")) {
            System.out.println("It's windy! Wear a windbreaker and secure any loose items.");
        } else {
            System.out.println("Unknown weather condition. Please take precautions and dress accordingly.");
        }

        br.close();
    }
}
