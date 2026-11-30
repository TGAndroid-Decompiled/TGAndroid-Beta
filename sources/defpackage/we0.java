package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class we0 extends c4 {
    public static final Parcelable.Creator<we0> CREATOR = new xqe((byte) 15);
    public String a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 2, this.a);
        u2f.l(parcel, 3, this.b);
        u2f.s(parcel, r);
    }
}
