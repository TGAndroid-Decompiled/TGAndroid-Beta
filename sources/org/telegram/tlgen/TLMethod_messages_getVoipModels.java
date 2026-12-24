package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class TLMethod_messages_getVoipModels extends TLMethod<Vector<TLRPC.TL_voipModel>> {
    public int version;

    @Override
    public Vector<TLRPC.TL_voipModel> deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return Vector.TLDeserialize(inputSerializedData, i, z, new stb((byte) 3));
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(546169867);
        outputSerializedData.writeInt32(this.version);
    }
}
