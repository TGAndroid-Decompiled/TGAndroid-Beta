package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class x6e extends c4 {
    public static final Parcelable.Creator<x6e> CREATOR = new q6e((byte) 12);
    public final qie a;
    public final qie b;

    public x6e(qie qieVar, qie qieVar2) {
        this.a = qieVar;
        this.b = qieVar2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof x6e) {
            x6e x6eVar = (x6e) obj;
            if (fye.a(this.a, x6eVar.a) && fye.a(this.b, x6eVar.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        byte[] p;
        int r = m1f.r(parcel, 20293);
        byte[] bArr = null;
        qie qieVar = this.a;
        if (qieVar == null) {
            p = null;
        } else {
            p = qieVar.p();
        }
        m1f.c(parcel, 1, p);
        qie qieVar2 = this.b;
        if (qieVar2 != null) {
            bArr = qieVar2.p();
        }
        m1f.c(parcel, 2, bArr);
        m1f.s(parcel, r);
    }
}
