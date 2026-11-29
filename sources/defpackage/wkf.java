package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
public final class wkf extends c4 {
    public static final Parcelable.Creator<wkf> CREATOR = new c8f((byte) 24);
    public final boolean a;
    public final ArrayList b;

    public wkf(ArrayList arrayList, boolean z) {
        this.a = z;
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && wkf.class == obj.getClass()) {
                wkf wkfVar = (wkf) obj;
                if (this.a == wkfVar.a) {
                    ArrayList arrayList = wkfVar.b;
                    ArrayList arrayList2 = this.b;
                    if (arrayList2 != arrayList) {
                        if (arrayList2 != null && arrayList2.equals(arrayList)) {
                            return true;
                        }
                        return false;
                    }
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a), this.b});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.b);
        return "AppWearDetailsParcelable{isWatchface=" + this.a + ", watchfaceCategories=" + valueOf + "}";
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        m1f.n(parcel, 2, this.b);
        m1f.s(parcel, r);
    }
}
