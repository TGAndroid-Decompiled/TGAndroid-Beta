package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
public abstract class x0c extends TLObject {
    public boolean archive_and_mute_new_noncontact_peers;
    public lyb disallowed_stargifts;
    public boolean display_gifts_button;
    public int flags;
    public boolean hide_read_marks;
    public boolean keep_archived_folders;
    public boolean keep_archived_unmuted;
    public boolean new_noncontact_peers_require_premium;
    public long noncontact_peers_paid_stars;

    public static x0c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        if (i != -908533988) {
            if (i != -29248689) {
                tLObject = null;
            } else {
                tLObject = new TLObject();
            }
        } else {
            tLObject = new TLObject();
        }
        return (x0c) TLObject.TLdeserialize("GlobalPrivacySettings", tLObject, inputSerializedData, i, z);
    }
}
