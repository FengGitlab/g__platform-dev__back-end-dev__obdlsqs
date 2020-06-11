package lab.s2jh.orbita.lsqs.dao;


import lab.s2jh.core.dao.jpa.BaseDao;
import lab.s2jh.orbita.lsqs.entity.BaseLayerCategory;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BaseLayerCategoryDao extends BaseDao<BaseLayerCategory, Long> {

    List<BaseLayerCategory> findAllByParentIsNullOrderBySortAsc();

    List<BaseLayerCategory> findAllByParentIsNullAndDisabledOrderBySortAsc(Boolean disabled);

    BaseLayerCategory findFirstByLabel(String label);

    List<BaseLayerCategory> findAllByIdIn(List<Long> ids);

}