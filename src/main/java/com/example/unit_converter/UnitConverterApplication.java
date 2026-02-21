package com.example.unit_converter;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@SpringBootApplication
@Controller
@RequestMapping("/converter")
public class UnitConverterApplication {

	public static void main(String[] args) {
		SpringApplication.run(UnitConverterApplication.class, args);
	}

	@GetMapping("/converter")
	public String show() {
		return "index";
	}

	@PostMapping(path = "/length", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
	public String lengthPostMethod(@RequestParam("from") String fromUnit, @RequestParam("to") String toUnit,
			@RequestParam("Value") int value, Model model) {
		String result = switch (fromUnit.toLowerCase() + " to " + toUnit.toLowerCase()) {
			// Millimeter section
			case "millimeter to millimeter" -> String.valueOf(value);
			case "millimeter to centimeter" -> String.valueOf(value / 10.0);
			case "millimeter to meter" -> String.valueOf(value / 1000.0);
			case "millimeter to kilometer" -> String.valueOf(value / 1000000.0);
			case "millimeter to inch" -> String.valueOf(value / 25.4);
			case "millimeter to foot" -> String.valueOf(value / 304.8);
			case "millimeter to yard" -> String.valueOf(value / 914.4);
			case "millimeter to mile" -> String.valueOf(value / 1609344.0);

			// Centimeter section
			case "centimeter to millimeter" -> String.valueOf(value * 10.0);
			case "centimeter to centimeter" -> String.valueOf(value);
			case "centimeter to meter" -> String.valueOf(value / 100.0);
			case "centimeter to kilometer" -> String.valueOf(value / 100000.0);
			case "centimeter to inch" -> String.valueOf(value / 2.54);
			case "centimeter to foot" -> String.valueOf(value / 30.48);
			case "centimeter to yard" -> String.valueOf(value / 91.44);
			case "centimeter to mile" -> String.valueOf(value / 160934.4);

			// Meter section
			case "meter to millimeter" -> String.valueOf(value * 1000.0);
			case "meter to centimeter" -> String.valueOf(value * 100.0);
			case "meter to meter" -> String.valueOf(value);
			case "meter to kilometer" -> String.valueOf(value / 1000.0);
			case "meter to inch" -> String.valueOf(value / 0.0254);
			case "meter to foot" -> String.valueOf(value / 0.3048);
			case "meter to yard" -> String.valueOf(value / 0.9144);
			case "meter to mile" -> String.valueOf(value / 1609.344);

			// Kilometer section
			case "kilometer to millimeter" -> String.valueOf(value * 1000000.0);
			case "kilometer to centimeter" -> String.valueOf(value * 100000.0);
			case "kilometer to meter" -> String.valueOf(value * 1000.0);
			case "kilometer to kilometer" -> String.valueOf(value);
			case "kilometer to inch" -> String.valueOf(value * 39370.0787);
			case "kilometer to foot" -> String.valueOf(value * 3280.8399);
			case "kilometer to yard" -> String.valueOf(value * 1093.6133);
			case "kilometer to mile" -> String.valueOf(value * 0.621371);

			// Inch section
			case "inch to millimeter" -> String.valueOf(value * 25.4);
			case "inch to centimeter" -> String.valueOf(value * 2.54);
			case "inch to meter" -> String.valueOf(value * 0.0254);
			case "inch to kilometer" -> String.valueOf(value * 0.0000254);
			case "inch to inch" -> String.valueOf(value);
			case "inch to foot" -> String.valueOf(value / 12.0);
			case "inch to yard" -> String.valueOf(value / 36.0);
			case "inch to mile" -> String.valueOf(value / 63360.0);

			// Foot section
			case "foot to millimeter" -> String.valueOf(value * 304.8);
			case "foot to centimeter" -> String.valueOf(value * 30.48);
			case "foot to meter" -> String.valueOf(value * 0.3048);
			case "foot to kilometer" -> String.valueOf(value * 0.0003048);
			case "foot to inch" -> String.valueOf(value * 12.0);
			case "foot to foot" -> String.valueOf(value);
			case "foot to yard" -> String.valueOf(value / 3.0);
			case "foot to mile" -> String.valueOf(value / 5280.0);

			// Yard section
			case "yard to millimeter" -> String.valueOf(value * 914.4);
			case "yard to centimeter" -> String.valueOf(value * 91.44);
			case "yard to meter" -> String.valueOf(value * 0.9144);
			case "yard to kilometer" -> String.valueOf(value * 0.0009144);
			case "yard to inch" -> String.valueOf(value * 36.0);
			case "yard to foot" -> String.valueOf(value * 3.0);
			case "yard to yard" -> String.valueOf(value);
			case "yard to mile" -> String.valueOf(value / 1760.0);

			// Mile section
			case "mile to millimeter" -> String.valueOf(value * 1609344.0);
			case "mile to centimeter" -> String.valueOf(value * 160934.4);
			case "mile to meter" -> String.valueOf(value * 1609.344);
			case "mile to kilometer" -> String.valueOf(value * 1.609344);
			case "mile to inch" -> String.valueOf(value * 63360.0);
			case "mile to foot" -> String.valueOf(value * 5280.0);
			case "mile to yard" -> String.valueOf(value * 1760.0);
			case "mile to mile" -> String.valueOf(value);

			default -> "Conversion not supported";
		};
		model.addAttribute("result", result);
		model.addAttribute("toUnit", toUnit);
		return "index";
	}

	@PostMapping(path = "/weight", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
	public String weightPostMethod(@RequestParam("from") String fromUnit, @RequestParam("to") String toUnit,
			@RequestParam("Value") int value, Model model) {
		String result = switch (fromUnit.toLowerCase() + " to " + toUnit.toLowerCase()) {
			// Milligram section
			case "milligram to milligram" -> String.valueOf(value);
			case "milligram to gram" -> String.valueOf(value / 1000.0);
			case "milligram to kilogram" -> String.valueOf(value / 1000000.0);
			case "milligram to ounce" -> String.valueOf(value / 28349.5231);
			case "milligram to pound" -> String.valueOf(value / 453592.37);
			case "milligram to ton" -> String.valueOf(value / 1e+9);

			// Gram section
			case "gram to milligram" -> String.valueOf(value * 1000.0);
			case "gram to gram" -> String.valueOf(value);
			case "gram to kilogram" -> String.valueOf(value / 1000.0);
			case "gram to ounce" -> String.valueOf(value / 28.3495231);
			case "gram to pound" -> String.valueOf(value / 453.59237);
			case "gram to ton" -> String.valueOf(value / 1e+6);

			// Kilogram section
			case "kilogram to milligram" -> String.valueOf(value * 1000000.0);
			case "kilogram to gram" -> String.valueOf(value * 1000.0);
			case "kilogram to kilogram" -> String.valueOf(value);
			case "kilogram to ounce" -> String.valueOf(value * 35.2739619);
			case "kilogram to pound" -> String.valueOf(value * 2.20462262);
			case "kilogram to ton" -> String.valueOf(value / 1000.0);

			// Ounce section
			case "ounce to milligram" -> String.valueOf(value * 28349.5231);
			case "ounce to gram" -> String.valueOf(value * 28.3495231);
			case "ounce to kilogram" -> String.valueOf(value / 35.2739619);
			case "ounce to ounce" -> String.valueOf(value);
			case "ounce to pound" -> String.valueOf(value / 16.0);
			case "ounce to ton" -> String.valueOf(value / 32000.0);

			// Pound section
			case "pound to milligram" -> String.valueOf(value * 453592.37);
			case "pound to gram" -> String.valueOf(value * 453.59237);
			case "pound to kilogram" -> String.valueOf(value / 2.20462262);
			case "pound to ounce" -> String.valueOf(value * 16.0);
			case "pound to pound" -> String.valueOf(value);
			case "pound to ton" -> String.valueOf(value / 2000.0);

			// Ton section
			case "ton to milligram" -> String.valueOf(value * 1e+9);
			case "ton to gram" -> String.valueOf(value * 1e+6);
			case "ton to kilogram" -> String.valueOf(value * 1000.0);
			case "ton to ounce" -> String.valueOf(value * 32000.0);
			case "ton to pound" -> String.valueOf(value * 2000.0);
			case "ton to ton" -> String.valueOf(value);

			default -> "Conversion not supported";
		};

		model.addAttribute("result", result);
		model.addAttribute("toUnit", toUnit);
		return "index";
	}

	@PostMapping(path = "/temperature", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
	public String tempPostMethod(@RequestParam("from") String fromUnit, @RequestParam("to") String toUnit,
			@RequestParam("Value") int value, Model model) {
		String result = switch (fromUnit.toLowerCase() + " to " + toUnit.toLowerCase()) {
			// Celsius section
			case "celsius to celsius" -> String.valueOf(value);
			case "celsius to fahrenheit" -> String.valueOf((value * 9.0 / 5.0) + 32);
			case "celsius to kelvin" -> String.valueOf(value + 273.15);

			// Fahrenheit section
			case "fahrenheit to celsius" -> String.valueOf((value - 32) * 5.0 / 9.0);
			case "fahrenheit to fahrenheit" -> String.valueOf(value);
			case "fahrenheit to kelvin" -> String.valueOf(((value - 32) * 5.0 / 9.0) + 273.15);

			// Kelvin section
			case "kelvin to celsius" -> String.valueOf(value - 273.15);
			case "kelvin to fahrenheit" -> String.valueOf(((value - 273.15) * 9.0 / 5.0) + 32);
			case "kelvin to kelvin" -> String.valueOf(value);

			default -> "Conversion not supported";
		};
		model.addAttribute("result", result);
		model.addAttribute("toUnit", toUnit);
		return "index";
	}
}
