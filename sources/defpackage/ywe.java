package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class ywe extends c4 {
    public static final Parcelable.Creator<ywe> CREATOR = new uhe((byte) 28);
    public final int a;
    public final long b;
    public final ArrayList c;

    public ywe(int i, long j, ArrayList arrayList) {
        this.a = i;
        this.b = j;
        this.c = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        ucf.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        ucf.p(parcel, 4, this.c);
        ucf.s(parcel, r);
    }
}
