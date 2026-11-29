package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
public final class xkf extends c4 {
    public static final Parcelable.Creator<xkf> CREATOR = new c8f((byte) 25);
    public final ArrayList a;

    public xkf(ArrayList arrayList) {
        hze.h(arrayList);
        this.a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xkf) {
            ArrayList arrayList = ((xkf) obj).a;
            ArrayList arrayList2 = this.a;
            if (arrayList2.containsAll(arrayList) && arrayList.containsAll(arrayList2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{new HashSet(this.a)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.p(parcel, 1, this.a);
        m1f.s(parcel, r);
    }
}
