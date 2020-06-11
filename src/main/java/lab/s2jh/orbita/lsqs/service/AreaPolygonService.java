package lab.s2jh.orbita.lsqs.service;

import lab.s2jh.core.service.BaseService;
import lab.s2jh.module.auth.entity.User;
import lab.s2jh.orbita.lsqs.dao.AreaPolygonDao;
import lab.s2jh.orbita.lsqs.entity.AreaPolygon;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;

@Service
@Transactional
public class AreaPolygonService extends BaseService<AreaPolygon, Long> {

    @Autowired
    private AreaPolygonDao areaPolygonDao;

    @Override
    protected AreaPolygonDao getEntityDao() {
        return areaPolygonDao;
    }

    public List<AreaPolygon> findAllByUser(User user) {
        return getEntityDao().findAllByUser(user);
    }

    public void deleteByUserAndId(User user, Long[] ids) {
        areaPolygonDao.deleteAllByUserAndIdIn(user, Arrays.asList(ids));
    }

}
