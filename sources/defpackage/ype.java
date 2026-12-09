package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ype extends c4 {
    public static final Parcelable.Creator<ype> CREATOR = new mce((byte) 29);
    public final String a;
    public final String b;
    public final float c;
    public final int d;

    public ype(float f, int i, String str, String str2) {
        this.b = str2;
        this.c = f;
        this.a = str;
        this.d = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.l(parcel, 2, this.b);
        r7f.q(parcel, 3, 4);
        parcel.writeFloat(this.c);
        r7f.l(parcel, 4, this.a);
        r7f.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        r7f.s(parcel, r);
    }
}
