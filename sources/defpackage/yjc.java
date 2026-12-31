package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class yjc extends wjc {
    public String name;

    @Override
    public final String getName() {
        return "pageBlockAnchor";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.name = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-837994576);
        outputSerializedData.writeString(this.name);
    }
}
