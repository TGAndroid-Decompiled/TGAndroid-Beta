package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class y50 extends a60 {
    public static final Parcelable.Creator<y50> CREATOR = new zse((byte) 18);
    public final yle a;
    public final yle b;
    public final yle c;
    public final String[] d;

    public y50(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        v2f.h(bArr);
        yle o = yle.o(bArr.length, bArr);
        v2f.h(bArr2);
        yle o2 = yle.o(bArr2.length, bArr2);
        v2f.h(bArr3);
        yle o3 = yle.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        v2f.h(strArr);
        this.d = strArr;
    }

    public final org.json.JSONObject b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y50.b():org.json.JSONObject");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof y50) {
            y50 y50Var = (y50) obj;
            if (q1f.a(this.a, y50Var.a) && q1f.a(this.b, y50Var.b) && q1f.a(this.c, y50Var.c)) {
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
        die dieVar = uie.d;
        byte[] p = this.a.p();
        ys9Var.B(dieVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        ys9Var.B(dieVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        ys9Var.B(dieVar.c(p3.length, p3), "attestationObject");
        ys9Var.B(Arrays.toString(this.d), "transports");
        return ys9Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.c(parcel, 2, this.a.p());
        w4f.c(parcel, 3, this.b.p());
        w4f.c(parcel, 4, this.c.p());
        w4f.m(parcel, 5, this.d);
        w4f.s(parcel, r);
    }
}
