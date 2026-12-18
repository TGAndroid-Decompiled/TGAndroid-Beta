package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
public final class y2g extends c4 {
    public static final Parcelable.Creator<y2g> CREATOR = new cqf((byte) 25);
    public final ArrayList a;

    public y2g(ArrayList arrayList) {
        mif.h(arrayList);
        this.a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof y2g) {
            ArrayList arrayList = ((y2g) obj).a;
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
        int r = hkf.r(parcel, 20293);
        hkf.p(parcel, 1, this.a);
        hkf.s(parcel, r);
    }
}
