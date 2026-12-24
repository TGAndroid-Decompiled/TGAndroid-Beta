package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class zc5 extends c4 {
    public static final Parcelable.Creator<zc5> CREATOR = new wa7((byte) 27);
    public final int a;
    public final int b;
    public final Bundle c;

    public zc5(int i, int i2, Bundle bundle) {
        this.a = i;
        this.b = i2;
        this.c = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        umf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        umf.b(parcel, 3, this.c);
        umf.s(parcel, r);
    }
}
