package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class zdg extends e4 {
    public static final Parcelable.Creator<zdg> CREATOR = new a17((byte) 24);
    public final ArrayList a;

    public zdg(ArrayList arrayList) {
        arrayList.getClass();
        this.a = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = o8i.r(parcel, 20293);
        o8i.p(parcel, 1, this.a);
        o8i.s(parcel, r);
    }
}
