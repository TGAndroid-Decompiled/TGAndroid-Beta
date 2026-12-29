package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class xic extends sic {
    private int flags;
    public boolean missed;

    @Override
    public final String getName() {
        return "inputMessagesFilterPhoneCalls";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.missed = TLObject.hasFlag(readInt32, 1);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2134272152);
        int flag = TLObject.setFlag(this.flags, 1, this.missed);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
    }
}
