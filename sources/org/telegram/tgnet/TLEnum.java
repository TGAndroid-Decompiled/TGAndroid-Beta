package org.telegram.tgnet;
public interface TLEnum {
    boolean is(TLObject tLObject);

    String name();

    void serializeToStream(OutputSerializedData outputSerializedData);
}
