package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class yf0 extends c4 {
    public static final Parcelable.Creator<yf0> CREATOR = new lee((byte) 1);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public xf0 f;
    public xf0 h;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.l(parcel, 2, this.a);
        q9f.l(parcel, 3, this.b);
        q9f.l(parcel, 4, this.c);
        q9f.l(parcel, 5, this.d);
        q9f.l(parcel, 6, this.e);
        q9f.k(parcel, 7, this.f, i);
        q9f.k(parcel, 8, this.h, i);
        q9f.s(parcel, r);
    }
}
