package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class x7e extends c4 {
    public static final Parcelable.Creator<x7e> CREATOR = new w7e((byte) 8);
    public final String a;

    public x7e(String str) {
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 2, this.a);
        u2f.s(parcel, r);
    }
}
