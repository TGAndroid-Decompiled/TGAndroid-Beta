package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_help_getDeepLinkInfo extends TLMethod<TLRPC.help_DeepLinkInfo> {
    public String path;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1072547679);
        outputSerializedData.writeString(this.path);
    }

    @Override
    public TLRPC.help_DeepLinkInfo deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.help_DeepLinkInfo.TLdeserialize(inputSerializedData, i, z);
    }
}
