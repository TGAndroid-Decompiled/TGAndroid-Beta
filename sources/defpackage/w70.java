package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class w70 extends c4 {
    public static final Parcelable.Creator<w70> CREATOR = new vbh((byte) 2);
    public final q00 a;
    public final Boolean b;
    public final ige c;
    public final wu9 d;

    public w70(String str, Boolean bool, String str2, String str3) {
        q00 a;
        ige a2;
        if (str == null) {
            a = null;
        } else {
            try {
                a = q00.a(str);
            } catch (eof | p00 | vu9 e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        if (str2 == null) {
            a2 = null;
        } else {
            a2 = ige.a(str2);
        }
        this.c = a2;
        this.d = str3 != null ? wu9.a(str3) : null;
    }

    public final wu9 b() {
        wu9 wu9Var = this.d;
        if (wu9Var == null) {
            wu9Var = null;
            Boolean bool = this.b;
            if (bool != null) {
                if (!bool.booleanValue()) {
                    return null;
                }
                return wu9.RESIDENT_KEY_REQUIRED;
            }
        }
        return wu9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof w70)) {
            return false;
        }
        w70 w70Var = (w70) obj;
        if (!a3h.a(this.a, w70Var.a) || !a3h.a(this.b, w70Var.b) || !a3h.a(this.c, w70Var.c) || !a3h.a(b(), w70Var.b())) {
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
        StringBuilder p = g19.p("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
        p.append(this.b);
        p.append(", \n requireUserVerification=");
        p.append(valueOf2);
        p.append(", \n residentKeyRequirement=");
        return w50.k(p, valueOf3, "\n }");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        String str;
        String str2;
        int r = g6h.r(parcel, 20293);
        String str3 = null;
        q00 q00Var = this.a;
        if (q00Var == null) {
            str = null;
        } else {
            str = q00Var.a;
        }
        g6h.l(parcel, 2, str);
        g6h.a(parcel, 3, this.b);
        ige igeVar = this.c;
        if (igeVar == null) {
            str2 = null;
        } else {
            str2 = igeVar.a;
        }
        g6h.l(parcel, 4, str2);
        wu9 b = b();
        if (b != null) {
            str3 = b.a;
        }
        g6h.l(parcel, 5, str3);
        g6h.s(parcel, r);
    }
}
