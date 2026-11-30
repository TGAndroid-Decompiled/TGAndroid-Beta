package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class x7d extends c4 {
    public static final Parcelable.Creator<x7d> CREATOR = new qy6((byte) 25);
    public final String a;

    public x7d(String str) {
        str.getClass();
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 1, this.a);
        a1f.s(parcel, r);
    }
}
