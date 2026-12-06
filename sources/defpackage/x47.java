package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.google.android.gms.cast.MediaInfo;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class x47 extends c4 {
    public static final Parcelable.Creator<x47> CREATOR;
    public String E;
    public JSONObject F;
    public int G;
    public boolean I;
    public da J;
    public ymc K;
    public wx6 L;
    public ry6 M;
    public boolean N;
    public MediaInfo a;
    public long b;
    public int c;
    public double d;
    public int e;
    public int f;
    public long h;
    public long n;
    public double r;
    public boolean s;
    public long[] w;
    public int x;
    public int y;
    public final ArrayList H = new ArrayList();
    public final SparseArray O = new SparseArray();

    static {
        r4f.g("MediaStatus", "The log tag cannot be null or empty.");
        CREATOR = new mtd((byte) 16);
    }

    public x47(MediaInfo mediaInfo, long j, int i, double d, int i2, int i3, long j2, long j3, double d2, boolean z, long[] jArr, int i4, int i5, String str, int i6, ArrayList arrayList, boolean z2, da daVar, ymc ymcVar, wx6 wx6Var, ry6 ry6Var) {
        this.a = mediaInfo;
        this.b = j;
        this.c = i;
        this.d = d;
        this.e = i2;
        this.f = i3;
        this.h = j2;
        this.n = j3;
        this.r = d2;
        this.s = z;
        this.w = jArr;
        this.x = i4;
        this.y = i5;
        this.E = str;
        if (str != null) {
            try {
                this.F = new JSONObject(this.E);
            } catch (JSONException unused) {
                this.F = null;
                this.E = null;
            }
        } else {
            this.F = null;
        }
        this.G = i6;
        if (arrayList != null && !arrayList.isEmpty()) {
            c(arrayList);
        }
        this.I = z2;
        this.J = daVar;
        this.K = ymcVar;
        this.L = wx6Var;
        this.M = ry6Var;
        boolean z3 = false;
        if (ry6Var != null && ry6Var.s) {
            z3 = true;
        }
        this.N = z3;
    }

    public final int b(org.json.JSONObject r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x47.b(org.json.JSONObject, int):int");
    }

    public final void c(ArrayList arrayList) {
        ArrayList arrayList2 = this.H;
        arrayList2.clear();
        SparseArray sparseArray = this.O;
        sparseArray.clear();
        for (int i = 0; i < arrayList.size(); i++) {
            sy6 sy6Var = (sy6) arrayList.get(i);
            arrayList2.add(sy6Var);
            sparseArray.put(sy6Var.b, Integer.valueOf(i));
        }
    }

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if (this != obj) {
            if (obj instanceof x47) {
                x47 x47Var = (x47) obj;
                if (this.F != null) {
                    z = false;
                } else {
                    z = true;
                }
                if (x47Var.F != null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z != z2 || this.b != x47Var.b || this.c != x47Var.c || this.d != x47Var.d || this.e != x47Var.e || this.f != x47Var.f || this.h != x47Var.h || this.r != x47Var.r || this.s != x47Var.s || this.x != x47Var.x || this.y != x47Var.y || this.G != x47Var.G || !Arrays.equals(this.w, x47Var.w) || !we1.d(Long.valueOf(this.n), Long.valueOf(x47Var.n)) || !we1.d(this.H, x47Var.H) || !we1.d(this.a, x47Var.a) || (((jSONObject = this.F) != null && (jSONObject2 = x47Var.F) != null && !l16.a(jSONObject, jSONObject2)) || this.I != x47Var.I || !we1.d(this.J, x47Var.J) || !we1.d(this.K, x47Var.K) || !we1.d(this.L, x47Var.L) || !o3f.a(this.M, x47Var.M) || this.N != x47Var.N)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Long.valueOf(this.b), Integer.valueOf(this.c), Double.valueOf(this.d), Integer.valueOf(this.e), Integer.valueOf(this.f), Long.valueOf(this.h), Long.valueOf(this.n), Double.valueOf(this.r), Boolean.valueOf(this.s), Integer.valueOf(Arrays.hashCode(this.w)), Integer.valueOf(this.x), Integer.valueOf(this.y), String.valueOf(this.F), Integer.valueOf(this.G), this.H, Boolean.valueOf(this.I), this.J, this.K, this.L, this.M});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        String jSONObject;
        JSONObject jSONObject2 = this.F;
        if (jSONObject2 == null) {
            jSONObject = null;
        } else {
            jSONObject = jSONObject2.toString();
        }
        this.E = jSONObject;
        int r = u6f.r(parcel, 20293);
        u6f.k(parcel, 2, this.a, i);
        long j = this.b;
        u6f.q(parcel, 3, 8);
        parcel.writeLong(j);
        int i2 = this.c;
        u6f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        double d = this.d;
        u6f.q(parcel, 5, 8);
        parcel.writeDouble(d);
        int i3 = this.e;
        u6f.q(parcel, 6, 4);
        parcel.writeInt(i3);
        int i4 = this.f;
        u6f.q(parcel, 7, 4);
        parcel.writeInt(i4);
        long j2 = this.h;
        u6f.q(parcel, 8, 8);
        parcel.writeLong(j2);
        long j3 = this.n;
        u6f.q(parcel, 9, 8);
        parcel.writeLong(j3);
        double d2 = this.r;
        u6f.q(parcel, 10, 8);
        parcel.writeDouble(d2);
        boolean z = this.s;
        u6f.q(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        u6f.j(parcel, 12, this.w);
        int i5 = this.x;
        u6f.q(parcel, 13, 4);
        parcel.writeInt(i5);
        int i6 = this.y;
        u6f.q(parcel, 14, 4);
        parcel.writeInt(i6);
        u6f.l(parcel, 15, this.E);
        int i7 = this.G;
        u6f.q(parcel, 16, 4);
        parcel.writeInt(i7);
        u6f.p(parcel, 17, this.H);
        boolean z2 = this.I;
        u6f.q(parcel, 18, 4);
        parcel.writeInt(z2 ? 1 : 0);
        u6f.k(parcel, 19, this.J, i);
        u6f.k(parcel, 20, this.K, i);
        u6f.k(parcel, 21, this.L, i);
        u6f.k(parcel, 22, this.M, i);
        u6f.s(parcel, r);
    }
}
