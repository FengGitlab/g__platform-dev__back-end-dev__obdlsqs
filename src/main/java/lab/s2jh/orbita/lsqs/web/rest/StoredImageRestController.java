package lab.s2jh.orbita.lsqs.web.rest;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.fasterxml.jackson.annotation.JsonView;
import lab.s2jh.core.web.json.JsonViews;
import lab.s2jh.core.web.view.OperationResult;
import lab.s2jh.orbita.lsqs.entity.GeoLayer;
import lab.s2jh.orbita.lsqs.entity.LayerCategory;
import lab.s2jh.orbita.lsqs.entity.StoredImage;
import lab.s2jh.orbita.lsqs.service.GeoLayerService;
import lab.s2jh.orbita.lsqs.service.LayerCategoryService;
import lab.s2jh.orbita.lsqs.service.StoredImageService;
import org.jsoup.Connection;
import org.jsoup.Jsoup;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.text.ParseException;

@RestController
@RequestMapping("stored-image")
public class StoredImageRestController {

    @Autowired
    private StoredImageService storedImageService;

    @Autowired
    private LayerCategoryService layerCategoryService;

    @Autowired
    private GeoLayerService geoLayerService;

    @JsonView({JsonViews.Public.class})
    @GetMapping
    public OperationResult get(@RequestParam("categoryId") Long categoryId) {
        return OperationResult.buildSuccessResult(
                storedImageService.findAllByCategoryId(categoryId)
        );
    }

    @GetMapping("import")
    public String importFile() throws IOException, ParseException {
        String categoryApi = "https://obdweb.obtdata.com/obdlsqs/stored-image/category?position=%E7%8F%A0%E6%B5%B7%E9%AB%98%E6%96%B0%E5%8C%BA&ACCESS-TOKEN=3ef4f136-3237-4564-8395-23f42cddf834";
        String categoryApiResponse = Jsoup.connect(categoryApi).ignoreContentType(true).method(Connection.Method.GET).execute().body();
        JSONObject categoryApiResponseObj = JSONObject.parseObject(categoryApiResponse);
        JSONArray categoryObjArr = categoryApiResponseObj.getJSONObject("data").getJSONArray("data");
        recurseObj(categoryObjArr, null, 0);
        return "ok";
    }

    private void recurseObj(JSONArray parents, LayerCategory parent, int sort) throws IOException {
        String imageApi = "https://obdweb.obtdata.com/obdlsqs/stored-image/by-category?categoryId={categoryId}&position=%E7%8F%A0%E6%B5%B7%E9%AB%98%E6%96%B0%E5%8C%BA&ACCESS-TOKEN=3ef4f136-3237-4564-8395-23f42cddf834";

        for (int i = 0; i < parents.size(); i++) {
            int childSort = Integer.parseInt(String.format("%d%02d", sort, i + 1));

            JSONObject obj = parents.getJSONObject(i);
            String label = obj.getString("label");
            String value = obj.getString("value");

            LayerCategory layerCategory = new LayerCategory();
            layerCategory.setSort((double) childSort);
            layerCategory.setParent(parent);
            layerCategory.setLabel(label);
            layerCategory = layerCategoryService.save(layerCategory);

            String imageApiResponse = Jsoup.connect(imageApi.replace("{categoryId}", value)).ignoreContentType(true).method(Connection.Method.GET).execute().body();
            JSONObject imageApiResponseObj = JSONObject.parseObject(imageApiResponse);
            JSONArray imageObjArr = imageApiResponseObj.getJSONArray("data");
            for (int j = 0; j < imageObjArr.size(); j++) {
                JSONObject imageObj = imageObjArr.getJSONObject(j);

                GeoLayer geoLayer = new GeoLayer();
                geoLayer.setDbfMappingStore(imageObj.getJSONObject("layer").getString("dbfHeaderMappings"));
                geoLayer.setLayerName(imageObj.getJSONObject("layer").getString("layerName"));
                geoLayer.setWorkspace(imageObj.getJSONObject("layer").getString("workspace"));

                StoredImage storedImage = new StoredImage();
                storedImage.setPhase(imageObj.getString("phase"));
                storedImage.setThematicImage(imageObj.getString("thematicImage"));
                storedImage.setReportFile(imageObj.getString("reportFile"));
                storedImage.setLegendFile(imageObj.getString("legendFile"));
                storedImage.setLayerCategory(layerCategory);
                storedImage.setSort((double) (j + 1));
                storedImage.setGeoLayer(geoLayer);

                storedImageService.save(storedImage);
            }

            JSONArray children = obj.getJSONArray("children");
            if (children != null && children.size() > 0) {
                recurseObj(children, layerCategory, childSort);
            }
        }
    }

}
