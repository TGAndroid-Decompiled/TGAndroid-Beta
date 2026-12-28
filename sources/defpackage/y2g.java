package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
public final class y2g extends c4 {
    public static final Parcelable.Creator<y2g> CREATOR = new r37((byte) 26);
    public final List a;

    public y2g(List list) {
        list.getClass();
        this.a = list;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = wwh.r(parcel, 20293);
        wwh.h(parcel, 1, this.a);
        wwh.s(parcel, r);
    }
}
