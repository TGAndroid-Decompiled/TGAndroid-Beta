package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ygf extends c4 {
    public static final Parcelable.Creator<ygf> CREATOR = new klf((byte) 13);
    public final String a;

    public ygf(String str) {
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 2, this.a);
        g6h.s(parcel, r);
    }
}
