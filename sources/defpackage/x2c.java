package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class x2c extends v2c {
    public String emoticon;

    @Override
    public final String getName() {
        return "inputMediaDice";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.emoticon = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-428884101);
        outputSerializedData.writeString(this.emoticon);
    }
}
