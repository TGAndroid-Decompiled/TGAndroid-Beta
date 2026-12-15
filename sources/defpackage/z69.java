package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class z69 extends c4 {
    public static final Parcelable.Creator<z69> CREATOR = new dkd((byte) 28);
    public final c79 a;
    public final f71 b;

    public z69(String str, int i) {
        z6f.h(str);
        try {
            this.a = c79.a(str);
            try {
                this.b = f71.a(i);
            } catch (e71 e) {
                throw new IllegalArgumentException(e);
            }
        } catch (b79 e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof z69) {
            z69 z69Var = (z69) obj;
            if (this.a.equals(z69Var.a) && this.b.equals(z69Var.b)) {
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
        int r = c9f.r(parcel, 20293);
        this.a.getClass();
        c9f.l(parcel, 2, "public-key");
        c9f.i(parcel, 3, Integer.valueOf(this.b.a.a()));
        c9f.s(parcel, r);
    }
}
