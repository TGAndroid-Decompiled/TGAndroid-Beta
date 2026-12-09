package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class yac extends c4 {
    public static final Parcelable.Creator<yac> CREATOR = new rid((byte) 25);
    public int a;
    public String b;
    public String c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        int i2 = this.a;
        r7f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        r7f.l(parcel, 2, this.b);
        r7f.l(parcel, 3, this.c);
        r7f.s(parcel, r);
    }
}
