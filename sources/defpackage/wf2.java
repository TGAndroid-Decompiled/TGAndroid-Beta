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
import org.telegram.tgnet.tl.TL_stories;
public final class wf2 implements r22 {
    public final x22 a;
    public final TL_stories.TL_premium_boostsStatus b;
    public final stb c;
    public final vu2 d;
    public final long e;
    public final ci1 f;
    public final yi1 h;

    public wf2(x22 x22Var, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, stb stbVar, vu2 vu2Var, long j, ci1 ci1Var, yi1 yi1Var) {
        this.a = x22Var;
        this.b = tL_premium_boostsStatus;
        this.c = stbVar;
        this.d = vu2Var;
        this.e = j;
        this.f = ci1Var;
        this.h = yi1Var;
    }

    @Override
    public final void e0(Object obj) {
        vf2 vf2Var = new vf2(obj, null, true, (byte) 1);
        vf2Var.X1 = this.b;
        vf2Var.a.a = this.c;
        vf2Var.r1 = this.d;
        vf2Var.h1(this.e);
        vf2Var.K1 = new uf2(this.a, this.f, (byte) 1);
        ?? obj2 = new Object();
        obj2.a = true;
        obj2.e = true;
        this.h.showAsSheet(vf2Var, obj2);
    }

    @Override
    public final void n(p1 p1Var) {
        p1Var.run();
    }

    @Override
    public final void t0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        x22 x22Var = this.a;
        try {
            HashMap<Object, Object> selectedPhotos = x22Var.p1.getSelectedPhotos();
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
                    vf2 vf2Var = new vf2(new p2d(file, file, ""), H, false, (byte) 0);
                    vf2Var.X1 = this.b;
                    vf2Var.a.a = this.c;
                    vf2Var.r1 = this.d;
                    vf2Var.H1 = false;
                    vf2Var.G1 = false;
                    vf2Var.p1 = 0.2f;
                    vf2Var.h1(this.e);
                    vf2Var.K1 = new uf2(x22Var, this.f, (byte) 0);
                    ?? obj = new Object();
                    obj.a = true;
                    obj.e = true;
                    this.h.showAsSheet(vf2Var, obj);
                    x22Var.dismiss();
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
