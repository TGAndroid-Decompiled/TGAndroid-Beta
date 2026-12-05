package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class zoe extends c4 {
    public static final Parcelable.Creator<zoe> CREATOR = new obe((byte) 29);
    public final String a;
    public final String b;
    public final float c;
    public final int d;

    public zoe(float f, int i, String str, String str2) {
        this.b = str2;
        this.c = f;
        this.a = str;
        this.d = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 2, this.b);
        q6f.q(parcel, 3, 4);
        parcel.writeFloat(this.c);
        q6f.l(parcel, 4, this.a);
        q6f.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        q6f.s(parcel, r);
    }
}
