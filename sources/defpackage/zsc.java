package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class zsc extends urc {
    @Override
    public final String getName() {
        return "textUrl";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.text = urc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.url = inputSerializedData.readString(z);
        this.webpage_id = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1009288385);
        this.text.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.url);
        outputSerializedData.writeInt64(this.webpage_id);
    }
}
