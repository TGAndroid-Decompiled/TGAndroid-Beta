package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public final class wwe {
    public static final String f;
    public static final String g;
    public final int a;
    public final String b;
    public final int c;
    public final dt4[] d;
    public int e;

    static {
        String str = t7f.a;
        f = "0";
        g = "1";
    }

    public wwe(String str, dt4... dt4VarArr) {
        boolean z;
        int h;
        if (dt4VarArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        evh.f(z);
        this.b = str;
        this.d = dt4VarArr;
        this.a = dt4VarArr.length;
        String str2 = dt4VarArr[0].t;
        if (TextUtils.isEmpty(str2)) {
            h = sm7.h(dt4VarArr[0].s);
        } else {
            h = sm7.h(str2);
        }
        this.c = h;
        String str3 = dt4VarArr[0].d;
        str3 = (str3 == null || str3.equals("und")) ? "" : "";
        int i = dt4VarArr[0].f | 16384;
        for (int i2 = 1; i2 < dt4VarArr.length; i2++) {
            String str4 = dt4VarArr[i2].d;
            if (!str3.equals((str4 == null || str4.equals("und")) ? "" : "")) {
                b("languages", i2, dt4VarArr[0].d, dt4VarArr[i2].d);
                return;
            } else if (i != (dt4VarArr[i2].f | 16384)) {
                b("role flags", i2, Integer.toBinaryString(dt4VarArr[0].f), Integer.toBinaryString(dt4VarArr[i2].f));
                return;
            }
        }
    }

    public static void b(String str, int i, String str2, String str3) {
        StringBuilder n = emb.n("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '");
        n.append(str3);
        n.append("' (track ");
        n.append(i);
        n.append(")");
        cdg.e("TrackGroup", "", new IllegalStateException(n.toString()));
    }

    public final int a(dt4 dt4Var) {
        int i = 0;
        while (true) {
            dt4[] dt4VarArr = this.d;
            if (i < dt4VarArr.length) {
                if (dt4Var == dt4VarArr[i]) {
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
        dt4[] dt4VarArr = this.d;
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(dt4VarArr.length);
        int length = dt4VarArr.length;
        int i = 0;
        while (i < length) {
            dt4 dt4Var = dt4VarArr[i];
            List list = dt4Var.w;
            Bundle bundle2 = new Bundle();
            bundle2.putString(dt4.a0, dt4Var.a);
            bundle2.putString(dt4.b0, dt4Var.b);
            String str = dt4.F0;
            dv5 dv5Var = dt4Var.c;
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(dv5Var.size());
            int size = dv5Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = dv5Var.get(i2);
                i2++;
                u56 u56Var = (u56) obj;
                u56Var.getClass();
                Bundle bundle3 = new Bundle();
                dt4[] dt4VarArr2 = dt4VarArr;
                String str2 = u56Var.a;
                int i3 = length;
                if (str2 != null) {
                    bundle3.putString(u56.c, str2);
                }
                bundle3.putString(u56.d, u56Var.b);
                arrayList2.add(bundle3);
                dt4VarArr = dt4VarArr2;
                length = i3;
            }
            dt4[] dt4VarArr3 = dt4VarArr;
            int i4 = length;
            bundle2.putParcelableArrayList(str, arrayList2);
            bundle2.putString(dt4.c0, dt4Var.d);
            bundle2.putInt(dt4.d0, dt4Var.e);
            bundle2.putInt(dt4.e0, dt4Var.f);
            bundle2.putFloat(dt4.O0, dt4Var.g);
            int i5 = dt4Var.h;
            if (i5 != dt4.Z.h) {
                bundle2.putInt(dt4.G0, i5);
            }
            bundle2.putInt(dt4.f0, dt4Var.i);
            bundle2.putInt(dt4.g0, dt4Var.j);
            bundle2.putString(dt4.h0, dt4Var.l);
            String str3 = dt4Var.n;
            if (str3 != null) {
                bundle2.putString(dt4.K0, str3);
            }
            bundle2.putString(dt4.i0, dt4Var.s);
            bundle2.putString(dt4.j0, dt4Var.t);
            bundle2.putInt(dt4.k0, dt4Var.u);
            for (int i6 = 0; i6 < list.size(); i6++) {
                bundle2.putByteArray(dt4.l0 + "_" + Integer.toString(i6, 36), (byte[]) list.get(i6));
            }
            bundle2.putParcelable(dt4.m0, dt4Var.x);
            bundle2.putLong(dt4.n0, dt4Var.y);
            bundle2.putInt(dt4.o0, dt4Var.A);
            bundle2.putInt(dt4.p0, dt4Var.B);
            bundle2.putInt(dt4.N0, dt4Var.C);
            bundle2.putInt(dt4.I0, dt4Var.D);
            bundle2.putInt(dt4.J0, dt4Var.E);
            bundle2.putFloat(dt4.q0, dt4Var.F);
            bundle2.putInt(dt4.r0, dt4Var.G);
            bundle2.putBoolean(dt4.M0, dt4Var.H);
            bundle2.putFloat(dt4.s0, dt4Var.I);
            bundle2.putByteArray(dt4.t0, dt4Var.J);
            bundle2.putInt(dt4.u0, dt4Var.K);
            wn2 wn2Var = dt4Var.L;
            if (wn2Var != null) {
                String str4 = dt4.v0;
                Bundle bundle4 = new Bundle();
                bundle4.putInt(wn2.j, wn2Var.a);
                bundle4.putInt(wn2.k, wn2Var.b);
                bundle4.putInt(wn2.l, wn2Var.c);
                bundle4.putByteArray(wn2.m, wn2Var.d);
                bundle4.putInt(wn2.n, wn2Var.e);
                bundle4.putInt(wn2.o, wn2Var.f);
                bundle2.putBundle(str4, bundle4);
            }
            bundle2.putInt(dt4.H0, dt4Var.M);
            bundle2.putInt(dt4.w0, dt4Var.N);
            bundle2.putInt(dt4.L0, dt4Var.O);
            bundle2.putInt(dt4.x0, dt4Var.P);
            bundle2.putInt(dt4.y0, dt4Var.Q);
            bundle2.putInt(dt4.z0, dt4Var.R);
            bundle2.putInt(dt4.A0, dt4Var.S);
            bundle2.putInt(dt4.B0, dt4Var.T);
            bundle2.putInt(dt4.D0, dt4Var.V);
            bundle2.putInt(dt4.E0, dt4Var.W);
            bundle2.putInt(dt4.C0, dt4Var.X);
            arrayList.add(bundle2);
            i++;
            dt4VarArr = dt4VarArr3;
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
        if (obj != null && wwe.class == obj.getClass()) {
            wwe wweVar = (wwe) obj;
            if (this.b.equals(wweVar.b) && Arrays.equals(this.d, wweVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.e;
        if (i == 0) {
            int hashCode = Arrays.hashCode(this.d) + du2.k(527, 31, this.b);
            this.e = hashCode;
            return hashCode;
        }
        return i;
    }

    public final String toString() {
        return this.b + ": " + Arrays.toString(this.d);
    }
}
