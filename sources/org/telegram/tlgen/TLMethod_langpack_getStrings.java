package org.telegram.tlgen;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class TLMethod_langpack_getStrings extends TLMethod<Vector<TLRPC.LangPackString>> {
    public ArrayList<String> keys = new ArrayList<>();
    public String lang_code;
    public String lang_pack;

    @Override
    public Vector<TLRPC.LangPackString> deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return Vector.TLDeserialize(inputSerializedData, i, z, new ttb((byte) 27));
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-269862909);
        outputSerializedData.writeString(this.lang_pack);
        outputSerializedData.writeString(this.lang_code);
        Vector.serializeString(outputSerializedData, this.keys);
    }
}
