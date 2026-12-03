package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class zu5 extends c4 {
    public static final Parcelable.Creator<zu5> CREATOR = new kbf((byte) 8);
    public String a;
    public String b;
    public int c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.l(parcel, 2, this.a);
        v4f.l(parcel, 3, this.b);
        int i2 = this.c;
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            i2 = 0;
        }
        v4f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        v4f.s(parcel, r);
    }
}
