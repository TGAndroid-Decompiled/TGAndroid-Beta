package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class z8g extends c4 {
    public static final Parcelable.Creator<z8g> CREATOR = new jwd((byte) 7);
    public final boolean a;

    public z8g(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof z8g) || this.a != ((z8g) obj).a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        nlf.s(parcel, r);
    }
}
