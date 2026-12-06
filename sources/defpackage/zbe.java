package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class zbe extends c4 {
    public static final Parcelable.Creator<zbe> CREATOR = new tbe((byte) 12);
    public final sne a;
    public final sne b;

    public zbe(sne sneVar, sne sneVar2) {
        this.a = sneVar;
        this.b = sneVar2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zbe) {
            zbe zbeVar = (zbe) obj;
            if (o3f.a(this.a, zbeVar.a) && o3f.a(this.b, zbeVar.b)) {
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
        int r = u6f.r(parcel, 20293);
        byte[] bArr = null;
        sne sneVar = this.a;
        if (sneVar == null) {
            p = null;
        } else {
            p = sneVar.p();
        }
        u6f.c(parcel, 1, p);
        sne sneVar2 = this.b;
        if (sneVar2 != null) {
            bArr = sneVar2.p();
        }
        u6f.c(parcel, 2, bArr);
        u6f.s(parcel, r);
    }
}
