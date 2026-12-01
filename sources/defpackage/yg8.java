package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class yg8 extends kh8 {
    public final mq5 a;
    public final qh8 b;
    public final a87 c;
    public final sr6 d;
    public final boolean e;
    public final boolean f;
    public final PhotoViewer g;

    public yg8(PhotoViewer photoViewer, qh8 qh8Var, a87 a87Var, sr6 sr6Var, boolean z, boolean z2) {
        this.g = photoViewer;
        this.b = qh8Var;
        this.c = a87Var;
        this.d = sr6Var;
        this.e = z;
        this.f = z2;
        this.a = photoViewer.B4.p();
    }

    @Override
    public final void L(int i, sjc sjcVar, boolean z, int i2, int i3, boolean z2) {
        e0(sjcVar, z, i2, false, z2);
    }

    @Override
    public final rh8 M(a87 a87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        qh8 qh8Var = this.b;
        if (qh8Var != null) {
            return qh8Var.M(this.c, null, 0, z, false);
        }
        return null;
    }

    @Override
    public final a87 V() {
        return this.c;
    }

    @Override
    public final void c(sjc sjcVar) {
        sr6 sr6Var = this.d;
        if (!sr6Var.w && !sr6Var.v && !sr6Var.u && sjcVar == null && TextUtils.isEmpty(sr6Var.a)) {
            return;
        }
        e0(sjcVar, false, 0, true, false);
    }

    public final void e0(sjc sjcVar, boolean z, int i, boolean z2, boolean z3) {
        a87 a87Var;
        PhotoViewer photoViewer = this.g;
        if (photoViewer.k4 != null) {
            dv1 dv1Var = null;
            a87 a87Var2 = this.c;
            if (z2) {
                a87Var = a87Var2;
            } else {
                a87Var = null;
            }
            sr6 sr6Var = this.d;
            if (a87Var != null && !TextUtils.isEmpty(sr6Var.a)) {
                a87Var.y1 = sr6Var.a;
                a87Var.z1 = sr6Var.n;
            }
            if (z2 || a87Var2 == null) {
                ov1 ov1Var = photoViewer.k4;
                a87Var2 = ov1Var.F5;
                dv1Var = ov1Var.D5;
            }
            dv1 dv1Var2 = dv1Var;
            a87 a87Var3 = a87Var2;
            if (sr6Var.b) {
                ov1 ov1Var2 = photoViewer.k4;
                if (sjcVar != null) {
                    k5 accountInstance = ov1Var2.getAccountInstance();
                    String str = sr6Var.I;
                    long a = photoViewer.k4.a();
                    ov1 ov1Var3 = photoViewer.k4;
                    a87 a87Var4 = ov1Var3.m4;
                    ArrayList arrayList = sr6Var.n;
                    a87 a87Var5 = a87Var;
                    int i2 = sr6Var.x;
                    boolean z4 = sr6Var.M;
                    nca.a0(i2, i, a, 0L, 0L, photoViewer.k4.i7(), accountInstance, dv1Var2, a87Var3, a87Var4, a87Var5, photoViewer.k4.y5, ov1Var3.W6(), sjcVar, sr6Var.a, str, null, arrayList, null, null, z, z3, z4);
                    return;
                }
                a87 a87Var6 = a87Var;
                k5 accountInstance2 = ov1Var2.getAccountInstance();
                String str2 = sr6Var.I;
                long a2 = photoViewer.k4.a();
                ov1 ov1Var4 = photoViewer.k4;
                a87 a87Var7 = ov1Var4.m4;
                ArrayList arrayList2 = sr6Var.n;
                int i3 = sr6Var.x;
                boolean z5 = sr6Var.M;
                nca.a0(i3, i, a2, 0L, 0L, photoViewer.k4.i7(), accountInstance2, dv1Var2, a87Var3, a87Var7, a87Var6, photoViewer.k4.y5, ov1Var4.W6(), null, sr6Var.a, str2, null, arrayList2, null, null, z, z3, z5);
                return;
            }
            a87 a87Var8 = a87Var;
            if (sr6Var.h != null) {
                k5 accountInstance3 = photoViewer.k4.getAccountInstance();
                String str3 = sr6Var.h;
                String str4 = sr6Var.c;
                long a3 = photoViewer.k4.a();
                ov1 ov1Var5 = photoViewer.k4;
                nca.Y(accountInstance3, str3, str4, null, a3, a87Var3, ov1Var5.m4, dv1Var2, sr6Var.n, sr6Var.r, null, sr6Var.x, a87Var8, sjcVar, z, i, z3, sr6Var.a, ov1Var5.W6(), 0L, 0L, photoViewer.k4.i7(), photoViewer.k4.y5);
            } else if (sr6Var.I != null) {
                k5 accountInstance4 = photoViewer.k4.getAccountInstance();
                String str5 = sr6Var.I;
                String str6 = sr6Var.c;
                long a4 = photoViewer.k4.a();
                ov1 ov1Var6 = photoViewer.k4;
                nca.Y(accountInstance4, str5, str6, null, a4, a87Var3, ov1Var6.m4, dv1Var2, sr6Var.n, sr6Var.r, null, sr6Var.x, a87Var8, sjcVar, z, i, z3, sr6Var.a, ov1Var6.W6(), 0L, 0L, photoViewer.k4.i7(), photoViewer.k4.y5);
            }
        }
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final mq5 k(int i) {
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
