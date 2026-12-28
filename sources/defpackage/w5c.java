package defpackage;

import org.telegram.tgnet.InputSerializedData;
public final class w5c extends v5c {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.chat_id = inputSerializedData.readInt32(z);
    }
}
