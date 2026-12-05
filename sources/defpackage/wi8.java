package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class wi8 extends ij8 {
    public final or5 a;
    public final oj8 b;
    public final e97 c;
    public final ws6 d;
    public final boolean e;
    public final boolean f;
    public final PhotoViewer g;

    public wi8(PhotoViewer photoViewer, oj8 oj8Var, e97 e97Var, ws6 ws6Var, boolean z, boolean z2) {
        this.g = photoViewer;
        this.b = oj8Var;
        this.c = e97Var;
        this.d = ws6Var;
        this.e = z;
        this.f = z2;
        this.a = photoViewer.B4.p();
    }

    @Override
    public final void L(int i, emc emcVar, boolean z, int i2, int i3, boolean z2) {
        e0(emcVar, z, i2, false, z2);
    }

    @Override
    public final pj8 M(e97 e97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        oj8 oj8Var = this.b;
        if (oj8Var != null) {
            return oj8Var.M(this.c, null, 0, z, false);
        }
        return null;
    }

    @Override
    public final e97 V() {
        return this.c;
    }

    @Override
    public final void c(emc emcVar) {
        ws6 ws6Var = this.d;
        if (!ws6Var.w && !ws6Var.v && !ws6Var.u && emcVar == null && TextUtils.isEmpty(ws6Var.a)) {
            return;
        }
        e0(emcVar, false, 0, true, false);
    }

    public final void e0(emc emcVar, boolean z, int i, boolean z2, boolean z3) {
        e97 e97Var;
        PhotoViewer photoViewer = this.g;
        if (photoViewer.k4 != null) {
            qv1 qv1Var = null;
            e97 e97Var2 = this.c;
            if (z2) {
                e97Var = e97Var2;
            } else {
                e97Var = null;
            }
            ws6 ws6Var = this.d;
            if (e97Var != null && !TextUtils.isEmpty(ws6Var.a)) {
                e97Var.y1 = ws6Var.a;
                e97Var.z1 = ws6Var.n;
            }
            if (z2 || e97Var2 == null) {
                bw1 bw1Var = photoViewer.k4;
                e97Var2 = bw1Var.F5;
                qv1Var = bw1Var.D5;
            }
            qv1 qv1Var2 = qv1Var;
            e97 e97Var3 = e97Var2;
            if (ws6Var.b) {
                bw1 bw1Var2 = photoViewer.k4;
                if (emcVar != null) {
                    k5 accountInstance = bw1Var2.getAccountInstance();
                    String str = ws6Var.I;
                    long a = photoViewer.k4.a();
                    bw1 bw1Var3 = photoViewer.k4;
                    e97 e97Var4 = bw1Var3.m4;
                    ArrayList arrayList = ws6Var.n;
                    e97 e97Var5 = e97Var;
                    int i2 = ws6Var.x;
                    boolean z4 = ws6Var.M;
                    kea.a0(i2, i, a, 0L, 0L, photoViewer.k4.j7(), accountInstance, qv1Var2, e97Var3, e97Var4, e97Var5, photoViewer.k4.y5, bw1Var3.X6(), emcVar, ws6Var.a, str, null, arrayList, null, null, z, z3, z4);
                    return;
                }
                e97 e97Var6 = e97Var;
                k5 accountInstance2 = bw1Var2.getAccountInstance();
                String str2 = ws6Var.I;
                long a2 = photoViewer.k4.a();
                bw1 bw1Var4 = photoViewer.k4;
                e97 e97Var7 = bw1Var4.m4;
                ArrayList arrayList2 = ws6Var.n;
                int i3 = ws6Var.x;
                boolean z5 = ws6Var.M;
                kea.a0(i3, i, a2, 0L, 0L, photoViewer.k4.j7(), accountInstance2, qv1Var2, e97Var3, e97Var7, e97Var6, photoViewer.k4.y5, bw1Var4.X6(), null, ws6Var.a, str2, null, arrayList2, null, null, z, z3, z5);
                return;
            }
            e97 e97Var8 = e97Var;
            if (ws6Var.h != null) {
                k5 accountInstance3 = photoViewer.k4.getAccountInstance();
                String str3 = ws6Var.h;
                String str4 = ws6Var.c;
                long a3 = photoViewer.k4.a();
                bw1 bw1Var5 = photoViewer.k4;
                kea.Y(accountInstance3, str3, str4, null, a3, e97Var3, bw1Var5.m4, qv1Var2, ws6Var.n, ws6Var.r, null, ws6Var.x, e97Var8, emcVar, z, i, z3, ws6Var.a, bw1Var5.X6(), 0L, 0L, photoViewer.k4.j7(), photoViewer.k4.y5);
            } else if (ws6Var.I != null) {
                k5 accountInstance4 = photoViewer.k4.getAccountInstance();
                String str5 = ws6Var.I;
                String str6 = ws6Var.c;
                long a4 = photoViewer.k4.a();
                bw1 bw1Var6 = photoViewer.k4;
                kea.Y(accountInstance4, str5, str6, null, a4, e97Var3, bw1Var6.m4, qv1Var2, ws6Var.n, ws6Var.r, null, ws6Var.x, e97Var8, emcVar, z, i, z3, ws6Var.a, bw1Var6.X6(), 0L, 0L, photoViewer.k4.j7(), photoViewer.k4.y5);
            }
        }
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final or5 k(int i) {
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
