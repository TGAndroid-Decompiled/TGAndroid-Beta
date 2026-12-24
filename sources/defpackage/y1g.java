package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class y1g extends c4 {
    public static final Parcelable.Creator<y1g> CREATOR = new psf((byte) 19);
    public final long a;
    public final e3f b;
    public final e3f c;
    public final e3f d;

    public y1g(long j, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        zkf.h(bArr);
        e3f o = e3f.o(bArr.length, bArr);
        zkf.h(bArr2);
        e3f o2 = e3f.o(bArr2.length, bArr2);
        zkf.h(bArr3);
        e3f o3 = e3f.o(bArr3.length, bArr3);
        this.a = j;
        this.b = o;
        this.c = o2;
        this.d = o3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof y1g) {
            y1g y1gVar = (y1g) obj;
            if (this.a == y1gVar.a && tjf.a(this.b, y1gVar.b) && tjf.a(this.c, y1gVar.c) && tjf.a(this.d, y1gVar.d)) {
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
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        umf.c(parcel, 2, this.b.p());
        umf.c(parcel, 3, this.c.p());
        umf.c(parcel, 4, this.d.p());
        umf.s(parcel, r);
    }
}
