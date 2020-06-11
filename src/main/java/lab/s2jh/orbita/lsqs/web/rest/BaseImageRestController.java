package lab.s2jh.orbita.lsqs.web.rest;

import com.fasterxml.jackson.annotation.JsonView;
import lab.s2jh.core.web.json.JsonViews;
import lab.s2jh.core.web.view.OperationResult;
import lab.s2jh.orbita.lsqs.service.BaseImageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("base-image")
public class BaseImageRestController {

    @Autowired
    private BaseImageService baseImageService;

    @JsonView(JsonViews.Public.class)
    @GetMapping
    public OperationResult get() {
        return OperationResult.buildSuccessResult(baseImageService.getMenu());
    }

}
