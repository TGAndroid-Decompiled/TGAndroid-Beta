package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_wallet;
public class TLMethod_wallet_enableBackup extends TLMethod<TL_wallet.WalletState> {
    private int flags;
    public byte[] new_public_key;
    public ArrayList<byte[]> parts = new ArrayList<>();
    public TL_wallet.walletOwnershipProof proof;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(1157678373);
        int i = this.flags;
        boolean z2 = false;
        if (this.new_public_key != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 2, z);
        this.flags = flag;
        if (this.proof != null) {
            z2 = true;
        }
        int flag2 = TLObject.setFlag(flag, 4, z2);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        Vector.serializeByteArray(outputSerializedData, this.parts);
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
