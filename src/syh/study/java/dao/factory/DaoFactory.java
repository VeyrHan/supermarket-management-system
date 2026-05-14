package syh.study.java.dao.factory;

import syh.study.java.dao.CategoryDao;
import syh.study.java.dao.ProductDao;
import syh.study.java.dao.ProviderDao;
import syh.study.java.dao.SaleDao;
import syh.study.java.dao.SaleItemDao;
import syh.study.java.dao.SaveRecordDao;
import syh.study.java.dao.StockDao;
import syh.study.java.dao.UnitDao;
import syh.study.java.dao.UserDao;
import syh.study.java.dao.VipDao;
import syh.study.java.dao.impl.CategoryDaoImpl;
import syh.study.java.dao.impl.ProductDaoImpl;
import syh.study.java.dao.impl.ProviderDaoImpl;
import syh.study.java.dao.impl.SaleDaoImpl;
import syh.study.java.dao.impl.SaleItemDaoImpl;
import syh.study.java.dao.impl.SaveRecordDaoImpl;
import syh.study.java.dao.impl.StockDaoImpl;
import syh.study.java.dao.impl.UnitDaoImpl;
import syh.study.java.dao.impl.UserDaoImpl;
import syh.study.java.dao.impl.VipDaoImpl;

public class DaoFactory {
    public static UserDao getUserDao() {
        return new UserDaoImpl();
    }

    public static CategoryDao getCategoryDao() {
        return new CategoryDaoImpl();
    }

    public static UnitDao getUnitDao() {
        return new UnitDaoImpl();
    }

    public static ProviderDao getProviderDao() {
        return new ProviderDaoImpl();
    }

    public static VipDao getVipDao() {
        return new VipDaoImpl();
    }

    public static ProductDao getProductDao() {
        return new ProductDaoImpl();
    }

    public static SaveRecordDao getSaveRecordDao() {
        return new SaveRecordDaoImpl();
    }

    public static StockDao getStockDao() {
        return new StockDaoImpl();
    }

    public static SaleDao getSaleDao() {
        return new SaleDaoImpl();
    }

    public static SaleItemDao getSaleItemDao() {
        return new SaleItemDaoImpl();
    }
}
