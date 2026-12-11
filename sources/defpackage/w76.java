package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class w76 extends c4 {
    public static final Parcelable.Creator<w76> CREATOR = new bnd((byte) 26);
    public final boolean a;
    public final String b;
    public final boolean c;
    public final m53 d;

    public w76() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w76.<init>():void");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof w76)) {
            return false;
        }
        w76 w76Var = (w76) obj;
        if (this.a == w76Var.a && af1.d(this.b, w76Var.b) && this.c == w76Var.c && af1.d(this.d, w76Var.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a), this.b, Boolean.valueOf(this.c), this.d});
    }

    public final String toString() {
        return "LaunchOptions(relaunchIfRunning=" + this.a + ", language=" + this.b + ", androidReceiverCompatible: " + this.c + ")";
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        i7f.l(parcel, 3, this.b);
        i7f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        i7f.k(parcel, 5, this.d, i);
        i7f.s(parcel, r);
    }

    public w76(boolean z, String str, boolean z2, m53 m53Var) {
        this.a = z;
        this.b = str;
        this.c = z2;
        this.d = m53Var;
    }
}
