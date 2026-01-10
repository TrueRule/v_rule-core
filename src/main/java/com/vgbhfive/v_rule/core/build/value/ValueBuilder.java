package com.vgbhfive.v_rule.core.build.value;

import com.vgbhfive.v_rule.core.build.exception.TypeErrorException;

import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @Author vgbhfive
 * @Date 2026/1/5 17:13
 */
public class ValueBuilder {

    private static Pattern RANGE_PATTERN = Pattern.compile("\\[([\\d\\.\\-]+|\"\\-\"),([\\d\\.\\-]+|\"\\+\")\\]");

    /**
     * TODO
     * @param obj
     * @param valueType
     * @param valueKey
     * @param format
     * @return
     */
    public static Value buildValue(Object obj, String valueType, String valueKey, String format) {
        if (Objects.isNull(obj)) {
            return NullValue.NULL_Value;
        } else {
            throw new TypeErrorException("数据类型不存在");
        }
    }

    public static Value buildValue(String str) {
        if (Objects.isNull(str)) {
            return NullValue.NULL_Value;
        }

        try {
            int i = Integer.parseInt(str);
            return new IntValue(i);
        } catch (NumberFormatException e) {
            //不是数字
        }
        try {
            long l = Long.parseLong(str);
            return new LongValue(l);
        } catch (NumberFormatException e) {
            //不是数字
        }
        try {
            double d = Double.parseDouble(str);
            return new DoubleValue(d);
        } catch (NumberFormatException e) {
            //不是数字
        }

        if (str.indexOf("[") == 0 && str.indexOf("]") == str.length() - 1) {
            Matcher matcher = RANGE_PATTERN.matcher(str);
            if (matcher.matches()) {
                String matchFrom = matcher.group(1);
                String matchTo = matcher.group(2);
                try {
                    int fromNum = Integer.parseInt(matchFrom);
                    int toNum = Integer.parseInt(matchTo);
                    return new IntRangeValue(fromNum, toNum);
                } catch (NumberFormatException e) {
                }
                try {
                    long fromNum = Long.parseLong(matchFrom);
                    long toNum = Integer.parseInt(matchTo);
                    return new LongRangeValue(fromNum, toNum);
                } catch (NumberFormatException e) {
                }
                try {
                    double fromNum = Double.parseDouble(matchFrom);
                    double toNum = Double.parseDouble(matchTo);
                    return new DoubleRangeValue(fromNum, toNum);
                } catch (NumberFormatException e) {
                }
            }
        }
        return new StringValue(str);
    }

}
