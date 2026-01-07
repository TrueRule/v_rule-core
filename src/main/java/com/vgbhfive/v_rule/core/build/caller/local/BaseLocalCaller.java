package com.vgbhfive.v_rule.core.build.caller.local;

import com.vgbhfive.v_rule.core.build.DataCategoryStruct;
import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.caller.BaseDataCaller;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import org.springframework.stereotype.Service;

import java.util.Objects;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 10:29
 */
@Service
public abstract class BaseLocalCaller extends BaseDataCaller {

    @Override
    public Object getData(GlobalData globalData, DataCategoryStruct dataCategoryStruct) throws CoreException {
        Object result = doGetData(globalData);
        if (Objects.isNull(result)) {
            throw new CoreException(199, String.format("缺少参数[%s]", dataCategoryStruct.getSourceType()));
        }
        return result;
    }

    public abstract Object doGetData(GlobalData globalData);

}
