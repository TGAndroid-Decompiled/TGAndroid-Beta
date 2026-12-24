package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_payments_getGiveawayInfo extends TLMethod<TLRPC.payments_GiveawayInfo> {
    public int msg_id;
    public TLRPC.InputPeer peer;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-198994907);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.msg_id);
    }

    @Override
    public TLRPC.payments_GiveawayInfo deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.payments_GiveawayInfo.TLdeserialize(inputSerializedData, i, z);
    }
}
