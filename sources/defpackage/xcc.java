package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class xcc extends ibc {
    public int schedule_date;

    @Override
    public final String getName() {
        return "messageActionGroupCallScheduled";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.call = h4c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.schedule_date = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1281329567);
        this.call.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.schedule_date);
    }
}
