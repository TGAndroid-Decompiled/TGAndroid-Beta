package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ya2 extends nk8 {
    public final cb2 a;

    public ya2(cb2 cb2Var) {
        this.a = cb2Var;
    }

    @Override
    public final void F() {
        this.a.e.getImageReceiver().v0(true, true);
    }

    @Override
    public final defpackage.vk8 M(defpackage.ca7 r7, org.telegram.tgnet.TLRPC.FileLocation r8, int r9, boolean r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ya2.M(ca7, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):vk8");
    }

    @Override
    public final boolean N() {
        cb2 cb2Var = this.a;
        long j = cb2Var.C0;
        if (j == 0) {
            return true;
        }
        TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
        tL_photos_updateProfilePhoto.bot = cb2Var.getMessagesController().o1(j);
        tL_photos_updateProfilePhoto.flags |= 2;
        tL_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
        cb2Var.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new sf(this, (byte) 12));
        return false;
    }

    @Override
    public final void g(String str, String str2, boolean z) {
        this.a.s.p(str, str2, z);
    }

    @Override
    public final int x() {
        return 1;
    }
}
