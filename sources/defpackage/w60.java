package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class w60 extends x60 {
    public static final Parcelable.Creator<w60> CREATOR = new s7f((byte) 25);
    public final la4 a;
    public final String b;
    public final int c;

    public w60(int i, int i2, String str) {
        try {
            this.a = la4.a(i);
            this.b = str;
            this.c = i2;
        } catch (ka4 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof w60)) {
            return false;
        }
        w60 w60Var = (w60) obj;
        if (!ghf.a(this.a, w60Var.a) || !ghf.a(this.b, w60Var.b) || !ghf.a(Integer.valueOf(this.c), Integer.valueOf(w60Var.c))) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(this.c)});
    }

    public final String toString() {
        r2e r2eVar = new r2e(getClass().getSimpleName(), (byte) 2);
        String valueOf = String.valueOf((int) this.a.a);
        r2e r2eVar2 = new r2e((byte) 1);
        ((r2e) r2eVar.d).d = r2eVar2;
        r2eVar.d = r2eVar2;
        r2eVar2.c = valueOf;
        r2eVar2.b = "errorCode";
        String str = this.b;
        if (str != null) {
            r2eVar.b(str, "errorMessage");
        }
        return r2eVar.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        byte b = this.a.a;
        hkf.q(parcel, 2, 4);
        parcel.writeInt(b);
        hkf.l(parcel, 3, this.b);
        hkf.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        hkf.s(parcel, r);
    }
}
