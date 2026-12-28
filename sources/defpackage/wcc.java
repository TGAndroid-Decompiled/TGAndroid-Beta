package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class wcc extends ibc {
    @Override
    public final String getName() {
        return "messageActionGroupCall";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.call = h4c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.duration = inputSerializedData.readInt32(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2047704898);
        outputSerializedData.writeInt32(this.flags);
        this.call.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.duration);
        }
    }
}
