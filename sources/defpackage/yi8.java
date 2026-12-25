package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class yi8 extends c4 {
    public static final Parcelable.Creator<yi8> CREATOR = new jwd((byte) 15);
    public int a;
    public Bundle b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        int i2 = this.a;
        nlf.q(parcel, 2, 4);
        parcel.writeInt(i2);
        nlf.b(parcel, 3, this.b);
        nlf.s(parcel, r);
    }
}
