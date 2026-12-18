package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class x3f extends c4 {
    public static final Parcelable.Creator<x3f> CREATOR = new roe((byte) 28);
    public final int a;
    public final long b;
    public final ArrayList c;

    public x3f(int i, long j, ArrayList arrayList) {
        this.a = i;
        this.b = j;
        this.c = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        hkf.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        hkf.p(parcel, 4, this.c);
        hkf.s(parcel, r);
    }
}
