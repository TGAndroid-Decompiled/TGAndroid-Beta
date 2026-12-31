package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class ybd extends TLObject {
    public byte[] signature;
    public int timestamp;

    @Override
    public final String getName() {
        return "walletOwnershipProof";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.timestamp = inputSerializedData.readInt32(z);
        this.signature = inputSerializedData.readByteArray(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1622985485);
        outputSerializedData.writeInt32(this.timestamp);
        outputSerializedData.writeByteArray(this.signature);
    }
}
