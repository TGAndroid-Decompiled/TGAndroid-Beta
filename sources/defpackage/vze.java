package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class vze extends c4 {
    public static final Parcelable.Creator<vze> CREATOR = new oue((byte) 17);
    public Bundle a;
    public ab4[] b;
    public int c;
    public uu2 d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.b(parcel, 1, this.a);
        q6f.o(parcel, 2, this.b, i);
        int i2 = this.c;
        q6f.q(parcel, 3, 4);
        parcel.writeInt(i2);
        q6f.k(parcel, 4, this.d, i);
        q6f.s(parcel, r);
    }
}
