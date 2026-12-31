package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class y60 extends a70 {
    public static final Parcelable.Creator<y60> CREATOR = new avh((byte) 18);
    public final znh a;
    public final znh b;
    public final znh c;
    public final String[] d;

    public y60(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        z6i.h(bArr);
        znh o = znh.o(bArr.length, bArr);
        z6i.h(bArr2);
        znh o2 = znh.o(bArr2.length, bArr2);
        z6i.h(bArr3);
        znh o3 = znh.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        z6i.h(strArr);
        this.d = strArr;
    }

    public final org.json.JSONObject b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y60.b():org.json.JSONObject");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof y60) {
            y60 y60Var = (y60) obj;
            if (t5i.a(this.a, y60Var.a) && t5i.a(this.b, y60Var.b) && t5i.a(this.c, y60Var.c)) {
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
        qqf qqfVar = new qqf(getClass().getSimpleName(), (byte) 12);
        fkh fkhVar = wkh.d;
        byte[] p = this.a.p();
        qqfVar.f(fkhVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        qqfVar.f(fkhVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        qqfVar.f(fkhVar.c(p3.length, p3), "attestationObject");
        qqfVar.f(Arrays.toString(this.d), "transports");
        return qqfVar.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.c(parcel, 2, this.a.p());
        o8i.c(parcel, 3, this.b.p());
        o8i.c(parcel, 4, this.c.p());
        o8i.m(parcel, 5, this.d);
        o8i.s(parcel, r);
    }
}
