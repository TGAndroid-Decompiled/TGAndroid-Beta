package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class y5d extends s5d {
    @Override
    public final String getName() {
        return "auth.sentCodeTypeFragmentSms";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.url = inputSerializedData.readString(z);
        this.length = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-648651719);
        outputSerializedData.writeString(this.url);
        outputSerializedData.writeInt32(this.length);
    }
}
