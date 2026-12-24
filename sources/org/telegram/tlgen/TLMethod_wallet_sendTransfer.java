package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class TLMethod_wallet_sendTransfer extends TLMethod<TLRPC.Updates> {
    public byte[] data_gasless;
    public byte[] data_normal;
    private int flags;
    public String gaslessMessageBodyHash;
    public String normalMessageBodyHash;
    public long random_id;
    public TLRPC.InputUser user_id;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-639247902);
        int i = this.flags;
        if (this.data_gasless != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeByteArray(this.data_normal);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeByteArray(this.data_gasless);
        }
        this.user_id.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.random_id);
    }

    @Override
    public TLRPC.Updates deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }
}
