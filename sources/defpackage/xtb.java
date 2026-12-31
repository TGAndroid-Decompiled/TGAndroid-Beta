package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public class xtb extends iqb {
    public xtb() {
        this.title = "DELETED";
    }

    @Override
    public final String getName() {
        return "chatEmpty";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(693512293);
        outputSerializedData.writeInt64(this.id);
    }
}
