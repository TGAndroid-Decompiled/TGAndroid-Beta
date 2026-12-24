package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_getShareThemeBackdrops extends TLMethod<TLRPC.ShareThemeBackdrops> {
    public int hash;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-195453198);
        outputSerializedData.writeInt32(this.hash);
    }

    @Override
    public TLRPC.ShareThemeBackdrops deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.ShareThemeBackdrops.TLdeserialize(inputSerializedData, i, z);
    }
}
