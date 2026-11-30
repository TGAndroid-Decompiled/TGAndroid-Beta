package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class zgf extends c4 {
    public static final Parcelable.Creator<zgf> CREATOR = new q7f((byte) 19);
    public final long a;
    public final die b;
    public final die c;
    public final die d;

    public zgf(long j, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        vye.h(bArr);
        die o = die.o(bArr.length, bArr);
        vye.h(bArr2);
        die o2 = die.o(bArr2.length, bArr2);
        vye.h(bArr3);
        die o3 = die.o(bArr3.length, bArr3);
        this.a = j;
        this.b = o;
        this.c = o2;
        this.d = o3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zgf) {
            zgf zgfVar = (zgf) obj;
            if (this.a == zgfVar.a && txe.a(this.b, zgfVar.b) && txe.a(this.c, zgfVar.c) && txe.a(this.d, zgfVar.d)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), this.b, this.c, this.d});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        a1f.c(parcel, 2, this.b.p());
        a1f.c(parcel, 3, this.c.p());
        a1f.c(parcel, 4, this.d.p());
        a1f.s(parcel, r);
    }
}
