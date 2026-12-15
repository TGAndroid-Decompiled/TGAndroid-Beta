package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public final class zbc {
    public static final String f;
    public static final String g;
    public final int a;
    public final String b;
    public final int c;
    public final hs4[] d;
    public int e;

    static {
        String str = nmc.a;
        f = "0";
        g = "1";
    }

    public zbc(String str, hs4... hs4VarArr) {
        boolean z;
        int h;
        if (hs4VarArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        k7f.f(z);
        this.b = str;
        this.d = hs4VarArr;
        this.a = hs4VarArr.length;
        String str2 = hs4VarArr[0].t;
        if (TextUtils.isEmpty(str2)) {
            h = tm7.h(hs4VarArr[0].s);
        } else {
            h = tm7.h(str2);
        }
        this.c = h;
        String str3 = hs4VarArr[0].d;
        str3 = (str3 == null || str3.equals("und")) ? "" : "";
        int i = hs4VarArr[0].f | 16384;
        for (int i2 = 1; i2 < hs4VarArr.length; i2++) {
            String str4 = hs4VarArr[i2].d;
            if (!str3.equals((str4 == null || str4.equals("und")) ? "" : "")) {
                b("languages", i2, hs4VarArr[0].d, hs4VarArr[i2].d);
                return;
            } else if (i != (hs4VarArr[i2].f | 16384)) {
                b("role flags", i2, Integer.toBinaryString(hs4VarArr[0].f), Integer.toBinaryString(hs4VarArr[i2].f));
                return;
            }
        }
    }

    public static void b(String str, int i, String str2, String str3) {
        StringBuilder l = j4c.l("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '");
        l.append(str3);
        l.append("' (track ");
        l.append(i);
        l.append(")");
        jqd.d("TrackGroup", "", new IllegalStateException(l.toString()));
    }

    public final int a(hs4 hs4Var) {
        int i = 0;
        while (true) {
            hs4[] hs4VarArr = this.d;
            if (i < hs4VarArr.length) {
                if (hs4Var == hs4VarArr[i]) {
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
        hs4[] hs4VarArr = this.d;
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(hs4VarArr.length);
        int length = hs4VarArr.length;
        int i = 0;
        while (i < length) {
            hs4 hs4Var = hs4VarArr[i];
            List list = hs4Var.w;
            Bundle bundle2 = new Bundle();
            bundle2.putString(hs4.a0, hs4Var.a);
            bundle2.putString(hs4.b0, hs4Var.b);
            String str = hs4.F0;
            yu5 yu5Var = hs4Var.c;
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(yu5Var.size());
            int size = yu5Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = yu5Var.get(i2);
                i2++;
                k56 k56Var = (k56) obj;
                k56Var.getClass();
                Bundle bundle3 = new Bundle();
                hs4[] hs4VarArr2 = hs4VarArr;
                String str2 = k56Var.a;
                int i3 = length;
                if (str2 != null) {
                    bundle3.putString(k56.c, str2);
                }
                bundle3.putString(k56.d, k56Var.b);
                arrayList2.add(bundle3);
                hs4VarArr = hs4VarArr2;
                length = i3;
            }
            hs4[] hs4VarArr3 = hs4VarArr;
            int i4 = length;
            bundle2.putParcelableArrayList(str, arrayList2);
            bundle2.putString(hs4.c0, hs4Var.d);
            bundle2.putInt(hs4.d0, hs4Var.e);
            bundle2.putInt(hs4.e0, hs4Var.f);
            bundle2.putFloat(hs4.O0, hs4Var.g);
            int i5 = hs4Var.h;
            if (i5 != hs4.Z.h) {
                bundle2.putInt(hs4.G0, i5);
            }
            bundle2.putInt(hs4.f0, hs4Var.i);
            bundle2.putInt(hs4.g0, hs4Var.j);
            bundle2.putString(hs4.h0, hs4Var.l);
            String str3 = hs4Var.n;
            if (str3 != null) {
                bundle2.putString(hs4.K0, str3);
            }
            bundle2.putString(hs4.i0, hs4Var.s);
            bundle2.putString(hs4.j0, hs4Var.t);
            bundle2.putInt(hs4.k0, hs4Var.u);
            for (int i6 = 0; i6 < list.size(); i6++) {
                bundle2.putByteArray(hs4.l0 + "_" + Integer.toString(i6, 36), (byte[]) list.get(i6));
            }
            bundle2.putParcelable(hs4.m0, hs4Var.x);
            bundle2.putLong(hs4.n0, hs4Var.y);
            bundle2.putInt(hs4.o0, hs4Var.A);
            bundle2.putInt(hs4.p0, hs4Var.B);
            bundle2.putInt(hs4.N0, hs4Var.C);
            bundle2.putInt(hs4.I0, hs4Var.D);
            bundle2.putInt(hs4.J0, hs4Var.E);
            bundle2.putFloat(hs4.q0, hs4Var.F);
            bundle2.putInt(hs4.r0, hs4Var.G);
            bundle2.putBoolean(hs4.M0, hs4Var.H);
            bundle2.putFloat(hs4.s0, hs4Var.I);
            bundle2.putByteArray(hs4.t0, hs4Var.J);
            bundle2.putInt(hs4.u0, hs4Var.K);
            no2 no2Var = hs4Var.L;
            if (no2Var != null) {
                String str4 = hs4.v0;
                Bundle bundle4 = new Bundle();
                bundle4.putInt(no2.i, no2Var.a);
                bundle4.putInt(no2.j, no2Var.b);
                bundle4.putInt(no2.k, no2Var.c);
                bundle4.putByteArray(no2.l, no2Var.d);
                bundle4.putInt(no2.m, no2Var.e);
                bundle4.putInt(no2.n, no2Var.f);
                bundle2.putBundle(str4, bundle4);
            }
            bundle2.putInt(hs4.H0, hs4Var.M);
            bundle2.putInt(hs4.w0, hs4Var.N);
            bundle2.putInt(hs4.L0, hs4Var.O);
            bundle2.putInt(hs4.x0, hs4Var.P);
            bundle2.putInt(hs4.y0, hs4Var.Q);
            bundle2.putInt(hs4.z0, hs4Var.R);
            bundle2.putInt(hs4.A0, hs4Var.S);
            bundle2.putInt(hs4.B0, hs4Var.T);
            bundle2.putInt(hs4.D0, hs4Var.V);
            bundle2.putInt(hs4.E0, hs4Var.W);
            bundle2.putInt(hs4.C0, hs4Var.X);
            arrayList.add(bundle2);
            i++;
            hs4VarArr = hs4VarArr3;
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
        if (obj != null && zbc.class == obj.getClass()) {
            zbc zbcVar = (zbc) obj;
            if (this.b.equals(zbcVar.b) && Arrays.equals(this.d, zbcVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.e;
        if (i == 0) {
            int hashCode = Arrays.hashCode(this.d) + zu2.h(527, 31, this.b);
            this.e = hashCode;
            return hashCode;
        }
        return i;
    }

    public final String toString() {
        return this.b + ": " + Arrays.toString(this.d);
    }
}
