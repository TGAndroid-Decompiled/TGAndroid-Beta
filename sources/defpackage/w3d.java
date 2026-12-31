package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class w3d extends a2d {
    public fxb message;

    @Override
    public final String getName() {
        return "updateEditEphemeralMessage";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.message = fxb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1270583041);
        this.message.serializeToStream(outputSerializedData);
    }
}
