package com.vgbhfive.v_rule.core.common.config;

import com.vgbhfive.v_rule.core.build.builder.node.NodeBuilder;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * @Author vgbhfive
 * @Date 2025/12/9 14:32
 */
@Component
public class NodeConfig implements ApplicationRunner {

    @Resource
    private List<NodeBuilder> nodeBuilderList;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        for (NodeBuilder nodeBuilder : nodeBuilderList) {
            nodeBuilder.register(nodeBuilder.type(), nodeBuilder);
        }
    }
}
