package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class xgg extends e4 {
    public static final Parcelable.Creator<xgg> CREATOR = new veg((byte) 12);
    public final int a;
    public final gt2 b;
    public final ghg c;

    public xgg(int i, gt2 gt2Var, ghg ghgVar) {
        this.a = i;
        this.b = gt2Var;
        this.c = ghgVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        o8i.k(parcel, 2, this.b, i);
        o8i.k(parcel, 3, this.c, i);
        o8i.s(parcel, r);
    }
}
