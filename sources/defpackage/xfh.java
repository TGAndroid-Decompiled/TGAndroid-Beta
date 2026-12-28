package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class xfh extends c4 {
    public static final Parcelable.Creator<xfh> CREATOR = new u0h((byte) 28);
    public final int a;
    public final long b;
    public final ArrayList c;

    public xfh(int i, long j, ArrayList arrayList) {
        this.a = i;
        this.b = j;
        this.c = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        wwh.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        wwh.p(parcel, 4, this.c);
        wwh.s(parcel, r);
    }
}
