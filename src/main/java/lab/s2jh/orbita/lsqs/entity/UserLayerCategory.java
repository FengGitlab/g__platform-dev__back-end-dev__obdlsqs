package lab.s2jh.orbita.lsqs.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonView;
import lab.s2jh.core.annotation.MetaData;
import lab.s2jh.core.entity.BaseNativeEntity;
import lab.s2jh.core.web.json.JsonViews;
import lab.s2jh.module.auth.entity.Role;
import lab.s2jh.module.auth.entity.User;
import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;
import java.util.List;

@MetaData("图层分离——用户权限表")
@Getter
@Setter
@Entity
@Table(name = "lsqs_user_layer_category")
public class UserLayerCategory extends BaseNativeEntity {

    @MetaData(value = "登录账号对象")
    @ManyToOne(cascade = CascadeType.DETACH)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @MetaData(value = "关联角色对象")
    @ManyToOne(cascade = CascadeType.DETACH)
    @JoinColumn(name = "layerCategory_id", nullable = false)
    private LayerCategory layerCategory;

    @MetaData(value = "排序号", comments = "")
    @JsonView({JsonViews.Public.class})
    private Double sort = 999.0;

    @MetaData("禁用标识")
    @JsonView({JsonViews.Admin.class})
    private Boolean disabled = false;

    @Transient
    private String authUid;
    @Transient
    private String label;



}
