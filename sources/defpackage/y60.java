package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class y60 extends c4 {
    public static final Parcelable.Creator<y60> CREATOR = new cqf((byte) 2);
    public final qz a;
    public final Boolean b;
    public final vuc c;
    public final kt9 d;

    public y60(String str, Boolean bool, String str2, String str3) {
        qz a;
        vuc a2;
        if (str == null) {
            a = null;
        } else {
            try {
                a = qz.a(str);
            } catch (j2e | jt9 | pz e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.a = a;
        this.b = bool;
        if (str2 == null) {
            a2 = null;
        } else {
            a2 = vuc.a(str2);
        }
        this.c = a2;
        this.d = str3 != null ? kt9.a(str3) : null;
    }

    public final kt9 b() {
        kt9 kt9Var = this.d;
        if (kt9Var == null) {
            kt9Var = null;
            Boolean bool = this.b;
            if (bool != null) {
                if (!bool.booleanValue()) {
                    return null;
                }
                return kt9.RESIDENT_KEY_REQUIRED;
            }
        }
        return kt9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof y60)) {
            return false;
        }
        y60 y60Var = (y60) obj;
        if (!ghf.a(this.a, y60Var.a) || !ghf.a(this.b, y60Var.b) || !ghf.a(this.c, y60Var.c) || !ghf.a(b(), y60Var.b())) {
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
        StringBuilder p = wz8.p("AuthenticatorSelectionCriteria{\n attachment=", valueOf, ", \n requireResidentKey=");
        p.append(this.b);
        p.append(", \n requireUserVerification=");
        p.append(valueOf2);
        p.append(", \n residentKeyRequirement=");
        return y40.k(p, valueOf3, "\n }");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        String str;
        String str2;
        int r = hkf.r(parcel, 20293);
        String str3 = null;
        qz qzVar = this.a;
        if (qzVar == null) {
            str = null;
        } else {
            str = qzVar.a;
        }
        hkf.l(parcel, 2, str);
        hkf.a(parcel, 3, this.b);
        vuc vucVar = this.c;
        if (vucVar == null) {
            str2 = null;
        } else {
            str2 = vucVar.a;
        }
        hkf.l(parcel, 4, str2);
        kt9 b = b();
        if (b != null) {
            str3 = b.a;
        }
        hkf.l(parcel, 5, str3);
        hkf.s(parcel, r);
    }
}
