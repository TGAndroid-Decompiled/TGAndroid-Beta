package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class yxc extends rvc {
    public d3c settings;

    @Override
    public final String getName() {
        return "updateForYouSettings";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.settings = d3c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1239997010);
        this.settings.serializeToStream(outputSerializedData);
    }
}
