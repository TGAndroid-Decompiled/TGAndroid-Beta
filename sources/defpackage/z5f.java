package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class z5f extends c4 {
    public static final Parcelable.Creator<z5f> CREATOR = new t0f((byte) 17);
    public Bundle a;
    public vb4[] b;
    public int c;
    public mv2 d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.b(parcel, 1, this.a);
        ucf.o(parcel, 2, this.b, i);
        int i2 = this.c;
        ucf.q(parcel, 3, 4);
        parcel.writeInt(i2);
        ucf.k(parcel, 4, this.d, i);
        ucf.s(parcel, r);
    }
}
