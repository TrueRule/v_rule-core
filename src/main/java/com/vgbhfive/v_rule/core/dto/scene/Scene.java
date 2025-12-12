package com.vgbhfive.v_rule.core.dto.scene;

import com.vgbhfive.v_rule.core.build.DataCategoryStruct;
import com.vgbhfive.v_rule.core.build.data.node.BaseNodeData;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @Author vgbhfive
 * @Date 2025/12/8 12:08
 */
@Data
@NoArgsConstructor
public class Scene {

    private String name;

    private BaseNodeData entry;

    private List<DataCategoryStruct> dataCategoryStructList;

    public Scene(String name) {
        this.name = name;
    }

}
