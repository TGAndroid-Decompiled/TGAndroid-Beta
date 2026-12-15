package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class yae extends c4 {
    public static final Parcelable.Creator<yae> CREATOR = new k5e((byte) 23);
    public final int a;
    public final ArrayList b;

    public yae(int i, ArrayList arrayList) {
        this.a = i;
        this.b = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        o9f.p(parcel, 3, this.b);
        o9f.s(parcel, r);
    }
}
