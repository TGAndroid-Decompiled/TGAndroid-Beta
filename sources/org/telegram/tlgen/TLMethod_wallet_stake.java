package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_wallet;
public class TLMethod_wallet_stake extends TLMethod<TL_wallet.walletStakingPrepared> {
    public long amount;
    private int flags;
    public boolean stake_all;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(840788815);
        int flag = TLObject.setFlag(this.flags, 1, this.stake_all);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt64(this.amount);
    }

    @Override
    public TL_wallet.walletStakingPrepared deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_wallet.walletStakingPrepared.TLdeserialize(inputSerializedData, i, z);
    }
}
