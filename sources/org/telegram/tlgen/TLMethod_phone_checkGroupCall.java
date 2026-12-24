package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class TLMethod_phone_checkGroupCall extends TLMethod<Vector<Vector.Int>> {
    public TLRPC.InputGroupCall call;
    public ArrayList<Integer> sources = new ArrayList<>();

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1248003721);
        this.call.serializeToStream(outputSerializedData);
        Vector.serializeInt(outputSerializedData, this.sources);
    }

    @Override
    public Vector<Vector.Int> deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return Vector.TLDeserializeInt(inputSerializedData, i, z);
    }
}
