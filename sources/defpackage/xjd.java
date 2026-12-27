package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_wallet;
public final class xjd extends TLMethod {
    private int flags;
    public byte[] new_public_key;
    public ArrayList<byte[]> parts;
    public ogc proof;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_wallet.WalletState.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "wallet.enableBackup";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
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
}
