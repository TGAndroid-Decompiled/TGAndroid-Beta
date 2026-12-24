package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_help_getRecentMeUrls extends TLMethod<TLRPC.TL_help_recentMeUrls> {
    public String referer;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1036054804);
        outputSerializedData.writeString(this.referer);
    }

    @Override
    public TLRPC.TL_help_recentMeUrls deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_help_recentMeUrls.TLdeserialize(inputSerializedData, i, z);
    }
}
