package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ze0 extends c4 {
    public static final Parcelable.Creator<ze0> CREATOR = new z8e((byte) 1);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public ye0 f;
    public ye0 h;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.l(parcel, 2, this.a);
        x3f.l(parcel, 3, this.b);
        x3f.l(parcel, 4, this.c);
        x3f.l(parcel, 5, this.d);
        x3f.l(parcel, 6, this.e);
        x3f.k(parcel, 7, this.f, i);
        x3f.k(parcel, 8, this.h, i);
        x3f.s(parcel, r);
    }
}
