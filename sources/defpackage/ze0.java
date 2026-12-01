package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ze0 extends c4 {
    public static final Parcelable.Creator<ze0> CREATOR = new a9e((byte) 1);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public ye0 f;
    public ye0 h;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 2, this.a);
        y3f.l(parcel, 3, this.b);
        y3f.l(parcel, 4, this.c);
        y3f.l(parcel, 5, this.d);
        y3f.l(parcel, 6, this.e);
        y3f.k(parcel, 7, this.f, i);
        y3f.k(parcel, 8, this.h, i);
        y3f.s(parcel, r);
    }
}
