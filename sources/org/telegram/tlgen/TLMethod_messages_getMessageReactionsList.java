package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_getMessageReactionsList extends TLMethod<TLRPC.TL_messages_messageReactionsList> {
    private int flags;
    public int id;
    public int limit;
    public String offset;
    public TLRPC.InputPeer peer;
    public TLRPC.Reaction reaction;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(1176190792);
        int i = this.flags;
        boolean z2 = false;
        if (this.reaction != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        if (this.offset != null) {
            z2 = true;
        }
        int flag2 = TLObject.setFlag(flag, 2, z2);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.id);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.reaction.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.offset);
        }
        outputSerializedData.writeInt32(this.limit);
    }

    @Override
    public TLRPC.TL_messages_messageReactionsList deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_messages_messageReactionsList.TLdeserialize(inputSerializedData, i, z);
    }
}
