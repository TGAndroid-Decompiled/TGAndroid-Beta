package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class yzb extends c4 {
    public static final Parcelable.Creator<yzb> CREATOR = new ukd((byte) 9);
    public final wzb a;
    public final String b;

    static {
        new yzb("supported", null);
        new yzb("not-supported", null);
    }

    public yzb(String str, String str2) {
        u2f.h(str);
        try {
            this.a = wzb.a(str);
            this.b = str2;
        } catch (xzb e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof yzb)) {
            return false;
        }
        yzb yzbVar = (yzb) obj;
        if (!ubf.a(this.a, yzbVar.a) || !ubf.a(this.b, yzbVar.b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.l(parcel, 2, this.a.a);
        v4f.l(parcel, 3, this.b);
        v4f.s(parcel, r);
    }
}
