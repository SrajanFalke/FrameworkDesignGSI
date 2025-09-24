package utility;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import constant.EnviromentSetup;

public class PropertiesFileSetup {

	public static String readProperty(EnviromentSetup env, String propertyname) {
		File propertyfile = new File(System.getProperty("user.dir") + "\\properties\\" + env + ".properties");
		FileReader readfile = null;
		Properties property = new Properties();

		try {
			readfile = new FileReader(propertyfile);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}

		try {
			property.load(readfile);
		} catch (IOException e) {
			e.printStackTrace();
		}

		return property.getProperty(propertyname.toUpperCase());
	}
}
