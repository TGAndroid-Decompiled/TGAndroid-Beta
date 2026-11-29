package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class yf0 extends c4 {
    public static final Parcelable.Creator<yf0> CREATOR = new rpe((byte) 27);
    public String a;
    public String b;
    public int c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.l(parcel, 2, this.a);
        m1f.l(parcel, 3, this.b);
        int i2 = this.c;
        m1f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        m1f.s(parcel, r);
    }
}
