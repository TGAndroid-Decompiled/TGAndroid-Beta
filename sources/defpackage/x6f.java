package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class x6f extends c4 {
    public static final Parcelable.Creator<x6f> CREATOR = new laf((byte) 3);
    public final int a;

    public x6f(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        y3f.s(parcel, r);
    }
}
