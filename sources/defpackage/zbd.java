package defpackage;

import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;
public enum zbd implements TLEnum {
    walletStakingActionDeposit(1438248251),
    walletStakingActionWithdraw(253279603),
    walletStakingActionWithdrawPending(887385256);
    
    private final int constructor;

    zbd(int i) {
        this.constructor = i;
    }

    @Override
    public final boolean is(TLObject tLObject) {
        return loa.d(this, tLObject);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
