package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class yxb extends c4 {
    public static final Parcelable.Creator<yxb> CREATOR = new rid((byte) 9);
    public final wxb a;
    public final String b;

    static {
        new yxb("supported", null);
        new yxb("not-supported", null);
    }

    public yxb(String str, String str2) {
        r0f.h(str);
        try {
            this.a = wxb.a(str);
            this.b = str2;
        } catch (xxb e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof yxb)) {
            return false;
        }
        yxb yxbVar = (yxb) obj;
        if (!r9f.a(this.a, yxbVar.a) || !r9f.a(this.b, yxbVar.b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 2, this.a.a);
        u2f.l(parcel, 3, this.b);
        u2f.s(parcel, r);
    }
}
