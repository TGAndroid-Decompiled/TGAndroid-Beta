package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_langpack_getDifference extends TLMethod<TLRPC.TL_langPackDifference> {
    public int from_version;
    public String lang_code;
    public String lang_pack;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-845657435);
        outputSerializedData.writeString(this.lang_pack);
        outputSerializedData.writeString(this.lang_code);
        outputSerializedData.writeInt32(this.from_version);
    }

    @Override
    public TLRPC.TL_langPackDifference deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_langPackDifference.TLdeserialize(inputSerializedData, i, z);
    }
}
