package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class TLMethod_ephemeral_deleteMessage extends TLMethod<TLRPC.Bool> {
    private int flags;
    public int id;
    public TLRPC.InputPeer peer;
    public TLRPC.InputUser receiver_id;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-1829312617);
        int i = this.flags;
        if (this.peer != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.peer.serializeToStream(outputSerializedData);
        }
        this.receiver_id.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.id);
    }

    @Override
    public TLRPC.Bool deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
    }
}
