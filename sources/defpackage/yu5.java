package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class yu5 extends c4 {
    public static final Parcelable.Creator<yu5> CREATOR = new lbf((byte) 8);
    public String a;
    public String b;
    public int c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.l(parcel, 2, this.a);
        w4f.l(parcel, 3, this.b);
        int i2 = this.c;
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            i2 = 0;
        }
        w4f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        w4f.s(parcel, r);
    }
}
