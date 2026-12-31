package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.google.android.gms.cast.MediaInfo;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class y37 extends e4 {
    public static final Parcelable.Creator<y37> CREATOR;
    public String H;
    public JSONObject I;
    public int J;
    public boolean L;
    public ea M;
    public enf N;
    public zw6 O;
    public ux6 P;
    public boolean Q;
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
    public final ArrayList K = new ArrayList();
    public final SparseArray R = new SparseArray();

    static {
        z6i.g("MediaStatus", "The log tag cannot be null or empty.");
        CREATOR = new xtg((byte) 16);
    }

    public y37(MediaInfo mediaInfo, long j, int i, double d, int i2, int i3, long j2, long j3, double d2, boolean z, long[] jArr, int i4, int i5, String str, int i6, ArrayList arrayList, boolean z2, ea eaVar, enf enfVar, zw6 zw6Var, ux6 ux6Var) {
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
        this.H = str;
        if (str != null) {
            try {
                this.I = new JSONObject(this.H);
            } catch (JSONException unused) {
                this.I = null;
                this.H = null;
            }
        } else {
            this.I = null;
        }
        this.J = i6;
        if (arrayList != null && !arrayList.isEmpty()) {
            d(arrayList);
        }
        this.L = z2;
        this.M = eaVar;
        this.N = enfVar;
        this.O = zw6Var;
        this.P = ux6Var;
        boolean z3 = false;
        if (ux6Var != null && ux6Var.s) {
            z3 = true;
        }
        this.Q = z3;
    }

    public final int b(org.json.JSONObject r34, int r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y37.b(org.json.JSONObject, int):int");
    }

    public final void d(ArrayList arrayList) {
        ArrayList arrayList2 = this.K;
        arrayList2.clear();
        SparseArray sparseArray = this.R;
        sparseArray.clear();
        for (int i = 0; i < arrayList.size(); i++) {
            vx6 vx6Var = (vx6) arrayList.get(i);
            arrayList2.add(vx6Var);
            sparseArray.put(vx6Var.b, Integer.valueOf(i));
        }
    }

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if (this != obj) {
            if (obj instanceof y37) {
                y37 y37Var = (y37) obj;
                if (this.I != null) {
                    z = false;
                } else {
                    z = true;
                }
                if (y37Var.I != null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z != z2 || this.b != y37Var.b || this.c != y37Var.c || this.d != y37Var.d || this.e != y37Var.e || this.f != y37Var.f || this.h != y37Var.h || this.r != y37Var.r || this.s != y37Var.s || this.x != y37Var.x || this.y != y37Var.y || this.J != y37Var.J || !Arrays.equals(this.w, y37Var.w) || !se1.d(Long.valueOf(this.n), Long.valueOf(y37Var.n)) || !se1.d(this.K, y37Var.K) || !se1.d(this.a, y37Var.a) || (((jSONObject = this.I) != null && (jSONObject2 = y37Var.I) != null && !m06.a(jSONObject, jSONObject2)) || this.L != y37Var.L || !se1.d(this.M, y37Var.M) || !se1.d(this.N, y37Var.N) || !se1.d(this.O, y37Var.O) || !t5i.a(this.P, y37Var.P) || this.Q != y37Var.Q)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Long.valueOf(this.b), Integer.valueOf(this.c), Double.valueOf(this.d), Integer.valueOf(this.e), Integer.valueOf(this.f), Long.valueOf(this.h), Long.valueOf(this.n), Double.valueOf(this.r), Boolean.valueOf(this.s), Integer.valueOf(Arrays.hashCode(this.w)), Integer.valueOf(this.x), Integer.valueOf(this.y), String.valueOf(this.I), Integer.valueOf(this.J), this.K, Boolean.valueOf(this.L), this.M, this.N, this.O, this.P});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        String jSONObject;
        JSONObject jSONObject2 = this.I;
        if (jSONObject2 == null) {
            jSONObject = null;
        } else {
            jSONObject = jSONObject2.toString();
        }
        this.H = jSONObject;
        int r = o8i.r(parcel, 20293);
        o8i.k(parcel, 2, this.a, i);
        long j = this.b;
        o8i.q(parcel, 3, 8);
        parcel.writeLong(j);
        int i2 = this.c;
        o8i.q(parcel, 4, 4);
        parcel.writeInt(i2);
        double d = this.d;
        o8i.q(parcel, 5, 8);
        parcel.writeDouble(d);
        int i3 = this.e;
        o8i.q(parcel, 6, 4);
        parcel.writeInt(i3);
        int i4 = this.f;
        o8i.q(parcel, 7, 4);
        parcel.writeInt(i4);
        long j2 = this.h;
        o8i.q(parcel, 8, 8);
        parcel.writeLong(j2);
        long j3 = this.n;
        o8i.q(parcel, 9, 8);
        parcel.writeLong(j3);
        double d2 = this.r;
        o8i.q(parcel, 10, 8);
        parcel.writeDouble(d2);
        boolean z = this.s;
        o8i.q(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        o8i.j(parcel, 12, this.w);
        int i5 = this.x;
        o8i.q(parcel, 13, 4);
        parcel.writeInt(i5);
        int i6 = this.y;
        o8i.q(parcel, 14, 4);
        parcel.writeInt(i6);
        o8i.l(parcel, 15, this.H);
        int i7 = this.J;
        o8i.q(parcel, 16, 4);
        parcel.writeInt(i7);
        o8i.p(parcel, 17, this.K);
        boolean z2 = this.L;
        o8i.q(parcel, 18, 4);
        parcel.writeInt(z2 ? 1 : 0);
        o8i.k(parcel, 19, this.M, i);
        o8i.k(parcel, 20, this.N, i);
        o8i.k(parcel, 21, this.O, i);
        o8i.k(parcel, 22, this.P, i);
        o8i.s(parcel, r);
    }
}
