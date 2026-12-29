package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class yqc extends lqc {
    public long random_id;

    @Override
    public final String getName() {
        return "sendMessageStopDraftAction";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.random_id = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-67566928);
        outputSerializedData.writeInt64(this.random_id);
    }
}
