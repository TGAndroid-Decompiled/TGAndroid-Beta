package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
public class TLMethod_wallet_disableBackup extends TLMethod<TL_wallet.WalletState> {
    private int flags;
    public byte[] new_public_key;
    public TLRPC.InputCheckPasswordSRP password;
    public TL_wallet.walletOwnershipProof proof;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        boolean z2;
        outputSerializedData.writeInt32(185331930);
        int i = this.flags;
        boolean z3 = false;
        if (this.password != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        if (this.new_public_key != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        int flag2 = TLObject.setFlag(flag, 2, z2);
        this.flags = flag2;
        if (this.proof != null) {
            z3 = true;
        }
        int flag3 = TLObject.setFlag(flag2, 4, z3);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.password.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeByteArray(this.new_public_key);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.proof.serializeToStream(outputSerializedData);
        }
    }

    @Override
    public TL_wallet.WalletState deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_wallet.WalletState.TLdeserialize(inputSerializedData, i, z);
    }
}
