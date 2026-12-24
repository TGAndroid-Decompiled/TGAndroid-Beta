package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public class TLMethod_account_getPaidMessagesRevenue extends TLMethod<TL_account.paidMessagesRevenue> {
    private int flags;
    public TLRPC.InputPeer parent_peer;
    public TLRPC.InputUser user_id;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(431639143);
        int i = this.flags;
        if (this.parent_peer != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.parent_peer.serializeToStream(outputSerializedData);
        }
        this.user_id.serializeToStream(outputSerializedData);
    }

    @Override
    public TL_account.paidMessagesRevenue deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account.paidMessagesRevenue.TLdeserialize(inputSerializedData, i, z);
    }
}
