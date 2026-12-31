package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class vxc extends mxc {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-30721);
        this.flags = readInt32;
        this.limited = TLObject.hasFlag(readInt32, 1);
        this.sold_out = TLObject.hasFlag(this.flags, 2);
        this.birthday = TLObject.hasFlag(this.flags, 4);
        this.require_premium = TLObject.hasFlag(this.flags, 128);
        this.limited_per_user = TLObject.hasFlag(this.flags, 256);
        this.peer_color_available = TLObject.hasFlag(this.flags, 1024);
        this.id = inputSerializedData.readInt64(z);
        this.sticker = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.stars = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.availability_remains = inputSerializedData.readInt32(z);
            this.availability_total = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.availability_resale = inputSerializedData.readInt64(z);
        }
        this.convert_stars = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.first_sale_date = inputSerializedData.readInt32(z);
            this.last_sale_date = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.upgrade_stars = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.resell_min_stars = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.title = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.released_by = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.per_user_total = inputSerializedData.readInt32(z);
            this.per_user_remains = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            this.locked_until_date = inputSerializedData.readInt32(z);
        }
        roe.a(this);
    }
}
