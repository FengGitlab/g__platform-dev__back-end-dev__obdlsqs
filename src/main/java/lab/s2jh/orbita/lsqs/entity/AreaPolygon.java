package lab.s2jh.orbita.lsqs.entity;

import com.fasterxml.jackson.annotation.JsonView;
import lab.s2jh.core.annotation.MetaData;
import lab.s2jh.core.entity.BaseNativeEntity;
import lab.s2jh.core.web.json.JsonViews;
import lab.s2jh.module.auth.entity.User;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.geo.Polygon;

import javax.persistence.*;

@MetaData("面积边框")
@Getter
@Setter
@Entity
@Table(name = "lsqs_area_polygon")
public class AreaPolygon extends BaseNativeEntity {

    @JsonView(JsonViews.Admin.class)
    @MetaData(value = "登录账号对象")
    @ManyToOne(cascade = CascadeType.DETACH, fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @MetaData(value = "名称", comments = "")
    @JsonView(JsonViews.Public.class)
    private String name;

    @MetaData(value = "多边形", comments = "")
    @JsonView(JsonViews.Public.class)
    @Lob
    private Polygon polygon;

    @MetaData(value = "面积", comments = "")
    @JsonView(JsonViews.Public.class)
    private Double area;

}
