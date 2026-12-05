package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class z50 extends b60 {
    public static final Parcelable.Creator<z50> CREATOR = new oue((byte) 18);
    public final mne a;
    public final mne b;
    public final mne c;
    public final String[] d;

    public z50(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        n4f.h(bArr);
        mne o = mne.o(bArr.length, bArr);
        n4f.h(bArr2);
        mne o2 = mne.o(bArr2.length, bArr2);
        n4f.h(bArr3);
        mne o3 = mne.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        n4f.h(strArr);
        this.d = strArr;
    }

    public final org.json.JSONObject b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z50.b():org.json.JSONObject");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof z50) {
            z50 z50Var = (z50) obj;
            if (k3f.a(this.a, z50Var.a) && k3f.a(this.b, z50Var.b) && k3f.a(this.c, z50Var.c)) {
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
        du9 du9Var = new du9(getClass().getSimpleName(), (byte) 26);
        rje rjeVar = ike.d;
        byte[] p = this.a.p();
        du9Var.B(rjeVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        du9Var.B(rjeVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        du9Var.B(rjeVar.c(p3.length, p3), "attestationObject");
        du9Var.B(Arrays.toString(this.d), "transports");
        return du9Var.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.c(parcel, 2, this.a.p());
        q6f.c(parcel, 3, this.b.p());
        q6f.c(parcel, 4, this.c.p());
        q6f.m(parcel, 5, this.d);
        q6f.s(parcel, r);
    }
}
