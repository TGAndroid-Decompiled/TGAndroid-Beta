package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class xr8 extends js8 {
    public final sy5 a;
    public final ps8 b;
    public final ug7 c;
    public final p07 d;
    public final boolean e;
    public final boolean f;
    public final PhotoViewer g;

    public xr8(PhotoViewer photoViewer, ps8 ps8Var, ug7 ug7Var, p07 p07Var, boolean z, boolean z2) {
        this.g = photoViewer;
        this.b = ps8Var;
        this.c = ug7Var;
        this.d = p07Var;
        this.e = z;
        this.f = z2;
        this.a = photoViewer.E4.o();
    }

    @Override
    public final void L(int i, byc bycVar, boolean z, int i2, int i3, boolean z2) {
        e0(bycVar, z, i2, false, z2);
    }

    @Override
    public final qs8 M(ug7 ug7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ps8 ps8Var = this.b;
        if (ps8Var != null) {
            return ps8Var.M(this.c, null, 0, z, false);
        }
        return null;
    }

    @Override
    public final ug7 V() {
        return this.c;
    }

    @Override
    public final void c(byc bycVar) {
        p07 p07Var = this.d;
        if (!p07Var.w && !p07Var.v && !p07Var.u && bycVar == null && TextUtils.isEmpty(p07Var.a)) {
            return;
        }
        e0(bycVar, false, 0, true, false);
    }

    public final void e0(byc bycVar, boolean z, int i, boolean z2, boolean z3) {
        ug7 ug7Var;
        PhotoViewer photoViewer = this.g;
        if (photoViewer.n4 != null) {
            ow1 ow1Var = null;
            ug7 ug7Var2 = this.c;
            if (z2) {
                ug7Var = ug7Var2;
            } else {
                ug7Var = null;
            }
            p07 p07Var = this.d;
            if (ug7Var != null && !TextUtils.isEmpty(p07Var.a)) {
                ug7Var.y1 = p07Var.a;
                ug7Var.z1 = p07Var.n;
            }
            if (z2 || ug7Var2 == null) {
                zw1 zw1Var = photoViewer.n4;
                ug7Var2 = zw1Var.I5;
                ow1Var = zw1Var.G5;
            }
            ow1 ow1Var2 = ow1Var;
            ug7 ug7Var3 = ug7Var2;
            if (p07Var.b) {
                zw1 zw1Var2 = photoViewer.n4;
                if (bycVar != null) {
                    k5 accountInstance = zw1Var2.getAccountInstance();
                    String str = p07Var.I;
                    long a = photoViewer.n4.a();
                    zw1 zw1Var3 = photoViewer.n4;
                    ug7 ug7Var4 = zw1Var3.p4;
                    ArrayList arrayList = p07Var.n;
                    ug7 ug7Var5 = ug7Var;
                    int i2 = p07Var.x;
                    boolean z4 = p07Var.M;
                    noa.a0(i2, i, a, 0L, 0L, photoViewer.n4.p7(), accountInstance, ow1Var2, ug7Var3, ug7Var4, ug7Var5, photoViewer.n4.B5, zw1Var3.d7(), bycVar, p07Var.a, str, null, arrayList, null, null, z, z3, z4);
                    return;
                }
                ug7 ug7Var6 = ug7Var;
                k5 accountInstance2 = zw1Var2.getAccountInstance();
                String str2 = p07Var.I;
                long a2 = photoViewer.n4.a();
                zw1 zw1Var4 = photoViewer.n4;
                ug7 ug7Var7 = zw1Var4.p4;
                ArrayList arrayList2 = p07Var.n;
                int i3 = p07Var.x;
                boolean z5 = p07Var.M;
                noa.a0(i3, i, a2, 0L, 0L, photoViewer.n4.p7(), accountInstance2, ow1Var2, ug7Var3, ug7Var7, ug7Var6, photoViewer.n4.B5, zw1Var4.d7(), null, p07Var.a, str2, null, arrayList2, null, null, z, z3, z5);
                return;
            }
            ug7 ug7Var8 = ug7Var;
            if (p07Var.h != null) {
                k5 accountInstance3 = photoViewer.n4.getAccountInstance();
                String str3 = p07Var.h;
                String str4 = p07Var.c;
                long a3 = photoViewer.n4.a();
                zw1 zw1Var5 = photoViewer.n4;
                noa.Y(accountInstance3, str3, str4, null, a3, ug7Var3, zw1Var5.p4, ow1Var2, p07Var.n, p07Var.r, null, p07Var.x, ug7Var8, bycVar, z, i, z3, p07Var.a, zw1Var5.d7(), 0L, 0L, photoViewer.n4.p7(), photoViewer.n4.B5);
            } else if (p07Var.I != null) {
                k5 accountInstance4 = photoViewer.n4.getAccountInstance();
                String str5 = p07Var.I;
                String str6 = p07Var.c;
                long a4 = photoViewer.n4.a();
                zw1 zw1Var6 = photoViewer.n4;
                noa.Y(accountInstance4, str5, str6, null, a4, ug7Var3, zw1Var6.p4, ow1Var2, p07Var.n, p07Var.r, null, p07Var.x, ug7Var8, bycVar, z, i, z3, p07Var.a, zw1Var6.d7(), 0L, 0L, photoViewer.n4.p7(), photoViewer.n4.B5);
            }
        }
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final sy5 k(int i) {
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
