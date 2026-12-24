package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
public class TLMethod_phone_getGroupCallStreamRtmpUrl extends TLMethod<TL_phone.groupCallStreamRtmpUrl> {
    private int flags;
    public boolean live_story;
    public TLRPC.InputPeer peer;
    public boolean revoke;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1525991226);
        int flag = TLObject.setFlag(this.flags, 1, this.live_story);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeBool(this.revoke);
    }

    @Override
    public TL_phone.groupCallStreamRtmpUrl deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_phone.groupCallStreamRtmpUrl.TLdeserialize(inputSerializedData, i, z);
    }
}
