package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class zzb extends c4 {
    public static final Parcelable.Creator<zzb> CREATOR = new vkd((byte) 9);
    public final xzb a;
    public final String b;

    static {
        new zzb("supported", null);
        new zzb("not-supported", null);
    }

    public zzb(String str, String str2) {
        v2f.h(str);
        try {
            this.a = xzb.a(str);
            this.b = str2;
        } catch (yzb e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzb)) {
            return false;
        }
        zzb zzbVar = (zzb) obj;
        if (!vbf.a(this.a, zzbVar.a) || !vbf.a(this.b, zzbVar.b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.l(parcel, 2, this.a.a);
        w4f.l(parcel, 3, this.b);
        w4f.s(parcel, r);
    }
}
