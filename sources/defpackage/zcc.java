package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;
public final class zcc extends gac {
    public ArrayList<suc> types;

    @Override
    public final String getName() {
        return "messageActionSecureValuesSent";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.types = Vector.deserializeEnum(inputSerializedData, new nkb((byte) 25), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-648257196);
        Vector.serializeEnum(outputSerializedData, this.types);
    }
}
