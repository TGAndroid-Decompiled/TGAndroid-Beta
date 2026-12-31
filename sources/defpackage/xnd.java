package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class xnd extends TLObject {
    public int count;
    public ArrayList<szc> sets;

    @Override
    public final String getName() {
        return "messages.myStickers";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.count = inputSerializedData.readInt32(z);
        this.sets = Vector.deserialize(inputSerializedData, new mid((byte) 11), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-83926371);
        outputSerializedData.writeInt32(this.count);
        Vector.serialize(outputSerializedData, this.sets);
    }
}
