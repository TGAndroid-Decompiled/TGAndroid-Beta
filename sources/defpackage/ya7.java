package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ya7 implements Runnable {
    public final byte a = 0;
    public final ye7 b;
    public final TLObject c;
    public final long d;

    public ya7(ye7 ye7Var, long j, TLObject tLObject) {
        this.b = ye7Var;
        this.d = j;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.d;
        TLObject tLObject = this.c;
        ye7 ye7Var = this.b;
        switch (b) {
            case 0:
                ye7Var.k0.l(j);
                if (tLObject != null) {
                    TLRPC.TL_messages_peerSettings tL_messages_peerSettings = (TLRPC.TL_messages_peerSettings) tLObject;
                    TLRPC.PeerSettings peerSettings = tL_messages_peerSettings.settings;
                    ye7Var.k4(tL_messages_peerSettings.users, false);
                    ye7Var.d4(tL_messages_peerSettings.chats, false);
                    ye7Var.G4(j, peerSettings);
                    return;
                }
                return;
            default:
                TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                TLRPC.User Y1 = ye7Var.Y1(Long.valueOf(ye7Var.getUserConfig().e()));
                if (Y1 == null) {
                    Y1 = ye7Var.getUserConfig().f();
                    ye7Var.j4(Y1, false, false);
                } else {
                    ye7Var.getUserConfig().v(Y1);
                }
                if (Y1 != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Y1);
                    ye7Var.getMessagesStorage().n1(arrayList, null, false, true);
                    if (tL_photos_photo.photo instanceof TLRPC.TL_photo) {
                        TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                        Y1.photo = tL_userProfilePhoto;
                        tL_userProfilePhoto.has_video = !tL_photos_photo.photo.video_sizes.isEmpty();
                        TLRPC.UserProfilePhoto userProfilePhoto = Y1.photo;
                        TLRPC.Photo photo = tL_photos_photo.photo;
                        userProfilePhoto.photo_id = photo.id;
                        userProfilePhoto.photo_small = ad4.w(photo.sizes, 150, false, null, false).location;
                        Y1.photo.photo_big = ad4.w(tL_photos_photo.photo.sizes, 800, false, null, false).location;
                        Y1.photo.dc_id = tL_photos_photo.photo.dc_id;
                    } else {
                        Y1.photo = new TLRPC.TL_userProfilePhotoEmpty();
                    }
                    TLRPC.UserFull Z1 = ye7Var.Z1(j);
                    if (Z1 != null) {
                        Z1.profile_photo = tL_photos_photo.photo;
                        ye7Var.getMessagesStorage().l2(Z1, false);
                    }
                    ye7Var.getUserConfig().f().photo = Y1.photo;
                    ye7Var.j4(Y1, false, false);
                    ye7Var.getNotificationCenter().k(47, new Object[0]);
                    op7 notificationCenter = ye7Var.getNotificationCenter();
                    int i = ye7.t5;
                    notificationCenter.k(2, 1050111);
                    ye7Var.getNotificationCenter().k(2, 2);
                    ye7Var.getUserConfig().u(true);
                    return;
                }
                return;
        }
    }

    public ya7(ye7 ye7Var, TLObject tLObject, long j) {
        this.b = ye7Var;
        this.c = tLObject;
        this.d = j;
    }
}
