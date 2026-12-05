package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class x3e extends c4 {
    public static final Parcelable.Creator<x3e> CREATOR = new p2e((byte) 3);
    public final int a;
    public final pld b;

    public x3e(int i, pld pldVar) {
        this.a = i;
        this.b = pldVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        q6f.k(parcel, 3, this.b, i);
        q6f.s(parcel, r);
    }
}
