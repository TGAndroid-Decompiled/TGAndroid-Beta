package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class y70 extends c4 {
    public static final Parcelable.Creator<y70> CREATOR = new psf((byte) 2);
    public final s00 a;
    public final Boolean b;
    public final dxc c;
    public final bv9 d;

    public y70(String str, Boolean bool, String str2, String str3) {
        s00 a;
        dxc a2;
        if (str == null) {
            a = null;
        } else {
            try {
                a = s00.a(str);
            } catch (av9 | r00 | x4e e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        if (str2 == null) {
            a2 = null;
        } else {
            a2 = dxc.a(str2);
        }
        this.c = a2;
        this.d = str3 != null ? bv9.a(str3) : null;
    }

    public final bv9 b() {
        bv9 bv9Var = this.d;
        if (bv9Var == null) {
            bv9Var = null;
            Boolean bool = this.b;
            if (bool != null) {
                if (!bool.booleanValue()) {
                    return null;
                }
                return bv9.RESIDENT_KEY_REQUIRED;
            }
        }
        return bv9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof y70)) {
            return false;
        }
        y70 y70Var = (y70) obj;
        if (!tjf.a(this.a, y70Var.a) || !tjf.a(this.b, y70Var.b) || !tjf.a(this.c, y70Var.c) || !tjf.a(b(), y70Var.b())) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, b()});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.c);
        String valueOf3 = String.valueOf(this.d);
        StringBuilder p = j19.p("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
        p.append(this.b);
        p.append(", \n requireUserVerification=");
        p.append(valueOf2);
        p.append(", \n residentKeyRequirement=");
        return y50.k(p, valueOf3, "\n }");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        String str;
        String str2;
        int r = umf.r(parcel, 20293);
        String str3 = null;
        s00 s00Var = this.a;
        if (s00Var == null) {
            str = null;
        } else {
            str = s00Var.a;
        }
        umf.l(parcel, 2, str);
        umf.a(parcel, 3, this.b);
        dxc dxcVar = this.c;
        if (dxcVar == null) {
            str2 = null;
        } else {
            str2 = dxcVar.a;
        }
        umf.l(parcel, 4, str2);
        bv9 b = b();
        if (b != null) {
            str3 = b.a;
        }
        umf.l(parcel, 5, str3);
        umf.s(parcel, r);
    }
}
