package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class x9c extends TLObject {
    public static final int a = 0;
    public String key;
    public y9c value;

    @Override
    public final String getName() {
        return "jsonObjectValue";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.key = inputSerializedData.readString(z);
        this.value = y9c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1059185703);
        outputSerializedData.writeString(this.key);
        this.value.serializeToStream(outputSerializedData);
    }
}
