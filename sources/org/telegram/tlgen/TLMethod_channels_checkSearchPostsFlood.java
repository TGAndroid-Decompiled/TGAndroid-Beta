package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class TLMethod_channels_checkSearchPostsFlood extends TLMethod<TLRPC.SearchPostsFlood> {
    private int flags;
    public String query;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(576090389);
        int i = this.flags;
        if (this.query != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.query);
        }
    }

    @Override
    public TLRPC.SearchPostsFlood deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.SearchPostsFlood.TLdeserialize(inputSerializedData, i, z);
    }
}
