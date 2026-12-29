package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class z1d extends y1d {
    @Override
    public final String getName() {
        return "updateShort";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.update = rvc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.date = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2027216577);
        this.update.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.date);
    }
}
