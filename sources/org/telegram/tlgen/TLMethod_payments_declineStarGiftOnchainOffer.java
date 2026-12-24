package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_payments_declineStarGiftOnchainOffer extends TLMethod<TLRPC.Updates> {
    public int offer_msg_id;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1511098022);
        outputSerializedData.writeInt32(this.offer_msg_id);
    }

    @Override
    public TLRPC.Updates deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }
}
