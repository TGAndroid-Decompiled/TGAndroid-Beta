package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class wdd extends udd {
    @Override
    public final String getName() {
        return "messages.dhConfigNotModified";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.random = inputSerializedData.readByteArray(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1058912715);
        outputSerializedData.writeByteArray(this.random);
    }
}
