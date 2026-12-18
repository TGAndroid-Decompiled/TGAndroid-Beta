package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class zje extends c4 {
    public static final Parcelable.Creator<zje> CREATOR = new rfe((byte) 20);
    public final int a;
    public final String b;

    public zje(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        hkf.l(parcel, 3, this.b);
        hkf.s(parcel, r);
    }
}
