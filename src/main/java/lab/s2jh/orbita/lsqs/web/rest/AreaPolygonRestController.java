package lab.s2jh.orbita.lsqs.web.rest;

import com.alibaba.fastjson.JSONObject;
import com.fasterxml.jackson.annotation.JsonView;
import lab.s2jh.core.security.AuthContextHolder;
import lab.s2jh.core.web.json.JsonViews;
import lab.s2jh.core.web.view.OperationResult;
import lab.s2jh.module.auth.entity.User;
import lab.s2jh.orbita.lsqs.entity.AreaPolygon;
import lab.s2jh.orbita.lsqs.service.AreaPolygonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.geo.Point;
import org.springframework.data.geo.Polygon;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("area-polygon")
public class AreaPolygonRestController {

    @Autowired
    private AreaPolygonService areaPolygonService;

    @JsonView(JsonViews.Public.class)
    @GetMapping
    public OperationResult get() {
        User user = AuthContextHolder.findAuthUser();
        if (user == null) {
            return OperationResult.buildUnauthResult();
        }
        return OperationResult.buildSuccessResult(areaPolygonService.findAllByUser(user));
    }

    @JsonView(JsonViews.Public.class)
    @PostMapping
    public OperationResult post(
            @RequestParam String name,
            @RequestParam String polygon,
            @RequestParam Double area
    ) {
        User user = AuthContextHolder.findAuthUser();
        if (user == null) {
            return OperationResult.buildUnauthResult();
        }

        List<Double[]> points = JSONObject.parseArray(polygon, Double[].class);
        Polygon p = new Polygon(points.stream().map(doubles -> new Point(doubles[0], doubles[1])).collect(Collectors.toList()));
        AreaPolygon areaPolygon = new AreaPolygon();
        areaPolygon.setName(name);
        areaPolygon.setArea(area);
        areaPolygon.setPolygon(p);
        areaPolygon.setUser(user);
        return OperationResult.buildSuccessResult(areaPolygonService.save(areaPolygon));
    }

    @JsonView(JsonViews.Public.class)
    @PostMapping("delete")
    public OperationResult delete(Long[] ids) {
        User user = AuthContextHolder.findAuthUser();
        if (user == null) {
            return OperationResult.buildUnauthResult();
        }
        areaPolygonService.deleteByUserAndId(user, ids);
        return OperationResult.buildSuccessResult();
    }

}
