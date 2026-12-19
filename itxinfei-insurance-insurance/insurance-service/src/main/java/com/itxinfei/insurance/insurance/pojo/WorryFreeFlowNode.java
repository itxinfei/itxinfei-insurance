package com.itxinfei.insurance.insurance.pojo;

import com.itxinfei.insurance.framework.mybatisplus.basic.BasePojo;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.EqualsAndHashCode;

/**
 * @Description：省心配流程节点记录
 */
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName("tab_worry_free_flow_node")
public class WorryFreeFlowNode extends BasePojo {

    private static final long serialVersionUID = 1L;

    @Builder
    public WorryFreeFlowNode(Long id,String dataState,String nodes,Long customerId,Integer sortNo){
        super(id, dataState);
        this.nodes=nodes;
        this.customerId=customerId;
        this.sortNo=sortNo;
    }

        private String nodes;

        private Long customerId;

        private Integer sortNo;

}
