package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class xfd extends c4 {
    public static final Parcelable.Creator<xfd> CREATOR = new r37((byte) 24);
    public final ArrayList a;

    public xfd(ArrayList arrayList) {
        arrayList.getClass();
        this.a = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = o9f.r(parcel, 20293);
        o9f.p(parcel, 1, this.a);
        o9f.s(parcel, r);
    }
}
