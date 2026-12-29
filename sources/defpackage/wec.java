package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public class wec extends aec {
    @Override
    public final String getName() {
        return "messageActionChatMigrateTo";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.channel_id = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-519864430);
        outputSerializedData.writeInt64(this.channel_id);
    }
}
