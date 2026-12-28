package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class x0h extends c4 {
    public static final Parcelable.Creator<x0h> CREATOR = new u0h((byte) 11);
    public final int a;

    public x0h(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        wwh.s(parcel, r);
    }
}
