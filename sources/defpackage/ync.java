package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class ync extends xnc {
    @Override
    public final String getName() {
        return "recentMeUrlChat";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.url = inputSerializedData.readString(z);
        this.chat_id = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1294306862);
        outputSerializedData.writeString(this.url);
        outputSerializedData.writeInt64(this.chat_id);
    }
}
