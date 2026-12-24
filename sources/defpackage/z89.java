package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class z89 extends c4 {
    public static final Parcelable.Creator<z89> CREATOR = new ynd((byte) 28);
    public final c99 a;
    public final c71 b;

    public z89(String str, int i) {
        saf.h(str);
        try {
            this.a = c99.a(str);
            try {
                this.b = c71.a(i);
            } catch (b71 e) {
                throw new IllegalArgumentException(e);
            }
        } catch (b99 e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof z89) {
            z89 z89Var = (z89) obj;
            if (this.a.equals(z89Var.a) && this.b.equals(z89Var.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        return o40.k("PublicKeyCredentialParameters{\n type=", String.valueOf(this.a), ", \n algorithm=", String.valueOf(this.b), "\n }");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        this.a.getClass();
        vcf.l(parcel, 2, "public-key");
        vcf.i(parcel, 3, Integer.valueOf(this.b.a.a()));
        vcf.s(parcel, r);
    }
}
