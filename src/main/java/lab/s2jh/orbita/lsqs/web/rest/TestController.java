package lab.s2jh.orbita.lsqs.web.rest;

import lab.s2jh.orbita.lsqs.entity.BaseImage;
import lab.s2jh.orbita.lsqs.entity.StoredImage;
import lab.s2jh.orbita.lsqs.service.BaseImageService;
import lab.s2jh.orbita.lsqs.service.StoredImageService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

//@RestController
//@RequestMapping("test")
public class TestController {

    @Autowired
    private BaseImageService baseImageService;

    @Autowired
    private StoredImageService storedImageService;


    //    @GetMapping
    public void baseImage() {
        List<BaseImage> baseImages = baseImageService.findAll();
        baseImages.removeIf(baseImage -> baseImage.getLabel().contains("高光谱"));

        List<StoredImage> storedImages = storedImageService.findAll();

        storedImages.forEach(storedImage -> {
            String phase = storedImage.getPhase();
            int year = -1;
            int month = -1;

            if (phase.contains("年")) {
                year = Integer.parseInt(phase.split("年")[0]);

                if (phase.contains("月")) {
                    month = Integer.parseInt(phase.substring(phase.indexOf("年") + 1, phase.indexOf("月")));
                }
            }

            if (year < 0 || month < 0) {
                System.err.println(storedImage.getPhase());
                return;
            }

            int diff = Integer.MAX_VALUE;
            BaseImage bi = null;
            for (BaseImage baseImage : baseImages) {
                int p = Integer.parseInt(baseImage.getLabel().replace("高光谱", "").replace("高分", "").replace(".", ""));
                int thisDiff = Math.abs(p - Integer.parseInt(String.format("%04d%02d", year, month)));

                if (thisDiff < diff) {
                    bi = baseImage;
                }
                diff = thisDiff;
            }

            storedImage.setBaseImage(bi);
        });

        storedImageService.save(storedImages);


    }


    @GetMapping
    public void dbf() {
        List<StoredImage> storedImages = storedImageService.findAll();

        storedImages.forEach(storedImage -> {
            if (StringUtils.isNotBlank(storedImage.getGeoLayer().getDbfMappingStore())) {
                return;
            }
            String category = storedImage.getLayerCategory().getLabel();
            if (category.contains("叶绿素")) {
                storedImage.getGeoLayer().setDbfMappingStore("[{\"dbf\":\"GRAY_INDEX\",\"replace\":\"浓度(ug/L)\"}]");
            } else if (category.contains("总氮")) {
                storedImage.getGeoLayer().setDbfMappingStore("[{\"dbf\":\"GRAY_INDEX\",\"replace\":\"浓度(mg/L)\"}]");
            } else if (category.contains("总磷")) {
                storedImage.getGeoLayer().setDbfMappingStore("[{\"dbf\":\"GRAY_INDEX\",\"replace\":\"浓度(mg/L)\"}]");
            } else if ( category.contains("透明度")) {
                storedImage.getGeoLayer().setDbfMappingStore("[{\"replace\":\"指数(m)\",\"dbf\":\"GRAY_INDEX\"}]");
            } else if (category.contains("悬浮物")) {
                storedImage.getGeoLayer().setDbfMappingStore("[{\"dbf\":\"GRAY_INDEX\",\"replace\":\"浓度(mg/L)\"}]");
            } else if (category.contains("溶解氧")) {
                storedImage.getGeoLayer().setDbfMappingStore("[{\"dbf\":\"GRAY_INDEX\",\"replace\":\"浓度(mg/L)\"}]");
            }else if (category.contains("化学需氧量")) {
                storedImage.getGeoLayer().setDbfMappingStore("[{\"dbf\":\"GRAY_INDEX\",\"replace\":\"浓度(mg/L)\"}]");
            } else if (category.contains("黑臭水体")) {
                storedImage.getGeoLayer().setDbfMappingStore("[{\"dbf\":\"GRAY_INDEX\",\"replace\":\"浓度(mg/L)\"}]");
            }  else if (category.contains("重要水库富营养化")) {
                storedImage.getGeoLayer().setDbfMappingStore("[{\"dbf\":\"GRAY_INDEX\",\"replace\":\"指数\"}]");
            }  else {
                System.err.println(category);
            }


        });

//        storedImageService.save(storedImages);


    }


}
