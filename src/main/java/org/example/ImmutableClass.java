package org.example;

public final class ImmutableClass {
    private final String name;
    private final MutableObject internalData;

    public ImmutableClass(String name, MutableObject data) {
        this.name = name;
        this.internalData = new MutableObject(data.getValue());
    }

    public String getName() {
        return name;
    }

    public MutableObject getInternalData() {
        return new MutableObject(internalData.getValue());
    }
}

class MutableObject {
    private String value;

    public MutableObject(String value) { this.value = value; }
    public String getValue() { return value; }
    public void setValue(String value) { this.value = value; }
}