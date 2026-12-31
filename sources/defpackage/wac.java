package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public class wac extends gac {
    @Override
    public final String getName() {
        return "messageActionChatDeleteUser";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.user_id = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1539362612);
        outputSerializedData.writeInt64(this.user_id);
    }
}
