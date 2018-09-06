package net.smallyu.java.utils;

import net.sf.json.JSONObject;

/**
 * @author xsx
 */

public class OpenIdUtil {

    public static String oauth2GetOpenid(String code) {
        String appid="wxcf95aabc15c29442";
        String appsecret="db5736fe5fa1dc38c02bb74773cef82e";
        //授权（必填）
        String grant_type = "authorization_code";
        //URL
        String requestUrl = "https://api.weixin.qq.com/sns/jscode2session";
        //请求参数
        String params = "appid=" + appid + "&secret=" + appsecret + "&js_code=" + code + "&grant_type=" + grant_type;
        //发送请求
        String data = HttpUtil.get(requestUrl, params);
        //解析相应内容（转换成json对象）
        JSONObject  json = JSONObject.fromObject(data);
        //用户的唯一标识（openid）
        String Openid =String.valueOf(json.get("openid"));
        return Openid;
    }


    public static void main(String[] args) {
        System.out.println(new OpenIdUtil().oauth2GetOpenid("a"));
    }
}
