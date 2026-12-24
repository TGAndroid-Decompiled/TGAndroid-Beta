package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class yf0 extends c4 {
    public static final Parcelable.Creator<yf0> CREATOR = new uhe((byte) 1);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public xf0 f;
    public xf0 h;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.l(parcel, 2, this.a);
        ucf.l(parcel, 3, this.b);
        ucf.l(parcel, 4, this.c);
        ucf.l(parcel, 5, this.d);
        ucf.l(parcel, 6, this.e);
        ucf.k(parcel, 7, this.f, i);
        ucf.k(parcel, 8, this.h, i);
        ucf.s(parcel, r);
    }
}
