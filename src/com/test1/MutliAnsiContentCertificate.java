package com.test1;

public class MutliAnsiContentCertificate {
	private Integer ansiId;
	private String certFileName;
	private String certFileType;
	private String certPath;
	private String alias;
	private String passCode;
	private String trustore;
	private String trustorePass;
	private String certKey;
	private String certKeyAlias;
	private String creationDate;
	private String modifiedDate;
	private String entityState;

	public MutliAnsiContentCertificate() {

	}

	public MutliAnsiContentCertificate(Integer ansiId, String certFileName, String certFileType, String certPath,
			String alias, String passCode, String trustore, String trustorePass, String certKey, String certKeyAlias,
			String creationDate, String modifiedDate, String entityState) {
		super();
		this.ansiId = ansiId;
		this.certFileName = certFileName;
		this.certFileType = certFileType;
		this.certPath = certPath;
		this.alias = alias;
		this.passCode = passCode;
		this.trustore = trustore;
		this.trustorePass = trustorePass;
		this.certKey = certKey;
		this.certKeyAlias = certKeyAlias;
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

	public String getCertFileName() {
		return certFileName;
	}

	public void setCertFileName(String certFileName) {
		this.certFileName = certFileName;
	}

	public String getCertFileType() {
		return certFileType;
	}

	public void setCertFileType(String certFileType) {
		this.certFileType = certFileType;
	}

	public String getCertPath() {
		return certPath;
	}

	public void setCertPath(String certPath) {
		this.certPath = certPath;
	}

	public String getAlias() {
		return alias;
	}

	public void setAlias(String alias) {
		this.alias = alias;
	}

	public String getPassCode() {
		return passCode;
	}

	public void setPassCode(String passCode) {
		this.passCode = passCode;
	}

	public String getTrustore() {
		return trustore;
	}

	public void setTrustore(String trustore) {
		this.trustore = trustore;
	}

	public String getTrustorePass() {
		return trustorePass;
	}

	public void setTrustorePass(String trustorePass) {
		this.trustorePass = trustorePass;
	}

	public String getCertKey() {
		return certKey;
	}

	public void setCertKey(String certKey) {
		this.certKey = certKey;
	}

	public String getCertKeyAlias() {
		return certKeyAlias;
	}

	public void setCertKeyAlias(String certKeyAlias) {
		this.certKeyAlias = certKeyAlias;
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
