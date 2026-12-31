package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class z5c extends y5c {
    public h4c peer;
    public long saved_id;

    @Override
    public final String getName() {
        return "inputSavedStarGiftChat";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = h4c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.saved_id = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-251549057);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.saved_id);
    }
}
