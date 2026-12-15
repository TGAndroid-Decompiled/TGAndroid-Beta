package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class x65 extends c4 {
    public static final Parcelable.Creator<x65> CREATOR = new n37((byte) 27);
    public final int a;
    public final int b;
    public final Bundle c;

    public x65(int i, int i2, Bundle bundle) {
        this.a = i;
        this.b = i2;
        this.c = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        c9f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        c9f.b(parcel, 3, this.c);
        c9f.s(parcel, r);
    }
}
