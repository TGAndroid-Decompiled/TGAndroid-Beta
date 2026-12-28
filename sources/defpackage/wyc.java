package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class wyc extends zsc {
    public boolean available;
    private int flags;
    public int left;
    public long min_amount;
    public String relayer_address;
    public int reset_at;

    @Override
    public final String getName() {
        return "updateWalletGaslessInfo";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.available = TLObject.hasFlag(readInt32, 1);
        this.left = inputSerializedData.readInt32(z);
        this.reset_at = inputSerializedData.readInt32(z);
        this.min_amount = inputSerializedData.readInt64(z);
        this.relayer_address = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1464984404);
        int flag = TLObject.setFlag(this.flags, 1, this.available);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt32(this.left);
        outputSerializedData.writeInt32(this.reset_at);
        outputSerializedData.writeInt64(this.min_amount);
        outputSerializedData.writeString(this.relayer_address);
    }
}
