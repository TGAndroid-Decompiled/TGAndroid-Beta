package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class xgd extends c4 {
    public static final Parcelable.Creator<xgd> CREATOR = new psf((byte) 9);
    public String a;
    public String b;
    public kcc c;
    public awc d;
    public awc e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.l(parcel, 2, this.a);
        umf.l(parcel, 3, this.b);
        umf.k(parcel, 4, this.c, i);
        umf.k(parcel, 5, this.d, i);
        umf.k(parcel, 6, this.e, i);
        umf.s(parcel, r);
    }
}
