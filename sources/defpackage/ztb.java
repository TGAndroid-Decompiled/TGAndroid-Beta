package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public class ztb extends iqb {
    @Override
    public final String getName() {
        return "chatForbidden";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readInt64(z);
        this.title = inputSerializedData.readString(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1704108455);
        outputSerializedData.writeInt64(this.id);
        outputSerializedData.writeString(this.title);
    }
}
