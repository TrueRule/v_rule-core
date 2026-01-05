package com.vgbhfive.v_rule.core.build;

import com.vgbhfive.v_rule.core.common.enums.RunModeEnum;
import com.vgbhfive.v_rule.core.dto.scene.Scene;
import com.vgbhfive.v_rule.core.dto.scene.SceneRequest;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 10:40
 */
@Getter
@Setter
@ToString
public class GlobalData {

    private String lineNo;

    private String field;

    private RunModeEnum mode;

    private String reqId;

    private SceneRequest request;

    private Scene scene;

}
