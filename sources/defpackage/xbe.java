package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class xbe extends c4 {
    public static final Parcelable.Creator<xbe> CREATOR = new y4e((byte) 27);
    public final int a;
    public final goe b;

    public xbe(int i, goe goeVar) {
        this.a = i;
        this.b = goeVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        c9f.k(parcel, 3, this.b, i);
        c9f.s(parcel, r);
    }
}
