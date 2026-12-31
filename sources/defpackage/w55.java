package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class w55 extends e4 {
    public static final Parcelable.Creator<w55> CREATOR = new a17((byte) 27);
    public final int a;
    public final int b;
    public final Bundle c;

    public w55(int i, int i2, Bundle bundle) {
        this.a = i;
        this.b = i2;
        this.c = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        o8i.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        o8i.b(parcel, 3, this.c);
        o8i.s(parcel, r);
    }
}
