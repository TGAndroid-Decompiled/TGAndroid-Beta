package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class xvd extends TLMethod {
    public ArrayList<sbc> id = new ArrayList<>();

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return y1d.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "contacts.deleteContacts";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(157945344);
        Vector.serialize(outputSerializedData, this.id);
    }
}
