package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class w70 extends x70 {
    public static final Parcelable.Creator<w70> CREATOR = new w8f((byte) 25);
    public final qb4 a;
    public final String b;
    public final int c;

    public w70(int i, int i2, String str) {
        try {
            this.a = qb4.a(i);
            this.b = str;
            this.c = i2;
        } catch (pb4 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof w70)) {
            return false;
        }
        w70 w70Var = (w70) obj;
        if (!lif.a(this.a, w70Var.a) || !lif.a(this.b, w70Var.b) || !lif.a(Integer.valueOf(this.c), Integer.valueOf(w70Var.c))) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(this.c)});
    }

    public final String toString() {
        x3e x3eVar = new x3e(getClass().getSimpleName(), (byte) 2);
        String valueOf = String.valueOf((int) this.a.a);
        x3e x3eVar2 = new x3e((byte) 1);
        ((x3e) x3eVar.d).d = x3eVar2;
        x3eVar.d = x3eVar2;
        x3eVar2.c = valueOf;
        x3eVar2.b = "errorCode";
        String str = this.b;
        if (str != null) {
            x3eVar.b(str, "errorMessage");
        }
        return x3eVar.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        byte b = this.a.a;
        nlf.q(parcel, 2, 4);
        parcel.writeInt(b);
        nlf.l(parcel, 3, this.b);
        nlf.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        nlf.s(parcel, r);
    }
}
