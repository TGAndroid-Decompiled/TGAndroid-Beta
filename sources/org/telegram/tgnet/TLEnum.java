package org.telegram.tgnet;
public interface TLEnum {
    String name();

    void serializeToStream(OutputSerializedData outputSerializedData);
}
