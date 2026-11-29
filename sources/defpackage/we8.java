package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class we8 extends if8 {
    public final hp5 a;
    public final of8 b;
    public final s67 c;
    public final lq6 d;
    public final boolean e;
    public final boolean f;
    public final PhotoViewer g;

    public we8(PhotoViewer photoViewer, of8 of8Var, s67 s67Var, lq6 lq6Var, boolean z, boolean z2) {
        this.g = photoViewer;
        this.b = of8Var;
        this.c = s67Var;
        this.d = lq6Var;
        this.e = z;
        this.f = z2;
        this.a = photoViewer.B4.p();
    }

    @Override
    public final void L(int i, qhc qhcVar, boolean z, int i2, int i3, boolean z2) {
        e0(qhcVar, z, i2, false, z2);
    }

    @Override
    public final pf8 M(s67 s67Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        of8 of8Var = this.b;
        if (of8Var != null) {
            return of8Var.M(this.c, null, 0, z, false);
        }
        return null;
    }

    @Override
    public final s67 V() {
        return this.c;
    }

    @Override
    public final void c(qhc qhcVar) {
        lq6 lq6Var = this.d;
        if (!lq6Var.w && !lq6Var.v && !lq6Var.u && qhcVar == null && TextUtils.isEmpty(lq6Var.a)) {
            return;
        }
        e0(qhcVar, false, 0, true, false);
    }

    public final void e0(qhc qhcVar, boolean z, int i, boolean z2, boolean z3) {
        s67 s67Var;
        PhotoViewer photoViewer = this.g;
        if (photoViewer.k4 != null) {
            ov1 ov1Var = null;
            s67 s67Var2 = this.c;
            if (z2) {
                s67Var = s67Var2;
            } else {
                s67Var = null;
            }
            lq6 lq6Var = this.d;
            if (s67Var != null && !TextUtils.isEmpty(lq6Var.a)) {
                s67Var.y1 = lq6Var.a;
                s67Var.z1 = lq6Var.n;
            }
            if (z2 || s67Var2 == null) {
                zv1 zv1Var = photoViewer.k4;
                s67Var2 = zv1Var.F5;
                ov1Var = zv1Var.D5;
            }
            ov1 ov1Var2 = ov1Var;
            s67 s67Var3 = s67Var2;
            if (lq6Var.b) {
                zv1 zv1Var2 = photoViewer.k4;
                if (qhcVar != null) {
                    k5 accountInstance = zv1Var2.getAccountInstance();
                    String str = lq6Var.I;
                    long a = photoViewer.k4.a();
                    zv1 zv1Var3 = photoViewer.k4;
                    s67 s67Var4 = zv1Var3.m4;
                    ArrayList arrayList = lq6Var.n;
                    s67 s67Var5 = s67Var;
                    int i2 = lq6Var.x;
                    boolean z4 = lq6Var.M;
                    jaa.a0(i2, i, a, 0L, 0L, photoViewer.k4.k7(), accountInstance, ov1Var2, s67Var3, s67Var4, s67Var5, photoViewer.k4.y5, zv1Var3.X6(), qhcVar, lq6Var.a, str, null, arrayList, null, null, z, z3, z4);
                    return;
                }
                s67 s67Var6 = s67Var;
                k5 accountInstance2 = zv1Var2.getAccountInstance();
                String str2 = lq6Var.I;
                long a2 = photoViewer.k4.a();
                zv1 zv1Var4 = photoViewer.k4;
                s67 s67Var7 = zv1Var4.m4;
                ArrayList arrayList2 = lq6Var.n;
                int i3 = lq6Var.x;
                boolean z5 = lq6Var.M;
                jaa.a0(i3, i, a2, 0L, 0L, photoViewer.k4.k7(), accountInstance2, ov1Var2, s67Var3, s67Var7, s67Var6, photoViewer.k4.y5, zv1Var4.X6(), null, lq6Var.a, str2, null, arrayList2, null, null, z, z3, z5);
                return;
            }
            s67 s67Var8 = s67Var;
            if (lq6Var.h != null) {
                k5 accountInstance3 = photoViewer.k4.getAccountInstance();
                String str3 = lq6Var.h;
                String str4 = lq6Var.c;
                long a3 = photoViewer.k4.a();
                zv1 zv1Var5 = photoViewer.k4;
                jaa.Y(accountInstance3, str3, str4, null, a3, s67Var3, zv1Var5.m4, ov1Var2, lq6Var.n, lq6Var.r, null, lq6Var.x, s67Var8, qhcVar, z, i, z3, lq6Var.a, zv1Var5.X6(), 0L, 0L, photoViewer.k4.k7(), photoViewer.k4.y5);
            } else if (lq6Var.I != null) {
                k5 accountInstance4 = photoViewer.k4.getAccountInstance();
                String str5 = lq6Var.I;
                String str6 = lq6Var.c;
                long a4 = photoViewer.k4.a();
                zv1 zv1Var6 = photoViewer.k4;
                jaa.Y(accountInstance4, str5, str6, null, a4, s67Var3, zv1Var6.m4, ov1Var2, lq6Var.n, lq6Var.r, null, lq6Var.x, s67Var8, qhcVar, z, i, z3, lq6Var.a, zv1Var6.X6(), 0L, 0L, photoViewer.k4.k7(), photoViewer.k4.y5);
            }
        }
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final hp5 k(int i) {
        return this.a;
    }

    @Override
    public final boolean o() {
        if (this.b != null && this.e) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean q() {
        if (this.b != null && this.f) {
            return true;
        }
        return false;
    }
}
