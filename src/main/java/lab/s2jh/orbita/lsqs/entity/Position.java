package lab.s2jh.orbita.lsqs.entity;

import com.fasterxml.jackson.annotation.JsonView;
import lab.s2jh.core.annotation.MetaData;
import lab.s2jh.core.entity.BaseNativeEntity;
import lab.s2jh.core.web.json.JsonViews;
import lombok.Getter;
import lombok.Setter;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

@MetaData("图层位置")
@Getter
@Setter
@Entity
@Table(name = "lsqs_position")
public class Position extends BaseNativeEntity {

    @MetaData(value = "位置名称", comments = "")
    @JsonView(JsonViews.Public.class)
    @Column(unique = true, nullable = false)
    private String name;

    @MetaData(value = "x", comments = "")
    @JsonView(JsonViews.Public.class)
    private Double x;

    @MetaData(value = "y", comments = "")
    @JsonView(JsonViews.Public.class)
    private Double y;

    @MetaData("禁用标识")
    @JsonView({JsonViews.Admin.class})
    private Boolean disabled = false;



}
