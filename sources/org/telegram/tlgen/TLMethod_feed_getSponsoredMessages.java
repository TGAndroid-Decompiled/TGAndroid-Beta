package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class TLMethod_feed_getSponsoredMessages extends TLMethod<TLRPC.messages_SponsoredMessages> {
    private int flags;
    public boolean for_you;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2018568492);
        int flag = TLObject.setFlag(this.flags, 1, this.for_you);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
    }

    @Override
    public TLRPC.messages_SponsoredMessages deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.messages_SponsoredMessages.TLdeserialize(inputSerializedData, i, z);
    }
}
