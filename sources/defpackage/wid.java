package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class wid extends c4 {
    public static final Parcelable.Creator<wid> CREATOR = new egd((byte) 20);
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    public wid(int i, int i2, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.l(parcel, 2, this.a);
        w4f.l(parcel, 3, this.b);
        w4f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        w4f.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        w4f.s(parcel, r);
    }
}
