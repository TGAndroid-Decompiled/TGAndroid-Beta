package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class TLMethod_photos_deletePhotos extends TLMethod<Vector<Vector.Long>> {
    public ArrayList<TLRPC.InputPhoto> id = new ArrayList<>();

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2016444625);
        Vector.serialize(outputSerializedData, this.id);
    }

    @Override
    public Vector<Vector.Long> deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return Vector.TLDeserializeLong(inputSerializedData, i, z);
    }
}
