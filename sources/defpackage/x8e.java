package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class x8e extends c4 {
    public static final Parcelable.Creator<x8e> CREATOR = new w8e((byte) 8);
    public final String a;

    public x8e(String str) {
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.l(parcel, 2, this.a);
        u3f.s(parcel, r);
    }
}
