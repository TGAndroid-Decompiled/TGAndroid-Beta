package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class yde extends c4 {
    public static final Parcelable.Creator<yde> CREATOR = new xde((byte) 8);
    public final String a;

    public yde(String str) {
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.l(parcel, 2, this.a);
        c9f.s(parcel, r);
    }
}
