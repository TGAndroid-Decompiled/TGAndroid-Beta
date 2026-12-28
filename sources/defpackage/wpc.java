package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class wpc extends vpc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1)) {
            long readInt64 = inputSerializedData.readInt64(z);
            ?? tLObject = new TLObject();
            tLObject.user_id = readInt64;
            this.sender_id = tLObject;
        }
        long readInt642 = inputSerializedData.readInt64(z);
        ?? tLObject2 = new TLObject();
        tLObject2.user_id = readInt642;
        this.recipient_id = tLObject2;
        this.date = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.message = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }
}
