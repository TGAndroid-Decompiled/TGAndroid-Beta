package defpackage;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.text.Editable;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class yf2 implements r22 {
    public final fg2 a;

    public yf2(fg2 fg2Var) {
        this.a = fg2Var;
    }

    @Override
    public final void e0(Object obj) {
        vf2 vf2Var = new vf2(obj, null, true, (byte) 3);
        fg2 fg2Var = this.a;
        vf2Var.X1 = fg2Var.U1;
        vf2Var.h1(fg2Var.q1.a());
        vf2Var.K1 = new xf2(this, (byte) 1);
        fg2Var.L0(vf2Var);
    }

    @Override
    public final void n(p1 p1Var) {
        p1Var.run();
    }

    @Override
    public final void t0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        fg2 fg2Var = this.a;
        try {
            HashMap<Object, Object> selectedPhotos = fg2Var.N1.p1.getSelectedPhotos();
            if (!selectedPhotos.isEmpty()) {
                ms6 ms6Var = (ms6) selectedPhotos.values().iterator().next();
                String str = ms6Var.h;
                if (str == null) {
                    str = ms6Var.I;
                }
                if (str != null) {
                    File A = qe4.A(4);
                    File file = new File(A, Utilities.b.nextInt() + ".jpg");
                    Point d1 = pl.d1();
                    Bitmap H = dr5.H(str, null, (float) d1.x, (float) d1.y, true);
                    H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                    vf2 vf2Var = new vf2(new p2d(file, file, ""), H, false, (byte) 2);
                    vf2Var.X1 = fg2Var.U1;
                    vf2Var.H1 = false;
                    vf2Var.G1 = false;
                    vf2Var.p1 = 0.2f;
                    vf2Var.h1(fg2Var.q1.a());
                    vf2Var.K1 = new xf2(this, (byte) 0);
                    fg2Var.L0(vf2Var);
                }
            }
        } catch (Throwable th) {
            ve4.g(th, true);
        }
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final boolean z0() {
        System.currentTimeMillis();
        return true;
    }

    @Override
    public final void R() {
    }

    @Override
    public final void b0() {
    }

    @Override
    public final void p0(TLRPC.User user) {
    }

    @Override
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
