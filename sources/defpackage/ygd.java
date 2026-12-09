package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ygd extends c4 {
    public static final Parcelable.Creator<ygd> CREATOR = new xed((byte) 12);
    public final int a;
    public final bv2 b;
    public final ihd c;

    public ygd(int i, bv2 bv2Var, ihd ihdVar) {
        this.a = i;
        this.b = bv2Var;
        this.c = ihdVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        r7f.k(parcel, 2, this.b, i);
        r7f.k(parcel, 3, this.c, i);
        r7f.s(parcel, r);
    }
}
