package in.akash.dao;

import org.springframework.stereotype.Service;

@Service
public class ReportDao {
	public String getNameById(Integer userId) {
		if(userId==100) {
			return "John";
		}else if(userId==101) {
			return "Akash";
		}else {
			return "Not found!";
		}
	}
}
