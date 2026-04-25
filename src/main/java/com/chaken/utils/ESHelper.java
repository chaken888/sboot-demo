package com.chaken.utils;

import java.io.IOException;
import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Random;

import org.apache.commons.lang3.StringUtils;

/**
 * @author he.chen@hand-china.com 2020/10/9 14:57
 */
@SuppressWarnings("all")
public class ESHelper {

    private static final Random RANDOM = new SecureRandom();


    /**
     * 获取序列ID
     *
     * @return 序列ID
     */
    public static long createId() {
        long time = System.currentTimeMillis();
        // 二进制的 毫秒级时间戳
        String base = Long.toBinaryString(time);
        // 序列数
        String randomStr = StringUtils.leftPad(Integer.toBinaryString(RANDOM.nextInt(4095)), 12, '0');
        //拼接
        String appendStr = base + randomStr;
        BigInteger bi = new BigInteger(appendStr, 2);
        return Long.valueOf(bi.toString());
    }
}
