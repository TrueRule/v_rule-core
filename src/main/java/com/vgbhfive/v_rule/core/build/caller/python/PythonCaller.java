package com.vgbhfive.v_rule.core.build.caller.python;

import com.vgbhfive.v_rule.core.build.DataCategoryStruct;
import com.vgbhfive.v_rule.core.build.GlobalData;
import com.vgbhfive.v_rule.core.build.caller.BaseDataCaller;
import com.vgbhfive.v_rule.core.build.exception.CoreException;
import com.vgbhfive.v_rule.core.common.aop.CallerService;
import com.vgbhfive.v_rule.core.dto.deploy.DataCategoryCalcDetail;
import com.vgbhfive.v_rule.core.dto.deploy.DataCategoryDetail;
import jep.SharedInterpreter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * @Author vgbhfive
 * @Date 2026/1/12 18:00
 */
@Service
@CallerService(sourceFrom = "python", sourceType = "default")
public class PythonCaller extends BaseDataCaller {

    private static final Logger logger = LoggerFactory.getLogger(PythonCaller.class);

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

    @Override
    public Object trial(List<DataCategoryDetail> dataCategoryDetailList, List<DataCategoryCalcDetail> dataCategoryCalcDetailList) {
        Map<String, Object> inputParam = new HashMap<>();
        inputParam.put("status", 0);
        inputParam.put("errorMessage", "");
        try (SharedInterpreter interpreter = new SharedInterpreter()) {
            // get dependDataSource and code
            String code = "";
            for (DataCategoryDetail detail : dataCategoryDetailList) {
                if (detail.getKey().equals("code")) {
                    code = detail.getTrialValue();
                } else {
                    inputParam.put(detail.getKey(), detail.getTrialValue());
                }
            }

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
            logger.info("python caller, res: {}", res);
            if (Objects.nonNull(res.get("status")) && (long) res.get("status") < 0) {
                throw new CoreException(199, res.get("errorMessage").toString());
            }
            return res;
        } catch (Exception e) {
            logger.error("python caller run error! error: ", e);
            return "error";
        }
    }

}
