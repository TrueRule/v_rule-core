package com.vgbhfive.v_rule.core.build.value;

import com.vgbhfive.v_rule.core.build.exception.TypeErrorException;
import com.vgbhfive.v_rule.core.common.enums.ValueType;

import java.util.ArrayList;
import java.util.List;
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
     * @param obj
     * @param valueType
     * @param valueKey
     * @param format
     * @return
     */
    public static Value buildValue(Object obj, String valueType, String valueKey, String format) {
        if (Objects.isNull(obj)) {
            return NullValue.NULL_Value;
        }  else if (ValueType.JSON.getDesc().equals(valueType)) {
            return new JsonValue(obj);
        } else if (ValueType.LIST.getDesc().equals(valueType)) {
            List<Value> list = new ArrayList<>();
            for (Object o : (List) obj) {
                list.add(ValueBuilder.buildValue(o, format, valueKey, format));
            }
            return new ListValue(list);
        } else if (obj instanceof List) {
            List<Value> list = new ArrayList<>();
            for (Object o : (List) obj) {
                list.add(ValueBuilder.buildValue(o, valueType, valueKey, format));
            }
            return new ListValue(list);
        } else if ("number".equals(valueType)) {
            if (obj instanceof Integer) {
                return new IntValue((int) obj);
            } else if (obj instanceof Long) {
                return new LongValue((long) obj);
            } else if (obj instanceof Double) {
                return new DoubleValue((double) obj);
            } else {
                String strValue = obj.toString();
                try {
                    int i = Integer.parseInt(strValue);
                    return new IntValue(i);
                } catch (NumberFormatException ignored) {
                }
                try {
                    long l = Long.parseLong(strValue);
                    return new LongValue(l);
                } catch (NumberFormatException ignored) {
                }
                try {
                    double d = Double.parseDouble(strValue);
                    return new DoubleValue(d);
                } catch (NumberFormatException ignored) {
                }
                return new StringValue(obj.toString());
            }
        } else if (ValueType.STRING.getDesc().equals(valueType)) {
            String strValue = obj.toString();
            return new StringValue(strValue);
        } else if (ValueType.DATE.getDesc().equals(valueType)) {
            return new DateValue(obj, format);
        } else {
            throw new TypeErrorException("数据类型不存在");
        }
    }

    /**
     * @param str
     * @return
     */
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

    /**
     * @param str
     * @return
     */
    public static Value buildListValue(String str) {
        if (str == null) {
            return NullValue.NULL_Value;
        }
        // RANGE Type
        if (str.indexOf("[") == 0 && str.indexOf("]") == str.length() - 1) {
            return buildValue(str);
        }
        // 判断是否是列表
        String[] strList = str.split(",");
        if (strList.length > 1) {
            List<Value> list = new ArrayList<>();
            for (String s : strList) {
                list.add(buildValue(s.trim()));
            }
            return new ListValue(list);
        }

        return buildValue(str);
    }

}
