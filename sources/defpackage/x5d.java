package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class x5d extends s5d {
    @Override
    public final String getName() {
        return "auth.sentCodeTypeFlashCall";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.pattern = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1425815847);
        outputSerializedData.writeString(this.pattern);
    }
}
