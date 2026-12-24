package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class wvd extends c4 {
    public static final Parcelable.Creator<wvd> CREATOR = new vtd((byte) 12);
    public final int a;
    public final vx2 b;
    public final hwd c;

    public wvd(int i, vx2 vx2Var, hwd hwdVar) {
        this.a = i;
        this.b = vx2Var;
        this.c = hwdVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        umf.k(parcel, 2, this.b, i);
        umf.k(parcel, 3, this.c, i);
        umf.s(parcel, r);
    }
}
