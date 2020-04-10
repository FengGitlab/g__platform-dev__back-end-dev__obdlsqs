package lab.s2jh.orbita.lsqs.entity;

import lab.s2jh.core.annotation.MetaData;
import lab.s2jh.core.entity.BaseNativeEntity;
import lombok.Data;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

/**
 * @author csc
 * @version V1.0
 * @ClassName: GeoServerInfo
 * @Description: geoserver服务器信息
 * @Date 2020/3/28 0028 下午 3:27
 */
@Data
@Entity
@Table(name = "lsqs_geoserver_info")
@MetaData("GeoServer服务器信息")
public class GeoServerInfo extends BaseNativeEntity {

    @MetaData("名称")
    @Column(nullable = false)
    private  String name;

    @MetaData("服务器路径")
    @Column(nullable = false)
    private String url;

}
