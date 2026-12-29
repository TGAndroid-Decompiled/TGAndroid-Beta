package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class zs5 extends c4 {
    public static final Parcelable.Creator<zs5> CREATOR = new o4h((byte) 21);
    public final int a;
    public final int b;
    public final int c;

    public zs5(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        n0i.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        n0i.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        n0i.s(parcel, r);
    }
}
