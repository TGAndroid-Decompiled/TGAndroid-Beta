package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class wb8 extends c4 {
    public static final Parcelable.Creator<wb8> CREATOR = new qkd((byte) 15);
    public int a;
    public Bundle b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        int i2 = this.a;
        q9f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        q9f.b(parcel, 3, this.b);
        q9f.s(parcel, r);
    }
}
