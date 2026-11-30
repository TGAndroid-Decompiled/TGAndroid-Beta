package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class zpd extends c4 {
    public static final Parcelable.Creator<zpd> CREATOR = new opd((byte) 18);
    public final boolean a;
    public final long b;
    public final long c;

    public zpd(long j, long j2, boolean z) {
        this.a = z;
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zpd) {
            zpd zpdVar = (zpd) obj;
            if (this.a == zpdVar.a && this.b == zpdVar.b && this.c == zpdVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a), Long.valueOf(this.b), Long.valueOf(this.c)});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CollectForDebugParcelable[skipPersistentStorage: ");
        sb.append(this.a);
        sb.append(",collectForDebugStartTimeMillis: ");
        sb.append(this.b);
        sb.append(",collectForDebugExpiryTimeMillis: ");
        return uv6.q(sb, this.c, "]");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        u2f.q(parcel, 2, 8);
        parcel.writeLong(this.c);
        u2f.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        u2f.s(parcel, r);
    }
}
