package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
public class TLMethod_payments_getSuggestedStarRefBots extends TLMethod<TL_payments.suggestedStarRefBots> {
    private int flags;
    public int limit;
    public String offset;
    public boolean order_by_date;
    public boolean order_by_revenue;
    public TLRPC.InputPeer peer;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(225134839);
        int flag = TLObject.setFlag(this.flags, 1, this.order_by_revenue);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.order_by_date);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.offset);
        outputSerializedData.writeInt32(this.limit);
    }

    @Override
    public TL_payments.suggestedStarRefBots deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_payments.suggestedStarRefBots.TLdeserialize(inputSerializedData, i, z);
    }
}
