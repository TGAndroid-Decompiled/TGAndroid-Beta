package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class xoe extends c4 {
    public static final Parcelable.Creator<xoe> CREATOR = new roe((byte) 12);
    public final q0f a;
    public final q0f b;

    public xoe(q0f q0fVar, q0f q0fVar2) {
        this.a = q0fVar;
        this.b = q0fVar2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xoe) {
            xoe xoeVar = (xoe) obj;
            if (ghf.a(this.a, xoeVar.a) && ghf.a(this.b, xoeVar.b)) {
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
        int r = hkf.r(parcel, 20293);
        byte[] bArr = null;
        q0f q0fVar = this.a;
        if (q0fVar == null) {
            p = null;
        } else {
            p = q0fVar.p();
        }
        hkf.c(parcel, 1, p);
        q0f q0fVar2 = this.b;
        if (q0fVar2 != null) {
            bArr = q0fVar2.p();
        }
        hkf.c(parcel, 2, bArr);
        hkf.s(parcel, r);
    }
}
