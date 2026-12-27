package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class y5c extends TLObject {
    public static final int a = 0;
    public int max_id;
    public int min_id;

    @Override
    public final String getName() {
        return "messageRange";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.min_id = inputSerializedData.readInt32(z);
        this.max_id = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(182649427);
        outputSerializedData.writeInt32(this.min_id);
        outputSerializedData.writeInt32(this.max_id);
    }
}
