package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ye0 extends c4 {
    public static final Parcelable.Creator<ye0> CREATOR = new fpe((byte) 27);
    public String a;
    public String b;
    public int c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 2, this.a);
        a1f.l(parcel, 3, this.b);
        int i2 = this.c;
        a1f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        a1f.s(parcel, r);
    }
}
