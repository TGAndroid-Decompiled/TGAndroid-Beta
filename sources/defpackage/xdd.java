package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class xdd extends c4 {
    public static final Parcelable.Creator<xdd> CREATOR = new vcd((byte) 12);
    public final int a;
    public final int b;
    public final long c;
    public final long d;

    public xdd(int i, int i2, long j, long j2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = j2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xdd) {
            xdd xddVar = (xdd) obj;
            if (this.a == xddVar.a && this.b == xddVar.b && this.c == xddVar.c && this.d == xddVar.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.a), Long.valueOf(this.d), Long.valueOf(this.c)});
    }

    public final String toString() {
        StringBuilder p = ht2.p("NetworkLocationStatus: Wifi status: ", this.a, " Cell status: ", this.b, " elapsed time NS: ");
        p.append(this.d);
        p.append(" system time ms: ");
        p.append(this.c);
        return p.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        m1f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        m1f.q(parcel, 3, 8);
        parcel.writeLong(this.c);
        m1f.q(parcel, 4, 8);
        parcel.writeLong(this.d);
        m1f.s(parcel, r);
    }
}
