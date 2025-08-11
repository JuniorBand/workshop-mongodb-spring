package com.juniorband.workshopmongo.controllers.util;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.nio.charset.Charset;

public class URL {

    public static String decodeParam(String text) {
        return URLDecoder.decode(text, Charset.defaultCharset());
    }

}
