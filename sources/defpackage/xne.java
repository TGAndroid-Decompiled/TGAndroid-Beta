package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class xne extends c4 {
    public static final Parcelable.Creator<xne> CREATOR = new fce((byte) 16);
    public final int a;
    public final String b;

    public xne(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        i7f.l(parcel, 3, this.b);
        i7f.s(parcel, r);
    }
}
