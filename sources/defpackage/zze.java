package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class zze extends c4 {
    public static final Parcelable.Creator<zze> CREATOR = new tue((byte) 17);
    public Bundle a;
    public eb4[] b;
    public int c;
    public yu2 d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.b(parcel, 1, this.a);
        u6f.o(parcel, 2, this.b, i);
        int i2 = this.c;
        u6f.q(parcel, 3, 4);
        parcel.writeInt(i2);
        u6f.k(parcel, 4, this.d, i);
        u6f.s(parcel, r);
    }
}
