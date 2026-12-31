package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class yxc extends xxc {
    @Override
    public final String getName() {
        return "starsAmount";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.amount = inputSerializedData.readInt64(z);
        this.nanos = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1145654109);
        outputSerializedData.writeInt64(this.amount);
        outputSerializedData.writeInt32(this.nanos);
    }
}
