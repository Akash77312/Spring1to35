package in.akash.service;

import org.springframework.stereotype.Service;
import in.akash.dao.IReportDao;
import in.akash.dao.ReportDaoImpl;


@Service
public class ReportService {

//	@Autowired  //	it is field Injection  but not recommended due to oops violation.. simple only one line
	private IReportDao reportDao;
	
	
////	Constructor
//	public ReportService() {
//		System.out.println("0-param Constructor..");
//	}
////	if 2 constructor are there 1- is params and 2- is non-params and we not define Autowired then 0-param Constructor called..
////	if only params contructor are there then we dont need for AutoWired

	
	//	@Autowired
	public ReportService(ReportDaoImpl reportDao) {
		System.out.println("Params Constructor..");
		this.reportDao = reportDao;
	}
	
//	if 2 constructor are there 1- is params and 2- is non-params and we not define Autowired then 0-param Constructor called..
	
	
//Setter	
//	@Autowired
//	public void ReportDao(ReportDao reportDao) {
//		System.out.println("ReportDao() method called..");
//		this.reportDao = reportDao;
//	}
	
	public void printName(Integer userId) {
		String nameById = reportDao.getNameById(userId);
		System.out.println(nameById);
	}
}
