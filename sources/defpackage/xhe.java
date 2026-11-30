package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class xhe extends c4 {
    public static final Parcelable.Creator<xhe> CREATOR = new d6e((byte) 16);
    public final int a;
    public final String b;

    public xhe(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        a1f.l(parcel, 3, this.b);
        a1f.s(parcel, r);
    }
}
