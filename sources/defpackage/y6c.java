package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public final class y6c {
    public static final String f;
    public static final String g;
    public final int a;
    public final String b;
    public final int c;
    public final jq4[] d;
    public int e;

    static {
        String str = mhc.a;
        f = "0";
        g = "1";
    }

    public y6c(String str, jq4... jq4VarArr) {
        boolean z;
        int h;
        if (jq4VarArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        y1f.f(z);
        this.b = str;
        this.d = jq4VarArr;
        this.a = jq4VarArr.length;
        String str2 = jq4VarArr[0].t;
        if (TextUtils.isEmpty(str2)) {
            h = pj7.h(jq4VarArr[0].s);
        } else {
            h = pj7.h(str2);
        }
        this.c = h;
        String str3 = jq4VarArr[0].d;
        str3 = (str3 == null || str3.equals("und")) ? "" : "";
        int i = jq4VarArr[0].f | 16384;
        for (int i2 = 1; i2 < jq4VarArr.length; i2++) {
            String str4 = jq4VarArr[i2].d;
            if (!str3.equals((str4 == null || str4.equals("und")) ? "" : "")) {
                b("languages", i2, jq4VarArr[0].d, jq4VarArr[i2].d);
                return;
            } else if (i != (jq4VarArr[i2].f | 16384)) {
                b("role flags", i2, Integer.toBinaryString(jq4VarArr[0].f), Integer.toBinaryString(jq4VarArr[i2].f));
                return;
            }
        }
    }

    public static void b(String str, int i, String str2, String str3) {
        StringBuilder m = psb.m("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '");
        m.append(str3);
        m.append("' (track ");
        m.append(i);
        m.append(")");
        bld.d("TrackGroup", "", new IllegalStateException(m.toString()));
    }

    public final int a(jq4 jq4Var) {
        int i = 0;
        while (true) {
            jq4[] jq4VarArr = this.d;
            if (i < jq4VarArr.length) {
                if (jq4Var == jq4VarArr[i]) {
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
        jq4[] jq4VarArr = this.d;
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(jq4VarArr.length);
        int length = jq4VarArr.length;
        int i = 0;
        while (i < length) {
            jq4 jq4Var = jq4VarArr[i];
            List list = jq4Var.w;
            Bundle bundle2 = new Bundle();
            bundle2.putString(jq4.a0, jq4Var.a);
            bundle2.putString(jq4.b0, jq4Var.b);
            String str = jq4.F0;
            or5 or5Var = jq4Var.c;
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(or5Var.size());
            int size = or5Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = or5Var.get(i2);
                i2++;
                z16 z16Var = (z16) obj;
                z16Var.getClass();
                Bundle bundle3 = new Bundle();
                jq4[] jq4VarArr2 = jq4VarArr;
                String str2 = z16Var.a;
                int i3 = length;
                if (str2 != null) {
                    bundle3.putString(z16.c, str2);
                }
                bundle3.putString(z16.d, z16Var.b);
                arrayList2.add(bundle3);
                jq4VarArr = jq4VarArr2;
                length = i3;
            }
            jq4[] jq4VarArr3 = jq4VarArr;
            int i4 = length;
            bundle2.putParcelableArrayList(str, arrayList2);
            bundle2.putString(jq4.c0, jq4Var.d);
            bundle2.putInt(jq4.d0, jq4Var.e);
            bundle2.putInt(jq4.e0, jq4Var.f);
            bundle2.putFloat(jq4.O0, jq4Var.g);
            int i5 = jq4Var.h;
            if (i5 != jq4.Z.h) {
                bundle2.putInt(jq4.G0, i5);
            }
            bundle2.putInt(jq4.f0, jq4Var.i);
            bundle2.putInt(jq4.g0, jq4Var.j);
            bundle2.putString(jq4.h0, jq4Var.l);
            String str3 = jq4Var.n;
            if (str3 != null) {
                bundle2.putString(jq4.K0, str3);
            }
            bundle2.putString(jq4.i0, jq4Var.s);
            bundle2.putString(jq4.j0, jq4Var.t);
            bundle2.putInt(jq4.k0, jq4Var.u);
            for (int i6 = 0; i6 < list.size(); i6++) {
                bundle2.putByteArray(jq4.l0 + "_" + Integer.toString(i6, 36), (byte[]) list.get(i6));
            }
            bundle2.putParcelable(jq4.m0, jq4Var.x);
            bundle2.putLong(jq4.n0, jq4Var.y);
            bundle2.putInt(jq4.o0, jq4Var.A);
            bundle2.putInt(jq4.p0, jq4Var.B);
            bundle2.putInt(jq4.N0, jq4Var.C);
            bundle2.putInt(jq4.I0, jq4Var.D);
            bundle2.putInt(jq4.J0, jq4Var.E);
            bundle2.putFloat(jq4.q0, jq4Var.F);
            bundle2.putInt(jq4.r0, jq4Var.G);
            bundle2.putBoolean(jq4.M0, jq4Var.H);
            bundle2.putFloat(jq4.s0, jq4Var.I);
            bundle2.putByteArray(jq4.t0, jq4Var.J);
            bundle2.putInt(jq4.u0, jq4Var.K);
            en2 en2Var = jq4Var.L;
            if (en2Var != null) {
                String str4 = jq4.v0;
                Bundle bundle4 = new Bundle();
                bundle4.putInt(en2.i, en2Var.a);
                bundle4.putInt(en2.j, en2Var.b);
                bundle4.putInt(en2.k, en2Var.c);
                bundle4.putByteArray(en2.l, en2Var.d);
                bundle4.putInt(en2.m, en2Var.e);
                bundle4.putInt(en2.n, en2Var.f);
                bundle2.putBundle(str4, bundle4);
            }
            bundle2.putInt(jq4.H0, jq4Var.M);
            bundle2.putInt(jq4.w0, jq4Var.N);
            bundle2.putInt(jq4.L0, jq4Var.O);
            bundle2.putInt(jq4.x0, jq4Var.P);
            bundle2.putInt(jq4.y0, jq4Var.Q);
            bundle2.putInt(jq4.z0, jq4Var.R);
            bundle2.putInt(jq4.A0, jq4Var.S);
            bundle2.putInt(jq4.B0, jq4Var.T);
            bundle2.putInt(jq4.D0, jq4Var.V);
            bundle2.putInt(jq4.E0, jq4Var.W);
            bundle2.putInt(jq4.C0, jq4Var.X);
            arrayList.add(bundle2);
            i++;
            jq4VarArr = jq4VarArr3;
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
        if (obj != null && y6c.class == obj.getClass()) {
            y6c y6cVar = (y6c) obj;
            if (this.b.equals(y6cVar.b) && Arrays.equals(this.d, y6cVar.d)) {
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
