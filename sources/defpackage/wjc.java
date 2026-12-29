package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class wjc extends TLObject {
    public int date;

    @Override
    public final String getName() {
        return "outboxReadDate";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.date = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1001931436);
        outputSerializedData.writeInt32(this.date);
    }
}
