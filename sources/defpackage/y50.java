package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class y50 extends a60 {
    public static final Parcelable.Creator<y50> CREATOR = new yse((byte) 18);
    public final xle a;
    public final xle b;
    public final xle c;
    public final String[] d;

    public y50(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y50.b():org.json.JSONObject");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof y50) {
            y50 y50Var = (y50) obj;
            if (p1f.a(this.a, y50Var.a) && p1f.a(this.b, y50Var.b) && p1f.a(this.c, y50Var.c)) {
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
        xs9 xs9Var = new xs9(getClass().getSimpleName(), (byte) 26);
        cie cieVar = tie.d;
        byte[] p = this.a.p();
        xs9Var.B(cieVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        xs9Var.B(cieVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        xs9Var.B(cieVar.c(p3.length, p3), "attestationObject");
        xs9Var.B(Arrays.toString(this.d), "transports");
        return xs9Var.toString();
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
