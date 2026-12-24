package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class xm8 extends kn8 {
    public final iu5 a;
    public final qn8 b;
    public final fc7 c;
    public final xv6 d;
    public final boolean e;
    public final boolean f;
    public final PhotoViewer g;

    public xm8(PhotoViewer photoViewer, qn8 qn8Var, fc7 fc7Var, xv6 xv6Var, boolean z, boolean z2) {
        this.g = photoViewer;
        this.b = qn8Var;
        this.c = fc7Var;
        this.d = xv6Var;
        this.e = z;
        this.f = z2;
        this.a = photoViewer.B4.o();
    }

    @Override
    public final void L(int i, fsc fscVar, boolean z, int i2, int i3, boolean z2) {
        e0(fscVar, z, i2, false, z2);
    }

    @Override
    public final rn8 M(fc7 fc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        qn8 qn8Var = this.b;
        if (qn8Var != null) {
            return qn8Var.M(this.c, null, 0, z, false);
        }
        return null;
    }

    @Override
    public final fc7 V() {
        return this.c;
    }

    @Override
    public final void c(fsc fscVar) {
        xv6 xv6Var = this.d;
        if (!xv6Var.w && !xv6Var.v && !xv6Var.u && fscVar == null && TextUtils.isEmpty(xv6Var.a)) {
            return;
        }
        e0(fscVar, false, 0, true, false);
    }

    public final void e0(fsc fscVar, boolean z, int i, boolean z2, boolean z3) {
        fc7 fc7Var;
        PhotoViewer photoViewer = this.g;
        if (photoViewer.k4 != null) {
            ov1 ov1Var = null;
            fc7 fc7Var2 = this.c;
            if (z2) {
                fc7Var = fc7Var2;
            } else {
                fc7Var = null;
            }
            xv6 xv6Var = this.d;
            if (fc7Var != null && !TextUtils.isEmpty(xv6Var.a)) {
                fc7Var.y1 = xv6Var.a;
                fc7Var.z1 = xv6Var.n;
            }
            if (z2 || fc7Var2 == null) {
                zv1 zv1Var = photoViewer.k4;
                fc7Var2 = zv1Var.G5;
                ov1Var = zv1Var.E5;
            }
            ov1 ov1Var2 = ov1Var;
            fc7 fc7Var3 = fc7Var2;
            if (xv6Var.b) {
                zv1 zv1Var2 = photoViewer.k4;
                if (fscVar != null) {
                    k5 accountInstance = zv1Var2.getAccountInstance();
                    String str = xv6Var.I;
                    long a = photoViewer.k4.a();
                    zv1 zv1Var3 = photoViewer.k4;
                    fc7 fc7Var4 = zv1Var3.n4;
                    ArrayList arrayList = xv6Var.n;
                    fc7 fc7Var5 = fc7Var;
                    int i2 = xv6Var.x;
                    boolean z4 = xv6Var.M;
                    pia.a0(i2, i, a, 0L, 0L, photoViewer.k4.i7(), accountInstance, ov1Var2, fc7Var3, fc7Var4, fc7Var5, photoViewer.k4.z5, zv1Var3.W6(), fscVar, xv6Var.a, str, null, arrayList, null, null, z, z3, z4);
                    return;
                }
                fc7 fc7Var6 = fc7Var;
                k5 accountInstance2 = zv1Var2.getAccountInstance();
                String str2 = xv6Var.I;
                long a2 = photoViewer.k4.a();
                zv1 zv1Var4 = photoViewer.k4;
                fc7 fc7Var7 = zv1Var4.n4;
                ArrayList arrayList2 = xv6Var.n;
                int i3 = xv6Var.x;
                boolean z5 = xv6Var.M;
                pia.a0(i3, i, a2, 0L, 0L, photoViewer.k4.i7(), accountInstance2, ov1Var2, fc7Var3, fc7Var7, fc7Var6, photoViewer.k4.z5, zv1Var4.W6(), null, xv6Var.a, str2, null, arrayList2, null, null, z, z3, z5);
                return;
            }
            fc7 fc7Var8 = fc7Var;
            if (xv6Var.h != null) {
                k5 accountInstance3 = photoViewer.k4.getAccountInstance();
                String str3 = xv6Var.h;
                String str4 = xv6Var.c;
                long a3 = photoViewer.k4.a();
                zv1 zv1Var5 = photoViewer.k4;
                pia.Y(accountInstance3, str3, str4, null, a3, fc7Var3, zv1Var5.n4, ov1Var2, xv6Var.n, xv6Var.r, null, xv6Var.x, fc7Var8, fscVar, z, i, z3, xv6Var.a, zv1Var5.W6(), 0L, 0L, photoViewer.k4.i7(), photoViewer.k4.z5);
            } else if (xv6Var.I != null) {
                k5 accountInstance4 = photoViewer.k4.getAccountInstance();
                String str5 = xv6Var.I;
                String str6 = xv6Var.c;
                long a4 = photoViewer.k4.a();
                zv1 zv1Var6 = photoViewer.k4;
                pia.Y(accountInstance4, str5, str6, null, a4, fc7Var3, zv1Var6.n4, ov1Var2, xv6Var.n, xv6Var.r, null, xv6Var.x, fc7Var8, fscVar, z, i, z3, xv6Var.a, zv1Var6.W6(), 0L, 0L, photoViewer.k4.i7(), photoViewer.k4.z5);
            }
        }
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final iu5 k(int i) {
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
