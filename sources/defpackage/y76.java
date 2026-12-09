package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class y76 extends c4 {
    public static final Parcelable.Creator<y76> CREATOR = new ind((byte) 26);
    public final boolean a;
    public final String b;
    public final boolean c;
    public final o53 d;

    public y76() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y76.<init>():void");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof y76)) {
            return false;
        }
        y76 y76Var = (y76) obj;
        if (this.a == y76Var.a && bf1.d(this.b, y76Var.b) && this.c == y76Var.c && bf1.d(this.d, y76Var.d)) {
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
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        r7f.l(parcel, 3, this.b);
        r7f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        r7f.k(parcel, 5, this.d, i);
        r7f.s(parcel, r);
    }

    public y76(boolean z, String str, boolean z2, o53 o53Var) {
        this.a = z;
        this.b = str;
        this.c = z2;
        this.d = o53Var;
    }
}
