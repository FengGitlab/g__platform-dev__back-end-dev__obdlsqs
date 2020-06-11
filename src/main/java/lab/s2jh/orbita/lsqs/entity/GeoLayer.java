package lab.s2jh.orbita.lsqs.entity;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.fasterxml.jackson.annotation.JsonView;
import lab.s2jh.core.annotation.MetaData;
import lab.s2jh.core.entity.BaseNativeEntity;
import lab.s2jh.core.web.json.JsonViews;
import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;

@MetaData("图层")
@Getter
@Setter
@Entity
@Table(name = "lsqs_geo_layer")
public class GeoLayer extends BaseNativeEntity {

    @MetaData(value = "工作空间", comments = "")
    @JsonView(JsonViews.Public.class)
    private String workspace;

    @MetaData(value = "图层名", comments = "")
    @JsonView(JsonViews.Public.class)
    @Column(nullable = false)
    private String layerName;

    @MetaData(value = "dbf映射", comments = "")
    @JsonView(JsonViews.Public.class)
    private String dbfMappingStore;

    @MetaData(value = "图层位置", comments = "")
    @JsonView({JsonViews.Public.class})
    @ManyToOne(cascade = CascadeType.DETACH)
    @JoinColumn(name = "position_id")
    private Position position;

    @MetaData(value = "geoserver信息", comments = "")
    @JsonView({JsonViews.Public.class})
    @ManyToOne(cascade = CascadeType.DETACH)
    @JoinColumn(name = "geoserver_id")
    private GeoServerInfo geoServerInfo;

    @MetaData(value = "关联的底图", comments = "")
    @JsonView({JsonViews.Public.class})
    @ManyToOne(cascade = CascadeType.DETACH)
    @JoinColumn(name = "base_image_id")
    private BaseImage baseImage;

    @Transient
    private Long positionId;

    @Transient
    private Long geoServerId;

    public Long getPositionId() {
        return this.getPosition() != null ? this.getPosition().getId() : null;
    }

    public Long getGeoServerId() {
        return this.getGeoServerInfo()!= null ? this.getGeoServerInfo().getId() : null;
    }

    @Transient
    @JsonView(JsonViews.Public.class)
    public JSONArray getDbfHeaderMappings() {
        return JSONObject.parseArray(dbfMappingStore);
    }

}
