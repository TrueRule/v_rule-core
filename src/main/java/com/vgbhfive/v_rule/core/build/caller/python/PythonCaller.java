package com.vgbhfive.v_rule.core.build.caller.python;

import com.vgbhfive.v_rule.core.build.DataCategoryStruct;
import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.caller.BaseDataCaller;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.common.aop.CallerService;
import jep.SharedInterpreter;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * @Author vgbhfive
 * @Date 2026/1/12 18:00
 */
@Service
@CallerService(sourceFrom = "python", sourceType = "default")
public class PythonCaller extends BaseDataCaller {

    /**
     * cache TODO
     * @param globalData
     * @param dataCategoryStruct
     * @return
     * @throws CoreException
     */
    @Override
    public Object getData(GlobalData globalData, DataCategoryStruct dataCategoryStruct) throws CoreException {
        // check cache

        // run
        Map<String, Object> inputParam = new HashMap<>();
        inputParam.put("status", 0);
        inputParam.put("errorMessage", "");
        Long start = System.currentTimeMillis();
        try (SharedInterpreter interpreter = new SharedInterpreter()) {
            // get dependDataSource and code
            String code = "";

            // run python3
            interpreter.set("res_tmp", inputParam);
            code = "import json\n" +
                    "import traceback\n" +
                    "import datetime\n" +
                    "res = {}\n" +
                    "for key in res_tmp:\n" +
                    "    res[key] = res_tmp[key]\n" +
                    "try:\n" +
                    code +
                    "\n" +
                    "except Exception as e:\n" +
                    "    res['status'] = -1\n" +
                    "    res['errMsg'] = traceback.format_exc()";
            interpreter.exec(code);
            Map res = interpreter.getValue("res", Map.class);
            if (Objects.nonNull(res.get("status")) && (long) res.get("status") < 0) {
                throw new CoreException(199, res.get("errorMessage").toString());
            }

            // add cache

            return res;
        } catch (Exception e) {
            throw new CoreException(199, e.getMessage());
        }
    }

}
