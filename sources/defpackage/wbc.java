package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class wbc extends vbc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = g8c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.msg_id = inputSerializedData.readInt32(z);
        this.user_id = inputSerializedData.readInt32(z);
    }
}
