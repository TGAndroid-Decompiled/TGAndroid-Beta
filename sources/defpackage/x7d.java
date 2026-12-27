package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class x7d extends TLMethod {
    public boolean exclude_pinned;
    private int flags;
    public long hash;
    public int limit;
    public int offset_date;
    public int offset_id;
    public TLRPC.InputPeer offset_peer;
    public TLRPC.InputPeer parent_peer;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return zmc.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.getSavedDialogs";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(512883865);
        boolean z = true;
        int flag = TLObject.setFlag(this.flags, 1, this.exclude_pinned);
        this.flags = flag;
        if (this.parent_peer == null) {
            z = false;
        }
        int flag2 = TLObject.setFlag(flag, 2, z);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.parent_peer.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeInt32(this.offset_date);
        outputSerializedData.writeInt32(this.offset_id);
        this.offset_peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.limit);
        outputSerializedData.writeInt64(this.hash);
    }
}
