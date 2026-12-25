package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class xyd extends c4 {
    public static final Parcelable.Creator<xyd> CREATOR = new jwd((byte) 20);
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    public xyd(int i, int i2, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 2, this.a);
        nlf.l(parcel, 3, this.b);
        nlf.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        nlf.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        nlf.s(parcel, r);
    }
}
