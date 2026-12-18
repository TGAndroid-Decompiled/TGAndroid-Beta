package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class ws0 extends zp {
    public final byte c;
    public final Object d;

    public ws0(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override
    public final int i(int i) {
        int i2;
        ug7 ug7Var;
        pg7 y7;
        int i3;
        mg7 d;
        ug7 ug7Var2;
        pg7 c;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        byte b = this.c;
        int i9 = 0;
        Object obj = this.d;
        switch (b) {
            case 0:
                ((dt0) obj).n.getClass();
                return 1;
            case 1:
                zw1 zw1Var = (zw1) obj;
                iv1 iv1Var = zw1Var.G0;
                int i10 = iv1Var.N;
                if (i < i10 || i >= iv1Var.O || (i2 = i - i10) < 0 || i2 >= iv1Var.G().size() || (y7 = zw1Var.y7((ug7Var = (ug7) zw1Var.G0.G().get(i2)))) == null) {
                    return 1000;
                }
                return y7.d(ug7Var).i;
            case 2:
                b52 b52Var = (b52) obj;
                int i11 = b52Var.N;
                byte b2 = b52Var.Q;
                if (i % b2 != b2 - 1) {
                    i9 = cm.M(5.0f);
                }
                return i11 + i9;
            case 3:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                int d2 = chatAttachAlertPhotoLayout.V.d(i);
                if (d2 != 2 && d2 != 7 && d2 != 8) {
                    return 1;
                }
                return chatAttachAlertPhotoLayout.U.J;
            case 4:
                d24 d24Var = (d24) obj;
                if (d24Var.Y.c.E(i) == null) {
                    return d24Var.J;
                }
                d24Var.z1();
                return d24Var.R.get(i);
            case 5:
                k24 k24Var = (k24) obj;
                if (k24Var.c.d(i) == 2) {
                    return 1;
                }
                return k24Var.h;
            case 6:
                o74 o74Var = (o74) obj;
                i84 i84Var = o74Var.Y;
                if (i == 0) {
                    i84Var.r0.getClass();
                }
                gn9 adapter = i84Var.l0.getAdapter();
                n74 n74Var = i84Var.n0;
                if (adapter == n74Var && n74Var.y.isEmpty()) {
                    return o74Var.J;
                }
                i84Var.r0.getClass();
                o74Var.z1();
                return o74Var.R.get(i);
            case 7:
                if (i == 0 || i == 1 || i == ((e25) obj).f.b() - 1) {
                    return 3;
                }
                return 1;
            case 8:
                u75 u75Var = (u75) obj;
                zd4 zd4Var = u75Var.b2;
                ksc kscVar = u75Var.S1;
                if (kscVar != null && i != 0) {
                    zqc G = kscVar.G(i - 1);
                    if (G == null || (i3 = G.v) == -1) {
                        return zd4Var.J;
                    }
                    return i3;
                }
                return zd4Var.J;
            case 9:
                zb8 zb8Var = (zb8) obj;
                int size = (zb8Var.x0.size() - 1) - i;
                pg7 pg7Var = zb8Var.y0;
                if (pg7Var == null || size < 0 || size >= pg7Var.d.size() || (d = pg7Var.d((ug7) pg7Var.d.get(size))) == null) {
                    return 1000;
                }
                return d.i;
            case 10:
                ph7 ph7Var = (ph7) obj;
                if (i < 0 || i >= ph7Var.r.f.size() || (c = ph7Var.c((ug7Var2 = (ug7) ph7Var.r.f.get(i)))) == null) {
                    return 1000;
                }
                return c.d(ug7Var2).i;
            case 11:
                ui7 ui7Var = (ui7) obj;
                ArrayList arrayList = ui7Var.Q;
                ug7 ug7Var3 = (ug7) arrayList.get((arrayList.size() - 1) - i);
                pg7 j = ui7Var.j(ug7Var3);
                if (j == null) {
                    return 1000;
                }
                return j.d(ug7Var3).i;
            case 12:
                jj8 jj8Var = (jj8) obj;
                if ((i < jj8Var.f0 || i >= jj8Var.g0) && (i < jj8Var.h0 || i >= jj8Var.i0)) {
                    return 3;
                }
                return 1;
            case 13:
                so8 so8Var = (so8) obj;
                if (so8Var.P.d(i) != 1 && !so8Var.c0 && (so8Var.N != null || !TextUtils.isEmpty(so8Var.w))) {
                    int i12 = so8Var.V;
                    byte b3 = so8Var.k0;
                    if (i % b3 != b3 - 1) {
                        i9 = cm.M(2.0f);
                    }
                    return i12 + i9;
                }
                return so8Var.Q.J;
            case 14:
                rf9 rf9Var = (rf9) obj;
                if (rf9Var.e.d(i) != 0) {
                    return 1;
                }
                return rf9Var.r;
            case 15:
                zqc G2 = ((ht9) obj).g2.G(i - 1);
                if (G2 == null || (i4 = G2.v) == -1) {
                    return 3;
                }
                return i4;
            case 16:
                bja bjaVar = (bja) obj;
                zd4 zd4Var2 = bjaVar.U1;
                ksc kscVar2 = bjaVar.a2;
                if (kscVar2 == null) {
                    return zd4Var2.J;
                }
                zqc G3 = kscVar2.G(i - 1);
                if (G3 == null || (i5 = G3.v) == -1) {
                    return zd4Var2.J;
                }
                return i5;
            case 17:
                eja ejaVar = (eja) obj;
                zd4 zd4Var3 = ejaVar.R1;
                ksc kscVar3 = ejaVar.X1;
                if (kscVar3 == null) {
                    return zd4Var3.J;
                }
                zqc G4 = kscVar3.G(i - 1);
                if (G4 == null || (i6 = G4.v) == -1) {
                    return zd4Var3.J;
                }
                return i6;
            case 18:
                t8b t8bVar = (t8b) obj;
                zd4 zd4Var4 = t8bVar.b2;
                o8b o8bVar = t8bVar.e2;
                if (o8bVar != null && i != 0) {
                    zqc G5 = o8bVar.G(i - 1);
                    if (G5 == null || (i7 = G5.v) == -1) {
                        return zd4Var4.J;
                    }
                    return i7;
                }
                return zd4Var4.J;
            case 19:
                lmb lmbVar = (lmb) obj;
                if ((lmbVar.P1 == null || !(lmbVar.m1.e.get(i) instanceof Integer)) && i != lmbVar.m1.h) {
                    return 1;
                }
                return lmbVar.m1.d;
            default:
                zqc G6 = ((wsc) obj).V1.G(i - 1);
                if (G6 == null || (i8 = G6.v) == -1) {
                    return 3;
                }
                return i8;
        }
    }
}
