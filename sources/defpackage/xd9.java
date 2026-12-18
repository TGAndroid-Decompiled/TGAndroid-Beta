package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class xd9 extends c4 {
    public static final Parcelable.Creator<xd9> CREATOR = new evd((byte) 28);
    public final ae9 a;
    public final w71 b;

    public xd9(String str, int i) {
        mif.h(str);
        try {
            this.a = ae9.a(str);
            try {
                this.b = w71.a(i);
            } catch (v71 e) {
                throw new IllegalArgumentException(e);
            }
        } catch (zd9 e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xd9) {
            xd9 xd9Var = (xd9) obj;
            if (this.a.equals(xd9Var.a) && this.b.equals(xd9Var.b)) {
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
        return y40.j("PublicKeyCredentialParameters{\n type=", String.valueOf(this.a), ", \n algorithm=", String.valueOf(this.b), "\n }");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        this.a.getClass();
        hkf.l(parcel, 2, "public-key");
        hkf.i(parcel, 3, Integer.valueOf(this.b.a.a()));
        hkf.s(parcel, r);
    }
}
