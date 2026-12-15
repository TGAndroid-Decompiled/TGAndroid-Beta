package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class wv9 extends c4 {
    public static final Parcelable.Creator<wv9> CREATOR = new dkd((byte) 17);
    public final int a;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final int e;

    public wv9(int i, int i2, int i3, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
        this.d = i2;
        this.e = i3;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        c9f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        c9f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        c9f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        c9f.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        c9f.s(parcel, r);
    }
}
