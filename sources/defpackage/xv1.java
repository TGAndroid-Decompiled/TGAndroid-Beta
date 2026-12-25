package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_photos_updateProfilePhoto;
public final class xv1 extends ws8 {
    public final qh7 a;
    public final l17 b;
    public final yv1 c;

    public xv1(yv1 yv1Var, qh7 qh7Var, l17 l17Var) {
        this.c = yv1Var;
        this.a = qh7Var;
        this.b = l17Var;
    }

    @Override
    public final void L(int i, bzc bzcVar, boolean z, int i2, int i3, boolean z2) {
        ew1 ew1Var = this.c.a;
        qh7 qh7Var = this.a;
        qh7Var.q = true;
        l17 l17Var = this.b;
        if (l17Var.h == null && !l17Var.b) {
            TLMethod_photos_updateProfilePhoto tLMethod_photos_updateProfilePhoto = new TLMethod_photos_updateProfilePhoto();
            TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
            tLMethod_photos_updateProfilePhoto.id = tL_inputPhoto;
            TLRPC.Photo photo = qh7Var.k.action.photo;
            tL_inputPhoto.id = photo.id;
            tL_inputPhoto.access_hash = photo.access_hash;
            tL_inputPhoto.file_reference = photo.file_reference;
            ew1Var.U.getConnectionsManager().sendRequest(tLMethod_photos_updateProfilePhoto, new ln(this, qh7Var, (byte) 17));
            return;
        }
        wx1 wx1Var = ew1Var.U;
        wv1 wv1Var = new wv1(qh7Var, (byte) 0);
        dx5 parentLayout = wx1Var.getParentLayout();
        int currentAccount = wx1Var.getCurrentAccount();
        i06 i06Var = new i06(0, true, true);
        i06Var.a = wx1Var;
        i06Var.s(l17Var);
        i06Var.b = new cp(currentAccount, wv1Var, parentLayout, i06Var);
    }

    @Override
    public final dt8 M(qh7 qh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.a.U.ob.M(this.a, fileLocation, i, z, false);
    }
}
