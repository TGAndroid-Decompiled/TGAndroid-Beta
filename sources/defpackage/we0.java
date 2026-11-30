package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class we0 extends c4 {
    public static final Parcelable.Creator<we0> CREATOR = new fpe((byte) 15);
    public String a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 2, this.a);
        a1f.l(parcel, 3, this.b);
        a1f.s(parcel, r);
    }
}
