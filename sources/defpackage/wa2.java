package defpackage;

import org.telegram.tgnet.TLRPC;
public final class wa2 extends qj8 {
    public final za2 a;

    public wa2(za2 za2Var) {
        this.a = za2Var;
    }

    @Override
    public final void F() {
        this.a.e.getImageReceiver().v0(true, true);
    }

    @Override
    public final defpackage.xj8 M(defpackage.k97 r7, org.telegram.tgnet.TLRPC.FileLocation r8, int r9, boolean r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wa2.M(k97, org.telegram.tgnet.TLRPC$FileLocation, int, boolean, boolean):xj8");
    }

    @Override
    public final boolean N() {
        za2 za2Var = this.a;
        long j = za2Var.C0;
        if (j == 0) {
            return true;
        }
        TLRPC.TL_photos_updateProfilePhoto tL_photos_updateProfilePhoto = new TLRPC.TL_photos_updateProfilePhoto();
        tL_photos_updateProfilePhoto.bot = za2Var.getMessagesController().o1(j);
        tL_photos_updateProfilePhoto.flags |= 2;
        tL_photos_updateProfilePhoto.id = new TLRPC.TL_inputPhotoEmpty();
        za2Var.getConnectionsManager().sendRequest(tL_photos_updateProfilePhoto, new nf(this, (byte) 12));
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
