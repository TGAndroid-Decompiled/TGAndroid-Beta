package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class w25 extends c4 {
    public static final Parcelable.Creator<w25> CREATOR = new rz6((byte) 27);
    public final int a;
    public final int b;
    public final Bundle c;

    public w25(int i, int i2, Bundle bundle) {
        this.a = i;
        this.b = i2;
        this.c = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u2f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        u2f.b(parcel, 3, this.c);
        u2f.s(parcel, r);
    }
}
