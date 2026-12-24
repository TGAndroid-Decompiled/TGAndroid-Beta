package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class z36 extends c4 {
    public static final Parcelable.Creator<z36> CREATOR = new psf((byte) 8);
    public String a;
    public String b;
    public int c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.l(parcel, 2, this.a);
        umf.l(parcel, 3, this.b);
        int i2 = this.c;
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            i2 = 0;
        }
        umf.q(parcel, 4, 4);
        parcel.writeInt(i2);
        umf.s(parcel, r);
    }
}
