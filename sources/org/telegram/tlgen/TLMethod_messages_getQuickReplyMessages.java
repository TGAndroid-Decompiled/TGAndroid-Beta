package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class TLMethod_messages_getQuickReplyMessages extends TLMethod<TLRPC.messages_Messages> {
    public int flags;
    public long hash;
    public ArrayList<Integer> id = new ArrayList<>();
    public int shortcut_id;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1801153085);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeInt32(this.shortcut_id);
        if (TLObject.hasFlag(this.flags, 1)) {
            Vector.serializeInt(outputSerializedData, this.id);
        }
        outputSerializedData.writeInt64(this.hash);
    }

    @Override
    public TLRPC.messages_Messages deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.messages_Messages.TLdeserialize(inputSerializedData, i, z);
    }
}
