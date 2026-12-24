package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_wallet;
public class TLMethod_wallet_getTransactions extends TLMethod<TL_wallet.walletTransactions> {
    private int flags;
    public boolean inbound;
    public int limit;
    public String offset;
    public boolean outbound;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1467807101);
        int flag = TLObject.setFlag(this.flags, 1, this.inbound);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.outbound);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeString(this.offset);
        outputSerializedData.writeInt32(this.limit);
    }

    @Override
    public TL_wallet.walletTransactions deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_wallet.walletTransactions.TLdeserialize(inputSerializedData, i, z);
    }
}
