package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class wdc extends gac {
    public xxc price;

    @Override
    public final String getName() {
        return "messageActionSuggestedPostSuccess";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.price = xxc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1780625559);
        this.price.serializeToStream(outputSerializedData);
    }
}
