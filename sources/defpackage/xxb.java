package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class xxb extends TLObject {
    public int period;

    @Override
    public final String getName() {
        return "defaultHistoryTTL";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.period = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1135897376);
        outputSerializedData.writeInt32(this.period);
    }
}
