package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_wallet;
public class TLMethod_wallet_getUserAddresses extends TLMethod<TL_wallet.userAddresses> {
    private int flags;
    public boolean force;
    public ArrayList<TLRPC.InputUser> id = new ArrayList<>();
    public ArrayList<String> addresses = new ArrayList<>();

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1383456733);
        int flag = TLObject.setFlag(this.flags, 1, this.force);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        Vector.serialize(outputSerializedData, this.id);
        Vector.serializeString(outputSerializedData, this.addresses);
    }

    @Override
    public TL_wallet.userAddresses deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_wallet.userAddresses.TLdeserialize(inputSerializedData, i, z);
    }
}
