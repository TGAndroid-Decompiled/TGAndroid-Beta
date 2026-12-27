package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class wnc extends unc {
    @Override
    public final String getName() {
        return "messages.widgetPublicDataNotModified";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.period = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1189515689);
        outputSerializedData.writeInt32(this.period);
    }
}
