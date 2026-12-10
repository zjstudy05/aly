package com.example.ssm.util;
import java.text.SimpleDateFormat;
import java.util.Date;
@SuppressWarnings("all")
public class MyUtil {
	/**
	 * 将实际的文件名重命名
	 */
	public static String getNewFileName(String oldFileName) {
		if (oldFileName == null || oldFileName.isEmpty()) {
			return System.currentTimeMillis() + ".jpg";
		}
		int lastIndex = oldFileName.lastIndexOf(".");
		// 没有扩展名时不再截取，避免 StringIndexOutOfBoundsException
		String fileType = lastIndex > -1 ? oldFileName.substring(lastIndex) : "";
		Date now = new Date();
		// 注意是 yyyy（日历年），YYYY 表示周历年，跨年时会算错
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmssSSS");
		return sdf.format(now) + fileType;
	}
}
