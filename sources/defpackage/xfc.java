package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class xfc extends mfc {
    @Override
    public final String getName() {
        return "messageMediaGeo";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.geo = lyb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1457575028);
        this.geo.serializeToStream(outputSerializedData);
    }
}
