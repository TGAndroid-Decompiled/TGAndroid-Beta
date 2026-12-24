package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class w70 extends x70 {
    public static final Parcelable.Creator<w70> CREATOR = new faf((byte) 25);
    public final sb4 a;
    public final String b;
    public final int c;

    public w70(int i, int i2, String str) {
        try {
            this.a = sb4.a(i);
            this.b = str;
            this.c = i2;
        } catch (rb4 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof w70)) {
            return false;
        }
        w70 w70Var = (w70) obj;
        if (!tjf.a(this.a, w70Var.a) || !tjf.a(this.b, w70Var.b) || !tjf.a(Integer.valueOf(this.c), Integer.valueOf(w70Var.c))) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(this.c)});
    }

    public final String toString() {
        g5e g5eVar = new g5e(getClass().getSimpleName(), (byte) 2);
        String valueOf = String.valueOf((int) this.a.a);
        g5e g5eVar2 = new g5e((byte) 1);
        ((g5e) g5eVar.d).d = g5eVar2;
        g5eVar.d = g5eVar2;
        g5eVar2.c = valueOf;
        g5eVar2.b = "errorCode";
        String str = this.b;
        if (str != null) {
            g5eVar.b(str, "errorMessage");
        }
        return g5eVar.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        byte b = this.a.a;
        umf.q(parcel, 2, 4);
        parcel.writeInt(b);
        umf.l(parcel, 3, this.b);
        umf.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        umf.s(parcel, r);
    }
}
