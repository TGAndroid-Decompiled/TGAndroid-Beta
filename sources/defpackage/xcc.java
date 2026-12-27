package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xcc extends x9c {
    public long channel_id;
    public boolean exception;
    private int flags;
    public TLRPC.Peer saved_peer_id;

    @Override
    public final String getName() {
        return "updateMonoForumNoPaidException";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.exception = TLObject.hasFlag(readInt32, 1);
        this.channel_id = inputSerializedData.readInt64(z);
        this.saved_peer_id = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1618924792);
        int flag = TLObject.setFlag(this.flags, 1, this.exception);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt64(this.channel_id);
        this.saved_peer_id.serializeToStream(outputSerializedData);
    }
}
