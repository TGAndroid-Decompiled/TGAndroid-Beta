package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public final class z9c {
    public static final String f;
    public static final String g;
    public final int a;
    public final String b;
    public final int c;
    public final sr4[] d;
    public int e;

    static {
        String str = nkc.a;
        f = "0";
        g = "1";
    }

    public z9c(String str, sr4... sr4VarArr) {
        boolean z;
        int h;
        if (sr4VarArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        g5f.f(z);
        this.b = str;
        this.d = sr4VarArr;
        this.a = sr4VarArr.length;
        String str2 = sr4VarArr[0].t;
        if (TextUtils.isEmpty(str2)) {
            h = tl7.h(sr4VarArr[0].s);
        } else {
            h = tl7.h(str2);
        }
        this.c = h;
        String str3 = sr4VarArr[0].d;
        str3 = (str3 == null || str3.equals("und")) ? "" : "";
        int i = sr4VarArr[0].f | 16384;
        for (int i2 = 1; i2 < sr4VarArr.length; i2++) {
            String str4 = sr4VarArr[i2].d;
            if (!str3.equals((str4 == null || str4.equals("und")) ? "" : "")) {
                b("languages", i2, sr4VarArr[0].d, sr4VarArr[i2].d);
                return;
            } else if (i != (sr4VarArr[i2].f | 16384)) {
                b("role flags", i2, Integer.toBinaryString(sr4VarArr[0].f), Integer.toBinaryString(sr4VarArr[i2].f));
                return;
            }
        }
    }

    public static void b(String str, int i, String str2, String str3) {
        StringBuilder l = gwb.l("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '");
        l.append(str3);
        l.append("' (track ");
        l.append(i);
        l.append(")");
        hod.d("TrackGroup", "", new IllegalStateException(l.toString()));
    }

    public final int a(sr4 sr4Var) {
        int i = 0;
        while (true) {
            sr4[] sr4VarArr = this.d;
            if (i < sr4VarArr.length) {
                if (sr4Var == sr4VarArr[i]) {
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
        sr4[] sr4VarArr = this.d;
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(sr4VarArr.length);
        int length = sr4VarArr.length;
        int i = 0;
        while (i < length) {
            sr4 sr4Var = sr4VarArr[i];
            List list = sr4Var.w;
            Bundle bundle2 = new Bundle();
            bundle2.putString(sr4.a0, sr4Var.a);
            bundle2.putString(sr4.b0, sr4Var.b);
            String str = sr4.F0;
            bu5 bu5Var = sr4Var.c;
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(bu5Var.size());
            int size = bu5Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = bu5Var.get(i2);
                i2++;
                m46 m46Var = (m46) obj;
                m46Var.getClass();
                Bundle bundle3 = new Bundle();
                sr4[] sr4VarArr2 = sr4VarArr;
                String str2 = m46Var.a;
                int i3 = length;
                if (str2 != null) {
                    bundle3.putString(m46.c, str2);
                }
                bundle3.putString(m46.d, m46Var.b);
                arrayList2.add(bundle3);
                sr4VarArr = sr4VarArr2;
                length = i3;
            }
            sr4[] sr4VarArr3 = sr4VarArr;
            int i4 = length;
            bundle2.putParcelableArrayList(str, arrayList2);
            bundle2.putString(sr4.c0, sr4Var.d);
            bundle2.putInt(sr4.d0, sr4Var.e);
            bundle2.putInt(sr4.e0, sr4Var.f);
            bundle2.putFloat(sr4.O0, sr4Var.g);
            int i5 = sr4Var.h;
            if (i5 != sr4.Z.h) {
                bundle2.putInt(sr4.G0, i5);
            }
            bundle2.putInt(sr4.f0, sr4Var.i);
            bundle2.putInt(sr4.g0, sr4Var.j);
            bundle2.putString(sr4.h0, sr4Var.l);
            String str3 = sr4Var.n;
            if (str3 != null) {
                bundle2.putString(sr4.K0, str3);
            }
            bundle2.putString(sr4.i0, sr4Var.s);
            bundle2.putString(sr4.j0, sr4Var.t);
            bundle2.putInt(sr4.k0, sr4Var.u);
            for (int i6 = 0; i6 < list.size(); i6++) {
                bundle2.putByteArray(sr4.l0 + "_" + Integer.toString(i6, 36), (byte[]) list.get(i6));
            }
            bundle2.putParcelable(sr4.m0, sr4Var.x);
            bundle2.putLong(sr4.n0, sr4Var.y);
            bundle2.putInt(sr4.o0, sr4Var.A);
            bundle2.putInt(sr4.p0, sr4Var.B);
            bundle2.putInt(sr4.N0, sr4Var.C);
            bundle2.putInt(sr4.I0, sr4Var.D);
            bundle2.putInt(sr4.J0, sr4Var.E);
            bundle2.putFloat(sr4.q0, sr4Var.F);
            bundle2.putInt(sr4.r0, sr4Var.G);
            bundle2.putBoolean(sr4.M0, sr4Var.H);
            bundle2.putFloat(sr4.s0, sr4Var.I);
            bundle2.putByteArray(sr4.t0, sr4Var.J);
            bundle2.putInt(sr4.u0, sr4Var.K);
            bo2 bo2Var = sr4Var.L;
            if (bo2Var != null) {
                String str4 = sr4.v0;
                Bundle bundle4 = new Bundle();
                bundle4.putInt(bo2.i, bo2Var.a);
                bundle4.putInt(bo2.j, bo2Var.b);
                bundle4.putInt(bo2.k, bo2Var.c);
                bundle4.putByteArray(bo2.l, bo2Var.d);
                bundle4.putInt(bo2.m, bo2Var.e);
                bundle4.putInt(bo2.n, bo2Var.f);
                bundle2.putBundle(str4, bundle4);
            }
            bundle2.putInt(sr4.H0, sr4Var.M);
            bundle2.putInt(sr4.w0, sr4Var.N);
            bundle2.putInt(sr4.L0, sr4Var.O);
            bundle2.putInt(sr4.x0, sr4Var.P);
            bundle2.putInt(sr4.y0, sr4Var.Q);
            bundle2.putInt(sr4.z0, sr4Var.R);
            bundle2.putInt(sr4.A0, sr4Var.S);
            bundle2.putInt(sr4.B0, sr4Var.T);
            bundle2.putInt(sr4.D0, sr4Var.V);
            bundle2.putInt(sr4.E0, sr4Var.W);
            bundle2.putInt(sr4.C0, sr4Var.X);
            arrayList.add(bundle2);
            i++;
            sr4VarArr = sr4VarArr3;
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
        if (obj != null && z9c.class == obj.getClass()) {
            z9c z9cVar = (z9c) obj;
            if (this.b.equals(z9cVar.b) && Arrays.equals(this.d, z9cVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.e;
        if (i == 0) {
            int hashCode = Arrays.hashCode(this.d) + ku2.i(527, 31, this.b);
            this.e = hashCode;
            return hashCode;
        }
        return i;
    }

    public final String toString() {
        return this.b + ": " + Arrays.toString(this.d);
    }
}
