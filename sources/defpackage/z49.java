package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class z49 extends c4 {
    public static final Parcelable.Creator<z49> CREATOR = new yhd((byte) 28);
    public final c59 a;
    public final x61 b;

    public z49(String str, int i) {
        r4f.h(str);
        try {
            this.a = c59.a(str);
            try {
                this.b = x61.a(i);
            } catch (w61 e) {
                throw new IllegalArgumentException(e);
            }
        } catch (b59 e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof z49) {
            z49 z49Var = (z49) obj;
            if (this.a.equals(z49Var.a) && this.b.equals(z49Var.b)) {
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
        return f10.j("PublicKeyCredentialParameters{\n type=", String.valueOf(this.a), ", \n algorithm=", String.valueOf(this.b), "\n }");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        this.a.getClass();
        u6f.l(parcel, 2, "public-key");
        u6f.i(parcel, 3, Integer.valueOf(this.b.a.a()));
        u6f.s(parcel, r);
    }
}
