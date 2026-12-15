package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class zfd extends c4 {
    public static final Parcelable.Creator<zfd> CREATOR = new t37((byte) 24);
    public final ArrayList a;

    public zfd(ArrayList arrayList) {
        arrayList.getClass();
        this.a = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = q9f.r(parcel, 20293);
        q9f.p(parcel, 1, this.a);
        q9f.s(parcel, r);
    }
}
