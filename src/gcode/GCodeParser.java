package gcode;

import java.util.HashMap;

public class GCodeParser {
	private HashMap<String, String> attribute;
	private String command;
	
	private GCodeParser(String command, HashMap attribute) {
		this.command = command;
		this.attribute = attribute;
	}

	public static GCodeParser parse(String line) {
		line = line.trim();
		
		int pos = line.indexOf(" ");
		if(pos == -1)return new GCodeParser(line, new HashMap<>());
		
		HashMap<String, String> attribute = new HashMap<>();
		String command = line.substring(0, pos);
		line = line.substring(pos+1).trim();
		
		while(!line.isEmpty()) {
			String key = line.substring(0, 1);
			line = line.substring(1);
			
			if(line.startsWith("\"")) {
				StringBuilder builder = new StringBuilder();
				line = line.substring(1);
				int i=1;
				for(;i<line.length();i++) {
					int c = line.charAt(i);
					if(c == '"')break;
					builder.append((char)c);
				}
				line = line.substring(i+1).trim();
				attribute.put(key, builder.toString());
			}else {
				pos = line.indexOf(" ");
				if(pos == -1) {
					attribute.put(key, line);
					break;
				}
				
				attribute.put(key, line.substring(0, pos));
				line = line.substring(pos+1).trim();
			}
		}
		
		return new GCodeParser(command, attribute);
	}

	public String getCommand() {
		return this.command;
	}

	public boolean hasAttribute(String key) {
		return this.attribute.containsKey(key);
	}

	/**
	 * Get a attribute of the current GCODE line
	 * @param key The name of the attribute
	 * @return The value. If the attribute dosent exists it will return a empty string
	 */
	public String getAttribute(String key) {
		if(!this.hasAttribute(key))return "";
		return this.attribute.get(key);
	}
}
