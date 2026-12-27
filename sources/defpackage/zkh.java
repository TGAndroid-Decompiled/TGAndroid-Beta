package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class zkh extends c4 {
    public static final Parcelable.Creator<zkh> CREATOR = new vbh((byte) 18);
    public final int a;
    public final ArrayList b;
    public final txg c;

    public zkh(int i, ArrayList arrayList, txg txgVar) {
        this.a = i;
        this.b = arrayList;
        this.c = txgVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        g6h.p(parcel, 2, this.b);
        g6h.k(parcel, 3, this.c, i);
        g6h.s(parcel, r);
    }
}
