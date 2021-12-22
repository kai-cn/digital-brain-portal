package top.x951.generator.mould;

public enum MouldTypeEnum {

	JAVA3("基础Java3.0模板");

	private MouldTypeEnum(String typeName) {
		this.typeName = typeName;
	}

	private String typeName;

	public String getTypeName() {
		return typeName;
	}

}
