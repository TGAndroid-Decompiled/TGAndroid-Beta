package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class TLMethod_langpack_getLanguages extends TLMethod<Vector<TLRPC.TL_langPackLanguage>> {
    public String lang_pack;

    @Override
    public Vector<TLRPC.TL_langPackLanguage> deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return Vector.TLDeserialize(inputSerializedData, i, z, new ila((byte) 27));
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1120311183);
        outputSerializedData.writeString(this.lang_pack);
    }
}
