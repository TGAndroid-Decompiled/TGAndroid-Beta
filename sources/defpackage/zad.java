package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class zad extends TLMethod {
    public long allow_paid_stars;
    public boolean background;
    public boolean clear_draft;
    public int flags;
    public boolean hide_via;
    public String id;
    public TLRPC.InputPeer peer;
    public long query_id;
    public q4c quick_reply_shortcut;
    public long random_id;
    public TLRPC.InputReplyTo reply_to;
    public int schedule_date;
    public TLRPC.InputPeer send_as;
    public boolean silent;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "messages.sendInlineBotResult";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        outputSerializedData.writeInt32(-1060145594);
        int flag = TLObject.setFlag(this.flags, 32, this.silent);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 64, this.background);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 128, this.clear_draft);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 2048, this.hide_via);
        this.flags = flag4;
        boolean z2 = false;
        if (this.reply_to != null) {
            z = true;
        } else {
            z = false;
        }
        int flag5 = TLObject.setFlag(flag4, 1, z);
        this.flags = flag5;
        if (this.quick_reply_shortcut != null) {
            z2 = true;
        }
        int flag6 = TLObject.setFlag(flag5, 131072, z2);
        this.flags = flag6;
        outputSerializedData.writeInt32(flag6);
        this.peer.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.reply_to.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeInt64(this.random_id);
        outputSerializedData.writeInt64(this.query_id);
        outputSerializedData.writeString(this.id);
        if (TLObject.hasFlag(this.flags, 1024)) {
            outputSerializedData.writeInt32(this.schedule_date);
        }
        if (TLObject.hasFlag(this.flags, 8192)) {
            this.send_as.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 131072)) {
            this.quick_reply_shortcut.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2097152)) {
            outputSerializedData.writeInt64(this.allow_paid_stars);
        }
    }
}
