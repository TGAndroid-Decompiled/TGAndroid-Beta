package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class TLMethod_payments_getStarsRevenueWithdrawalUrl extends TLMethod<TLRPC.TL_payments_starsRevenueWithdrawalUrl> {
    public long amount;
    public int flags;
    public TLRPC.InputCheckPasswordSRP password;
    public TLRPC.InputPeer peer;
    public boolean ton;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(607378578);
        int flag = TLObject.setFlag(this.flags, 1, this.ton);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.peer.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeInt64(this.amount);
        }
        this.password.serializeToStream(outputSerializedData);
    }

    @Override
    public TLRPC.TL_payments_starsRevenueWithdrawalUrl deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_payments_starsRevenueWithdrawalUrl.TLdeserialize(inputSerializedData, i, z);
    }
}
