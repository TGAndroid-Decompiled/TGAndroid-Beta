package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class y70 extends c4 {
    public static final Parcelable.Creator<y70> CREATOR = new grf((byte) 2);
    public final s00 a;
    public final Boolean b;
    public final uvc c;
    public final bu9 d;

    public y70(String str, Boolean bool, String str2, String str3) {
        s00 a;
        uvc a2;
        if (str == null) {
            a = null;
        } else {
            try {
                a = s00.a(str);
            } catch (au9 | o3e | r00 e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        if (str2 == null) {
            a2 = null;
        } else {
            a2 = uvc.a(str2);
        }
        this.c = a2;
        this.d = str3 != null ? bu9.a(str3) : null;
    }

    public final bu9 b() {
        bu9 bu9Var = this.d;
        if (bu9Var == null) {
            bu9Var = null;
            Boolean bool = this.b;
            if (bool != null) {
                if (!bool.booleanValue()) {
                    return null;
                }
                return bu9.RESIDENT_KEY_REQUIRED;
            }
        }
        return bu9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof y70)) {
            return false;
        }
        y70 y70Var = (y70) obj;
        if (!lif.a(this.a, y70Var.a) || !lif.a(this.b, y70Var.b) || !lif.a(this.c, y70Var.c) || !lif.a(b(), y70Var.b())) {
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
        StringBuilder p = k09.p("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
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
        int r = nlf.r(parcel, 20293);
        String str3 = null;
        s00 s00Var = this.a;
        if (s00Var == null) {
            str = null;
        } else {
            str = s00Var.a;
        }
        nlf.l(parcel, 2, str);
        nlf.a(parcel, 3, this.b);
        uvc uvcVar = this.c;
        if (uvcVar == null) {
            str2 = null;
        } else {
            str2 = uvcVar.a;
        }
        nlf.l(parcel, 4, str2);
        bu9 b = b();
        if (b != null) {
            str3 = b.a;
        }
        nlf.l(parcel, 5, str3);
        nlf.s(parcel, r);
    }
}
