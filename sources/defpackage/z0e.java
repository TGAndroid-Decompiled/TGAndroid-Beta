package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class z0e extends TLMethod {
    private int flags;
    public p5c parent_peer;
    public d3c peer;
    public boolean unread;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLEnumObject.TLdeserialize(inputSerializedData, i, z, new dhd((byte) 14));
    }

    @Override
    public final String getName() {
        return "messages.markDialogUnread";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1940912392);
        boolean z = true;
        int flag = TLObject.setFlag(this.flags, 1, this.unread);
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
        this.peer.serializeToStream(outputSerializedData);
    }
}
