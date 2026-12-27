package org.telegram.tgnet;

import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.Vector;
public final class TLEnumObject<T extends TLEnum> extends TLObject {
    public final T value;

    public TLEnumObject(T t) {
        this.value = t;
    }

    public static <T extends TLEnum> TLEnumObject<T> TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z, Vector.TLDeserializer<T> tLDeserializer) {
        T deserialize = tLDeserializer.deserialize(inputSerializedData, i, z);
        if (deserialize != null) {
            return new TLEnumObject<>(deserialize);
        }
        return null;
    }

    @Override
    public String getName() {
        return this.value.name();
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        this.value.serializeToStream(outputSerializedData);
    }
}
