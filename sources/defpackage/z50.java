package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class z50 extends b60 {
    public static final Parcelable.Creator<z50> CREATOR = new yse((byte) 18);
    public final xle a;
    public final xle b;
    public final xle c;
    public final String[] d;

    public z50(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        u2f.h(bArr);
        xle o = xle.o(bArr.length, bArr);
        u2f.h(bArr2);
        xle o2 = xle.o(bArr2.length, bArr2);
        u2f.h(bArr3);
        xle o3 = xle.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        u2f.h(strArr);
        this.d = strArr;
    }

    public final org.json.JSONObject b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z50.b():org.json.JSONObject");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof z50) {
            z50 z50Var = (z50) obj;
            if (p1f.a(this.a, z50Var.a) && p1f.a(this.b, z50Var.b) && p1f.a(this.c, z50Var.c)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c}))});
    }

    public final String toString() {
        ys9 ys9Var = new ys9(getClass().getSimpleName(), (byte) 26);
        cie cieVar = tie.d;
        byte[] p = this.a.p();
        ys9Var.B(cieVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        ys9Var.B(cieVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        ys9Var.B(cieVar.c(p3.length, p3), "attestationObject");
        ys9Var.B(Arrays.toString(this.d), "transports");
        return ys9Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.c(parcel, 2, this.a.p());
        v4f.c(parcel, 3, this.b.p());
        v4f.c(parcel, 4, this.c.p());
        v4f.m(parcel, 5, this.d);
        v4f.s(parcel, r);
    }
}
