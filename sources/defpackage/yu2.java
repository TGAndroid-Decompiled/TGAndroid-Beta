package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class yu2 extends c4 {
    public static final Parcelable.Creator<yu2> CREATOR = new mnh((byte) 24);
    public final tw9 a;
    public final boolean b;
    public final boolean c;
    public final int[] d;
    public final int e;
    public final int[] f;

    public yu2(tw9 tw9Var, boolean z, boolean z2, int[] iArr, int i, int[] iArr2) {
        this.a = tw9Var;
        this.b = z;
        this.c = z2;
        this.d = iArr;
        this.e = i;
        this.f = iArr2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.k(parcel, 1, this.a, i);
        n0i.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        n0i.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        n0i.g(parcel, 4, this.d);
        n0i.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        n0i.g(parcel, 6, this.f);
        n0i.s(parcel, r);
    }
}
