package ru.r2cloud.jradio.cp16;

import java.io.DataInputStream;
import java.io.IOException;

public class Camera {

	private int pictureCount;
	private int thumbnailCount;

	public Camera() {
		// do nothing
	}

	public Camera(DataInputStream dis) throws IOException {
		pictureCount = dis.readUnsignedShort();
		thumbnailCount = dis.readUnsignedByte();
	}

	public int getPictureCount() {
		return pictureCount;
	}

	public void setPictureCount(int pictureCount) {
		this.pictureCount = pictureCount;
	}

	public int getThumbnailCount() {
		return thumbnailCount;
	}

	public void setThumbnailCount(int thumbnailCount) {
		this.thumbnailCount = thumbnailCount;
	}

}
