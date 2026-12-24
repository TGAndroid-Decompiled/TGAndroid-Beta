package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_photos_updateProfilePhoto;
public final class zv1 extends wt8 {
    public final fi7 a;
    public final a27 b;
    public final aw1 c;

    public zv1(aw1 aw1Var, fi7 fi7Var, a27 a27Var) {
        this.c = aw1Var;
        this.a = fi7Var;
        this.b = a27Var;
    }

    @Override
    public final void L(int i, n0d n0dVar, boolean z, int i2, int i3, boolean z2) {
        gw1 gw1Var = this.c.a;
        fi7 fi7Var = this.a;
        fi7Var.q = true;
        a27 a27Var = this.b;
        if (a27Var.h == null && !a27Var.b) {
            TLMethod_photos_updateProfilePhoto tLMethod_photos_updateProfilePhoto = new TLMethod_photos_updateProfilePhoto();
            TLRPC.TL_inputPhoto tL_inputPhoto = new TLRPC.TL_inputPhoto();
            tLMethod_photos_updateProfilePhoto.id = tL_inputPhoto;
            TLRPC.Photo photo = fi7Var.k.action.photo;
            tL_inputPhoto.id = photo.id;
            tL_inputPhoto.access_hash = photo.access_hash;
            tL_inputPhoto.file_reference = photo.file_reference;
            gw1Var.U.getConnectionsManager().sendRequest(tLMethod_photos_updateProfilePhoto, new ln(this, fi7Var, (byte) 17));
            return;
        }
        yx1 yx1Var = gw1Var.U;
        yv1 yv1Var = new yv1(fi7Var, (byte) 0);
        hx5 parentLayout = yx1Var.getParentLayout();
        int currentAccount = yx1Var.getCurrentAccount();
        m06 m06Var = new m06(0, true, true);
        m06Var.a = yx1Var;
        m06Var.s(a27Var);
        m06Var.b = new cp(currentAccount, yv1Var, parentLayout, m06Var);
    }

    @Override
    public final du8 M(fi7 fi7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.a.U.ob.M(this.a, fileLocation, i, z, false);
    }
}
