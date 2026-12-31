package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class wrc extends urc {
    @Override
    public final String getName() {
        return "textAutoEmail";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.text = urc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-984177571);
        this.text.serializeToStream(outputSerializedData);
    }
}
