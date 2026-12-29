package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class xbe extends TLMethod {
    public ArrayList<v8c> id;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return Vector.TLDeserializeLong(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "photos.deletePhotos";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2016444625);
        Vector.serialize(outputSerializedData, this.id);
    }
}
