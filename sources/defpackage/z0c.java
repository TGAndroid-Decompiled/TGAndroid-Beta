package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public final class z0c extends y0c {
    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z) & (-193);
        this.flags = readInt32;
        this.archive_and_mute_new_noncontact_peers = TLObject.hasFlag(readInt32, 1);
        this.keep_archived_unmuted = TLObject.hasFlag(this.flags, 2);
        this.keep_archived_folders = TLObject.hasFlag(this.flags, 4);
        this.hide_read_marks = TLObject.hasFlag(this.flags, 8);
        this.new_noncontact_peers_require_premium = TLObject.hasFlag(this.flags, 16);
        if (TLObject.hasFlag(this.flags, 32)) {
            this.noncontact_peers_paid_stars = inputSerializedData.readInt64(z);
        }
    }
}
