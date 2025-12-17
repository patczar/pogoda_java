package pogoda;

public record Pogoda(double latitude, double longitude, double temperature, double windspeed) {
	static final String[] POLA_POGODY = {"temperature_2m", "wind_speed_10m"};
	

}
