package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class xs5 extends c4 {
    public static final Parcelable.Creator<xs5> CREATOR = new u0h((byte) 21);
    public final int a;
    public final int b;
    public final int c;

    public xs5(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        wwh.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        wwh.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        wwh.s(parcel, r);
    }
}
