package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class y3d extends c4 {
    public static final Parcelable.Creator<y3d> CREATOR = new sff((byte) 9);
    public String a;
    public String b;
    public w1c c;
    public wkc d;
    public wkc e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.l(parcel, 2, this.a);
        m9f.l(parcel, 3, this.b);
        m9f.k(parcel, 4, this.c, i);
        m9f.k(parcel, 5, this.d, i);
        m9f.k(parcel, 6, this.e, i);
        m9f.s(parcel, r);
    }
}
