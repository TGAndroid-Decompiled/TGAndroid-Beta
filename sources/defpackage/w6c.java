package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public final class w6c {
    public static final String f;
    public static final String g;
    public final int a;
    public final String b;
    public final int c;
    public final kq4[] d;
    public int e;

    static {
        String str = jhc.a;
        f = "0";
        g = "1";
    }

    public w6c(String str, kq4... kq4VarArr) {
        boolean z;
        int h;
        if (kq4VarArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        x1f.f(z);
        this.b = str;
        this.d = kq4VarArr;
        this.a = kq4VarArr.length;
        String str2 = kq4VarArr[0].t;
        if (TextUtils.isEmpty(str2)) {
            h = pj7.h(kq4VarArr[0].s);
        } else {
            h = pj7.h(str2);
        }
        this.c = h;
        String str3 = kq4VarArr[0].d;
        str3 = (str3 == null || str3.equals("und")) ? "" : "";
        int i = kq4VarArr[0].f | 16384;
        for (int i2 = 1; i2 < kq4VarArr.length; i2++) {
            String str4 = kq4VarArr[i2].d;
            if (!str3.equals((str4 == null || str4.equals("und")) ? "" : "")) {
                b("languages", i2, kq4VarArr[0].d, kq4VarArr[i2].d);
                return;
            } else if (i != (kq4VarArr[i2].f | 16384)) {
                b("role flags", i2, Integer.toBinaryString(kq4VarArr[0].f), Integer.toBinaryString(kq4VarArr[i2].f));
                return;
            }
        }
    }

    public static void b(String str, int i, String str2, String str3) {
        StringBuilder m = nsb.m("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '");
        m.append(str3);
        m.append("' (track ");
        m.append(i);
        m.append(")");
        ald.d("TrackGroup", "", new IllegalStateException(m.toString()));
    }

    public final int a(kq4 kq4Var) {
        int i = 0;
        while (true) {
            kq4[] kq4VarArr = this.d;
            if (i < kq4VarArr.length) {
                if (kq4Var == kq4VarArr[i]) {
                    return i;
                }
                i++;
            } else {
                return -1;
            }
        }
    }

    public final Bundle c() {
        Bundle bundle = new Bundle();
        kq4[] kq4VarArr = this.d;
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(kq4VarArr.length);
        int length = kq4VarArr.length;
        int i = 0;
        while (i < length) {
            kq4 kq4Var = kq4VarArr[i];
            List list = kq4Var.w;
            Bundle bundle2 = new Bundle();
            bundle2.putString(kq4.a0, kq4Var.a);
            bundle2.putString(kq4.b0, kq4Var.b);
            String str = kq4.F0;
            pr5 pr5Var = kq4Var.c;
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(pr5Var.size());
            int size = pr5Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = pr5Var.get(i2);
                i2++;
                a26 a26Var = (a26) obj;
                a26Var.getClass();
                Bundle bundle3 = new Bundle();
                kq4[] kq4VarArr2 = kq4VarArr;
                String str2 = a26Var.a;
                int i3 = length;
                if (str2 != null) {
                    bundle3.putString(a26.c, str2);
                }
                bundle3.putString(a26.d, a26Var.b);
                arrayList2.add(bundle3);
                kq4VarArr = kq4VarArr2;
                length = i3;
            }
            kq4[] kq4VarArr3 = kq4VarArr;
            int i4 = length;
            bundle2.putParcelableArrayList(str, arrayList2);
            bundle2.putString(kq4.c0, kq4Var.d);
            bundle2.putInt(kq4.d0, kq4Var.e);
            bundle2.putInt(kq4.e0, kq4Var.f);
            bundle2.putFloat(kq4.O0, kq4Var.g);
            int i5 = kq4Var.h;
            if (i5 != kq4.Z.h) {
                bundle2.putInt(kq4.G0, i5);
            }
            bundle2.putInt(kq4.f0, kq4Var.i);
            bundle2.putInt(kq4.g0, kq4Var.j);
            bundle2.putString(kq4.h0, kq4Var.l);
            String str3 = kq4Var.n;
            if (str3 != null) {
                bundle2.putString(kq4.K0, str3);
            }
            bundle2.putString(kq4.i0, kq4Var.s);
            bundle2.putString(kq4.j0, kq4Var.t);
            bundle2.putInt(kq4.k0, kq4Var.u);
            for (int i6 = 0; i6 < list.size(); i6++) {
                bundle2.putByteArray(kq4.l0 + "_" + Integer.toString(i6, 36), (byte[]) list.get(i6));
            }
            bundle2.putParcelable(kq4.m0, kq4Var.x);
            bundle2.putLong(kq4.n0, kq4Var.y);
            bundle2.putInt(kq4.o0, kq4Var.A);
            bundle2.putInt(kq4.p0, kq4Var.B);
            bundle2.putInt(kq4.N0, kq4Var.C);
            bundle2.putInt(kq4.I0, kq4Var.D);
            bundle2.putInt(kq4.J0, kq4Var.E);
            bundle2.putFloat(kq4.q0, kq4Var.F);
            bundle2.putInt(kq4.r0, kq4Var.G);
            bundle2.putBoolean(kq4.M0, kq4Var.H);
            bundle2.putFloat(kq4.s0, kq4Var.I);
            bundle2.putByteArray(kq4.t0, kq4Var.J);
            bundle2.putInt(kq4.u0, kq4Var.K);
            en2 en2Var = kq4Var.L;
            if (en2Var != null) {
                String str4 = kq4.v0;
                Bundle bundle4 = new Bundle();
                bundle4.putInt(en2.i, en2Var.a);
                bundle4.putInt(en2.j, en2Var.b);
                bundle4.putInt(en2.k, en2Var.c);
                bundle4.putByteArray(en2.l, en2Var.d);
                bundle4.putInt(en2.m, en2Var.e);
                bundle4.putInt(en2.n, en2Var.f);
                bundle2.putBundle(str4, bundle4);
            }
            bundle2.putInt(kq4.H0, kq4Var.M);
            bundle2.putInt(kq4.w0, kq4Var.N);
            bundle2.putInt(kq4.L0, kq4Var.O);
            bundle2.putInt(kq4.x0, kq4Var.P);
            bundle2.putInt(kq4.y0, kq4Var.Q);
            bundle2.putInt(kq4.z0, kq4Var.R);
            bundle2.putInt(kq4.A0, kq4Var.S);
            bundle2.putInt(kq4.B0, kq4Var.T);
            bundle2.putInt(kq4.D0, kq4Var.V);
            bundle2.putInt(kq4.E0, kq4Var.W);
            bundle2.putInt(kq4.C0, kq4Var.X);
            arrayList.add(bundle2);
            i++;
            kq4VarArr = kq4VarArr3;
            length = i4;
        }
        bundle.putParcelableArrayList(f, arrayList);
        bundle.putString(g, this.b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && w6c.class == obj.getClass()) {
            w6c w6cVar = (w6c) obj;
            if (this.b.equals(w6cVar.b) && Arrays.equals(this.d, w6cVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.e;
        if (i == 0) {
            int hashCode = Arrays.hashCode(this.d) + et2.j(527, 31, this.b);
            this.e = hashCode;
            return hashCode;
        }
        return i;
    }

    public final String toString() {
        return this.b + ": " + Arrays.toString(this.d);
    }
}
