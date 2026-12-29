package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class w4d extends u4d {
    public boolean creating;
    private int flags;

    @Override
    public final String getName() {
        return "walletStateEmpty";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.creating = TLObject.hasFlag(readInt32, 1);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1665551636);
        int flag = TLObject.setFlag(this.flags, 1, this.creating);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
    }
}
