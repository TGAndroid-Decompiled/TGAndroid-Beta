package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class yof extends c4 {
    public static final Parcelable.Creator<yof> CREATOR = new uff((byte) 18);
    public final int a;
    public final ArrayList b;
    public final r1f c;

    public yof(int i, ArrayList arrayList, r1f r1fVar) {
        this.a = i;
        this.b = arrayList;
        this.c = r1fVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        o9f.p(parcel, 2, this.b);
        o9f.k(parcel, 3, this.c, i);
        o9f.s(parcel, r);
    }
}
