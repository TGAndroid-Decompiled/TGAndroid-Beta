package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ydd extends c4 {
    public static final Parcelable.Creator<ydd> CREATOR = new s27((byte) 25);
    public final String a;

    public ydd(String str) {
        str.getClass();
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = i7f.r(parcel, 20293);
        i7f.l(parcel, 1, this.a);
        i7f.s(parcel, r);
    }
}
