package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class zpf extends c4 {
    public static final Parcelable.Creator<zpf> CREATOR = new bqf((byte) 0);
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public zpf(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        u3f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        u3f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        u3f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        u3f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        u3f.s(parcel, r);
    }
}
