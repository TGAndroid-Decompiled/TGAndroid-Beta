package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public class TLMethod_messages_getReplies extends TLMethod<TLRPC.messages_Messages> {
    public int add_offset;
    public long hash;
    public int limit;
    public int max_id;
    public int min_id;
    public int msg_id;
    public int offset_date;
    public int offset_id;
    public TLRPC.InputPeer peer;

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(584962828);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.msg_id);
        outputSerializedData.writeInt32(this.offset_id);
        outputSerializedData.writeInt32(this.offset_date);
        outputSerializedData.writeInt32(this.add_offset);
        outputSerializedData.writeInt32(this.limit);
        outputSerializedData.writeInt32(this.max_id);
        outputSerializedData.writeInt32(this.min_id);
        outputSerializedData.writeInt64(this.hash);
    }

    @Override
    public TLRPC.messages_Messages deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.messages_Messages.TLdeserialize(inputSerializedData, i, z);
    }
}
