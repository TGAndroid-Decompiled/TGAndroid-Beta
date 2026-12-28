package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class xlc extends TLObject {
    public boolean bg_danger;
    public boolean bg_primary;
    public boolean bg_success;
    public int flags;
    public boolean link;

    @Override
    public final String getName() {
        return "richButtonStyle";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.bg_primary = TLObject.hasFlag(readInt32, 1);
        this.bg_danger = TLObject.hasFlag(this.flags, 2);
        this.bg_success = TLObject.hasFlag(this.flags, 4);
        this.link = TLObject.hasFlag(this.flags, 8);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(63312061);
        int flag = TLObject.setFlag(this.flags, 1, this.bg_primary);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.bg_danger);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.bg_success);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 8, this.link);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
    }
}
