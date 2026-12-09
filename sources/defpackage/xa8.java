package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class xa8 extends c4 {
    public static final Parcelable.Creator<xa8> CREATOR = new rid((byte) 15);
    public int a;
    public Bundle b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        int i2 = this.a;
        r7f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        r7f.b(parcel, 3, this.b);
        r7f.s(parcel, r);
    }
}
