package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class w0c extends u0c {
    public boolean free;
    public boolean text_color;

    @Override
    public final String getName() {
        return "documentAttributeCustomEmoji";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.free = TLObject.hasFlag(readInt32, 1);
        this.text_color = TLObject.hasFlag(this.flags, 2);
        this.alt = inputSerializedData.readString(z);
        this.stickerset = oac.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-48981863);
        int flag = TLObject.setFlag(this.flags, 1, this.free);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.text_color);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeString(this.alt);
        this.stickerset.serializeToStream(outputSerializedData);
    }
}
