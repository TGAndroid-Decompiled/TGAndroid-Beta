package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class xx2 extends c4 {
    public static final Parcelable.Creator<xx2> CREATOR = new faf((byte) 24);
    public final o4a a;
    public final boolean b;
    public final boolean c;
    public final int[] d;
    public final int e;
    public final int[] f;

    public xx2(o4a o4aVar, boolean z, boolean z2, int[] iArr, int i, int[] iArr2) {
        this.a = o4aVar;
        this.b = z;
        this.c = z2;
        this.d = iArr;
        this.e = i;
        this.f = iArr2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.k(parcel, 1, this.a, i);
        umf.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        umf.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        umf.g(parcel, 4, this.d);
        umf.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        umf.g(parcel, 6, this.f);
        umf.s(parcel, r);
    }
}
