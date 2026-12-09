package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
public final class wsb extends c4 {
    public static final Parcelable.Creator<wsb> CREATOR = new xed((byte) 0);
    public final int a;
    public List b;

    public wsb(int i, List list) {
        this.a = i;
        this.b = list;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        r7f.p(parcel, 2, this.b);
        r7f.s(parcel, r);
    }
}
