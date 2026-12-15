package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class zfd extends c4 {
    public static final Parcelable.Creator<zfd> CREATOR = new q37((byte) 25);
    public final String a;

    public zfd(String str) {
        str.getClass();
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = m9f.r(parcel, 20293);
        m9f.l(parcel, 1, this.a);
        m9f.s(parcel, r);
    }
}
