package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class w7d extends v7d {
    public long hash;
    public ArrayList<t7d> providers;

    @Override
    public final String getName() {
        return "agent.providers";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.hash = inputSerializedData.readInt64(z);
        this.providers = Vector.deserialize(inputSerializedData, new wxc((byte) 21), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2027776014);
        outputSerializedData.writeInt64(this.hash);
        Vector.serialize(outputSerializedData, this.providers);
    }
}
