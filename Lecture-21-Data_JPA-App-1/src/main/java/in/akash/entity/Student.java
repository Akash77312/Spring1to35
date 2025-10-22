package in.akash.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.data.annotation.CreatedDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="STUDENT_DTLS")
public class Student {
	
	
	public Student() {

	}

	public Student(int id, String name, String gender,long rank,String activeSW) {
		super();
		this.id = id;
		this.name = name;
		this.gender = gender;
		this.rank = rank;
		this.activeSW = activeSW;
	}



	@Id
	@Column(name="student_id")
	private int id;
	
	@Column(name="student_name")
	private String name;
	
	@Column(name="student_gender")
	private String gender;
	
	@Column(name="student_rank")
	private long rank;
	
	@Column(name = "ACTIVE_SW")
	private String activeSW;
	
	
	public String getActiveSW() {
		return activeSW;
	}

	public void setActiveSW(String activeSW) {
		this.activeSW = activeSW;
	}



	//****TimeStamp
//	DATE  ---> LocalDate    DATE WITH TIME-->LocalDateTime
	@CreationTimestamp
	@Column(name="CREATED_DATE",updatable = false)
	private LocalDateTime createDate;
	
	@UpdateTimestamp
	@Column(name="UPDATED_DATE",insertable = false)
	private LocalDateTime updateDate;
	
//	**************
	
	

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public long getRank() {
		return rank;
	}

	public void setRank(long rank) {
		this.rank = rank;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public LocalDateTime getCreateDate() {
		return createDate;
	}

	public void setCreateDate(LocalDateTime createDate) {
		this.createDate = createDate;
	}

	public LocalDateTime getUpdateDate() {
		return updateDate;
	}

	public void setUpdateDate(LocalDateTime updateDate) {
		this.updateDate = updateDate;
	}
	
}
