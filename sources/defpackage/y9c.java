package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class y9c extends c4 {
    public static final Parcelable.Creator<y9c> CREATOR = new shd((byte) 25);
    public int a;
    public String b;
    public String c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        int i2 = this.a;
        q6f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        q6f.l(parcel, 2, this.b);
        q6f.l(parcel, 3, this.c);
        q6f.s(parcel, r);
    }
}
