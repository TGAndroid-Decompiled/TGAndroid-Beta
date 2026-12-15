package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class yuf extends c4 {
    public static final Parcelable.Creator<yuf> CREATOR = new nvf((byte) 5);
    public final boolean a;

    public yuf(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof yuf) && this.a == ((yuf) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        if (this.a) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        m9f.s(parcel, r);
    }
}
