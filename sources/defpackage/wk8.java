package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class wk8 extends hl8 {
    public final au5 a;
    public final nl8 b;
    public final xa7 c;
    public final uu6 d;
    public final boolean e;
    public final boolean f;
    public final PhotoViewer g;

    public wk8(PhotoViewer photoViewer, nl8 nl8Var, xa7 xa7Var, uu6 uu6Var, boolean z, boolean z2) {
        this.g = photoViewer;
        this.b = nl8Var;
        this.c = xa7Var;
        this.d = uu6Var;
        this.e = z;
        this.f = z2;
        this.a = photoViewer.E4.o();
    }

    @Override
    public final void L(int i, daf dafVar, boolean z, int i2, int i3, boolean z2) {
        e0(dafVar, z, i2, false, z2);
    }

    @Override
    public final ol8 M(xa7 xa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        nl8 nl8Var = this.b;
        if (nl8Var != null) {
            return nl8Var.M(this.c, null, 0, z, false);
        }
        return null;
    }

    @Override
    public final xa7 V() {
        return this.c;
    }

    @Override
    public final void c(daf dafVar) {
        uu6 uu6Var = this.d;
        if (!uu6Var.w && !uu6Var.v && !uu6Var.u && dafVar == null && TextUtils.isEmpty(uu6Var.a)) {
            return;
        }
        e0(dafVar, false, 0, true, false);
    }

    public final void e0(daf dafVar, boolean z, int i, boolean z2, boolean z3) {
        xa7 xa7Var;
        PhotoViewer photoViewer = this.g;
        if (photoViewer.n4 != null) {
            pv1 pv1Var = null;
            xa7 xa7Var2 = this.c;
            if (z2) {
                xa7Var = xa7Var2;
            } else {
                xa7Var = null;
            }
            uu6 uu6Var = this.d;
            if (xa7Var != null && !TextUtils.isEmpty(uu6Var.a)) {
                xa7Var.y1 = uu6Var.a;
                xa7Var.z1 = uu6Var.n;
            }
            if (z2 || xa7Var2 == null) {
                yv1 yv1Var = photoViewer.n4;
                xa7Var2 = yv1Var.K5;
                pv1Var = yv1Var.I5;
            }
            pv1 pv1Var2 = pv1Var;
            xa7 xa7Var3 = xa7Var2;
            if (uu6Var.b) {
                yv1 yv1Var2 = photoViewer.n4;
                if (dafVar != null) {
                    j5 accountInstance = yv1Var2.getAccountInstance();
                    String str = uu6Var.I;
                    long a = photoViewer.n4.a();
                    yv1 yv1Var3 = photoViewer.n4;
                    xa7 xa7Var4 = yv1Var3.q4;
                    ArrayList arrayList = uu6Var.n;
                    xa7 xa7Var5 = xa7Var;
                    int i2 = uu6Var.x;
                    boolean z4 = uu6Var.M;
                    vfa.a0(i2, i, a, 0L, 0L, photoViewer.n4.t7(), accountInstance, pv1Var2, xa7Var3, xa7Var4, xa7Var5, photoViewer.n4.D5, yv1Var3.h7(), dafVar, uu6Var.a, str, null, arrayList, null, null, z, z3, z4);
                    return;
                }
                xa7 xa7Var6 = xa7Var;
                j5 accountInstance2 = yv1Var2.getAccountInstance();
                String str2 = uu6Var.I;
                long a2 = photoViewer.n4.a();
                yv1 yv1Var4 = photoViewer.n4;
                xa7 xa7Var7 = yv1Var4.q4;
                ArrayList arrayList2 = uu6Var.n;
                int i3 = uu6Var.x;
                boolean z5 = uu6Var.M;
                vfa.a0(i3, i, a2, 0L, 0L, photoViewer.n4.t7(), accountInstance2, pv1Var2, xa7Var3, xa7Var7, xa7Var6, photoViewer.n4.D5, yv1Var4.h7(), null, uu6Var.a, str2, null, arrayList2, null, null, z, z3, z5);
                return;
            }
            xa7 xa7Var8 = xa7Var;
            if (uu6Var.h != null) {
                j5 accountInstance3 = photoViewer.n4.getAccountInstance();
                String str3 = uu6Var.h;
                String str4 = uu6Var.c;
                long a3 = photoViewer.n4.a();
                yv1 yv1Var5 = photoViewer.n4;
                vfa.Y(accountInstance3, str3, str4, null, a3, xa7Var3, yv1Var5.q4, pv1Var2, uu6Var.n, uu6Var.r, null, uu6Var.x, xa7Var8, dafVar, z, i, z3, uu6Var.a, yv1Var5.h7(), 0L, 0L, photoViewer.n4.t7(), photoViewer.n4.D5);
            } else if (uu6Var.I != null) {
                j5 accountInstance4 = photoViewer.n4.getAccountInstance();
                String str5 = uu6Var.I;
                String str6 = uu6Var.c;
                long a4 = photoViewer.n4.a();
                yv1 yv1Var6 = photoViewer.n4;
                vfa.Y(accountInstance4, str5, str6, null, a4, xa7Var3, yv1Var6.q4, pv1Var2, uu6Var.n, uu6Var.r, null, uu6Var.x, xa7Var8, dafVar, z, i, z3, uu6Var.a, yv1Var6.h7(), 0L, 0L, photoViewer.n4.t7(), photoViewer.n4.D5);
            }
        }
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final au5 k(int i) {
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
