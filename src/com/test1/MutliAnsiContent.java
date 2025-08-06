package com.test1;

public class MutliAnsiContent {
	private Integer ansiId;
	private String ansiMethod;
	private boolean isJwtMethod;
	private String jwtSubject;
	private String issuer;
	private String audience;
	private long issuedAt;
	private String userId;
	private String creationDate;
	private String modifiedDate;
	private String entityState;

	public MutliAnsiContent() {

	}

	public MutliAnsiContent(Integer ansiId, String ansiMethod, boolean isJwtMethod, String jwtSubject, String issuer,
			String audience, long issuedAt, String userId, String creationDate, String modifiedDate,
			String entityState) {
		super();
		this.ansiId = ansiId;
		this.ansiMethod = ansiMethod;
		this.isJwtMethod = isJwtMethod;
		this.jwtSubject = jwtSubject;
		this.issuer = issuer;
		this.audience = audience;
		this.issuedAt = issuedAt;
		this.userId = userId;
		this.creationDate = creationDate;
		this.modifiedDate = modifiedDate;
		this.entityState = entityState;
	}

	public Integer getAnsiId() {
		return ansiId;
	}

	public void setAnsiId(Integer ansiId) {
		this.ansiId = ansiId;
	}

	public String getAnsiMethod() {
		return ansiMethod;
	}

	public void setAnsiMethod(String ansiMethod) {
		this.ansiMethod = ansiMethod;
	}

	public boolean isJwtMethod() {
		return isJwtMethod;
	}

	public void setJwtMethod(boolean isJwtMethod) {
		this.isJwtMethod = isJwtMethod;
	}

	public String getJwtSubject() {
		return jwtSubject;
	}

	public void setJwtSubject(String jwtSubject) {
		this.jwtSubject = jwtSubject;
	}

	public String getIssuer() {
		return issuer;
	}

	public void setIssuer(String issuer) {
		this.issuer = issuer;
	}

	public String getAudience() {
		return audience;
	}

	public void setAudience(String audience) {
		this.audience = audience;
	}

	public long getIssuedAt() {
		return issuedAt;
	}

	public void setIssuedAt(long issuedAt) {
		this.issuedAt = issuedAt;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getCreationDate() {
		return creationDate;
	}

	public void setCreationDate(String creationDate) {
		this.creationDate = creationDate;
	}

	public String getModifiedDate() {
		return modifiedDate;
	}

	public void setModifiedDate(String modifiedDate) {
		this.modifiedDate = modifiedDate;
	}

	public String getEntityState() {
		return entityState;
	}

	public void setEntityState(String entityState) {
		this.entityState = entityState;
	}

}
