package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class w5c extends u5c {
    public y4c community;

    @Override
    public final String getName() {
        return "inputDialogPeerCommunity";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.community = y4c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1777300164);
        this.community.serializeToStream(outputSerializedData);
    }
}
