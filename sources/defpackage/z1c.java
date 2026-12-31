package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class z1c extends x1c {
    @Override
    public final String getName() {
        return "inputGameShortName";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.bot_id = w7c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.short_name = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1020139510);
        this.bot_id.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.short_name);
    }
}
