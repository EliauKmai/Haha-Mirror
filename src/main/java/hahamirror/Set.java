package hahamirror;

import java.io.Serializable;

public class Set implements Serializable{

	public String ScreenshotDirectory,VideoDirectory,ScreenshotFormat,VideoFormat;
	
	public Set(String ScreenshotDirectory, String VideoDirectory,
			   String ScreenshotFormat, String VideoFormat){
		this.ScreenshotDirectory = ScreenshotDirectory;
		this.VideoDirectory = VideoDirectory;
		this.ScreenshotFormat = ScreenshotFormat;
		this.VideoFormat = VideoFormat;
	}

}
