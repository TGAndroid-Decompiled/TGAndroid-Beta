package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_getDiscussionMessage extends TLMethod<TLRPC.TL_messages_discussionMessage> {
    public int msg_id;
    public TLRPC.InputPeer peer;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1147761405);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.msg_id);
    }

    @Override
    public TLRPC.TL_messages_discussionMessage deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.TL_messages_discussionMessage.TLdeserialize(inputSerializedData, i, z);
    }
}
