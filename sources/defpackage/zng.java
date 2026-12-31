package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class zng extends e4 {
    public static final Parcelable.Creator<zng> CREATOR = new bng((byte) 7);
    public final String a;

    public zng(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zng)) {
            return false;
        }
        return t5i.a(this.a, ((zng) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 1, this.a);
        o8i.s(parcel, r);
    }
}
