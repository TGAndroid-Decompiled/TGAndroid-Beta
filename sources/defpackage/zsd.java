package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class zsd extends c4 {
    public static final Parcelable.Creator<zsd> CREATOR = new wa7((byte) 24);
    public final ArrayList a;

    public zsd(ArrayList arrayList) {
        arrayList.getClass();
        this.a = arrayList;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = umf.r(parcel, 20293);
        umf.p(parcel, 1, this.a);
        umf.s(parcel, r);
    }
}
