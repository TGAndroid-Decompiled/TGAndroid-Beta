package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class zxc extends xxc {
    @Override
    public final String getName() {
        return "starsTonAmount";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.amount = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1957618656);
        outputSerializedData.writeInt64(this.amount);
    }
}
