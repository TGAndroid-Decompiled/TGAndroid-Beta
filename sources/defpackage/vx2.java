package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class vx2 extends c4 {
    public static final Parcelable.Creator<vx2> CREATOR = new w8f((byte) 24);
    public final n3a a;
    public final boolean b;
    public final boolean c;
    public final int[] d;
    public final int e;
    public final int[] f;

    public vx2(n3a n3aVar, boolean z, boolean z2, int[] iArr, int i, int[] iArr2) {
        this.a = n3aVar;
        this.b = z;
        this.c = z2;
        this.d = iArr;
        this.e = i;
        this.f = iArr2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.k(parcel, 1, this.a, i);
        nlf.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        nlf.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        nlf.g(parcel, 4, this.d);
        nlf.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        nlf.g(parcel, 6, this.f);
        nlf.s(parcel, r);
    }
}
