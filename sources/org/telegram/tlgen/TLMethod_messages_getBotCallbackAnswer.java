package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_getBotCallbackAnswer extends TLMethod<TLRPC.TL_messages_botCallbackAnswer> {
    public byte[] data;
    private int flags;
    public boolean game;
    public int msg_id;
    public TLRPC.InputCheckPasswordSRP password;
    public TLRPC.InputPeer peer;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-1824339449);
        int flag = TLObject.setFlag(this.flags, 2, this.game);
        this.flags = flag;
        boolean z2 = false;
        if (this.data != null) {
            z = true;
        } else {
            z = false;
        }
        int flag2 = TLObject.setFlag(flag, 1, z);
        this.flags = flag2;
        if (this.password != null) {
            z2 = true;
        }
        int flag3 = TLObject.setFlag(flag2, 4, z2);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.msg_id);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeByteArray(this.data);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.password.serializeToStream(outputSerializedData);
        }
    }

    @Override
    public TLRPC.TL_messages_botCallbackAnswer deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_messages_botCallbackAnswer.TLdeserialize(inputSerializedData, i, z);
    }
}
