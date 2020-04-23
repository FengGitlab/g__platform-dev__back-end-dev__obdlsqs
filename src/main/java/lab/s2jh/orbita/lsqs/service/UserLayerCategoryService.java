package lab.s2jh.orbita.lsqs.service;

import lab.s2jh.core.dao.jpa.BaseDao;
import lab.s2jh.core.service.BaseService;
import lab.s2jh.core.util.OptionTree;
import lab.s2jh.module.auth.entity.User;
import lab.s2jh.orbita.lsqs.dao.LayerCategoryDao;
import lab.s2jh.orbita.lsqs.dao.UserLayerCategoryDao;
import lab.s2jh.orbita.lsqs.entity.LayerCategory;
import lab.s2jh.orbita.lsqs.entity.UserLayerCategory;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class UserLayerCategoryService extends BaseService<UserLayerCategory, Long> {

    @Autowired
    private UserLayerCategoryDao userLayerCategoryDao;

    @Override
    protected BaseDao<UserLayerCategory, Long> getEntityDao() {
        return userLayerCategoryDao;
    }

   public  List<UserLayerCategory> findAllByUser(User user){
        return  userLayerCategoryDao.findAllByUser(user);
    }
}
