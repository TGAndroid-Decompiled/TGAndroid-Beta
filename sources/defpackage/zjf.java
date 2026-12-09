package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class zjf extends c4 {
    public static final Parcelable.Creator<zjf> CREATOR = new ydf((byte) 10);
    public final String a;
    public final float b;
    public final String c;
    public final int d;

    public zjf(float f, int i, String str, String str2) {
        this.a = str;
        this.b = f;
        this.c = str2;
        this.d = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.l(parcel, 1, this.a);
        r7f.q(parcel, 2, 4);
        parcel.writeFloat(this.b);
        r7f.l(parcel, 3, this.c);
        r7f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        r7f.s(parcel, r);
    }
}
