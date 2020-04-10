package lab.s2jh.orbita.lsqs.service;

import lab.s2jh.core.dao.jpa.BaseDao;
import lab.s2jh.core.service.BaseService;
import lab.s2jh.orbita.lsqs.dao.GeoServerInfoDao;
import lab.s2jh.orbita.lsqs.entity.GeoServerInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class GeoServerInfoService extends BaseService<GeoServerInfo, Long>{
    
    @Autowired
    private GeoServerInfoDao geoServerInfoDao;

    @Override
    protected BaseDao<GeoServerInfo, Long> getEntityDao() {
        return geoServerInfoDao;
    }

    public List<GeoServerInfo> findAll() {
        return getEntityDao().findAll();
    }

}
