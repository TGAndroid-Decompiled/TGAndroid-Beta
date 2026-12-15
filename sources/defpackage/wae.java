package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class wae extends c4 {
    public static final Parcelable.Creator<wae> CREATOR = new i5e((byte) 23);
    public final int a;
    public final ArrayList b;

    public wae(int i, ArrayList arrayList) {
        this.a = i;
        this.b = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        m9f.p(parcel, 3, this.b);
        m9f.s(parcel, r);
    }
}
