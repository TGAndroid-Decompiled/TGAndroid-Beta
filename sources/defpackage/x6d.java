package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class x6d extends TLMethod {
    public ArrayList<Long> roots;
    public int version;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return Vector.TLDeserialize(inputSerializedData, i, z, new akd((byte) 24));
    }

    @Override
    public final String getName() {
        return "messages.getMapPacks";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-530863222);
        outputSerializedData.writeInt32(this.version);
        Vector.serializeLong(outputSerializedData, this.roots);
    }
}
