package com.adaptivedpi;
import android.content.Context;
import org.json.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
final class RealityConfig {
 static File write(Context context,String raw,int port)throws Exception{
  JSONObject out=new JSONObject(raw);
  if(!"vless".equals(out.optString("protocol"))||!"reality".equals(out.getJSONObject("streamSettings").optString("security")))throw new IOException("Требуется outbound VLESS/REALITY");
  if(out.has("proxySettings")||out.has("sendThrough"))throw new IOException("Дополнительная маршрутизация не поддерживается");
  JSONObject inbound=new JSONObject().put("listen","127.0.0.1").put("port",port).put("protocol","socks").put("settings",new JSONObject().put("auth","noauth").put("udp",true));
  JSONObject config=new JSONObject().put("log",new JSONObject().put("loglevel","warning")).put("inbounds",new JSONArray().put(inbound)).put("outbounds",new JSONArray().put(out));
  File file=new File(context.getFilesDir(),"xray.json");try(FileOutputStream f=context.openFileOutput("xray.json",Context.MODE_PRIVATE)){f.write(config.toString().getBytes(StandardCharsets.UTF_8));}return file;
 }
}
