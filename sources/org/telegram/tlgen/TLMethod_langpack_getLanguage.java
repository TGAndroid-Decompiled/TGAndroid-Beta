package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_langpack_getLanguage extends TLMethod<TLRPC.TL_langPackLanguage> {
    public String lang_code;
    public String lang_pack;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1784243458);
        outputSerializedData.writeString(this.lang_pack);
        outputSerializedData.writeString(this.lang_code);
    }

    @Override
    public TLRPC.TL_langPackLanguage deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_langPackLanguage.TLdeserialize(inputSerializedData, i, z);
    }
}
