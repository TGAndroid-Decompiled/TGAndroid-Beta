package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class z25 extends c4 {
    public static final Parcelable.Creator<z25> CREATOR = new bed((byte) 16);
    public final boolean a;

    public z25(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof z25) || this.a != ((z25) obj).a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        u2f.s(parcel, r);
    }
}
