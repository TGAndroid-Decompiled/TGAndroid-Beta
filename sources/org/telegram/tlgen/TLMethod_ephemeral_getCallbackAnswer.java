package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class TLMethod_ephemeral_getCallbackAnswer extends TLMethod<TLRPC.TL_messages_botCallbackAnswer> {
    public byte[] data;
    private int flags;
    public int id;
    public TLRPC.InputPeer peer;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(1067738312);
        int i = this.flags;
        if (this.data != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 2, z);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.id);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeByteArray(this.data);
        }
    }

    @Override
    public TLRPC.TL_messages_botCallbackAnswer deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_messages_botCallbackAnswer.TLdeserialize(inputSerializedData, i, z);
    }
}
