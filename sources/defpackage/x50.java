package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class x50 extends c4 {
    public static final Parcelable.Creator<x50> CREATOR = new p2e((byte) 13);
    public final boolean a;

    public x50(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof x50) || this.a != ((x50) obj).a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        q6f.s(parcel, r);
    }
}
