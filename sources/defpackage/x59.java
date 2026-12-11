package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
public final class x59 extends c4 {
    public static final Parcelable.Creator<x59> CREATOR;
    public final b69 a;
    public final doe b;
    public final ArrayList c;

    static {
        cwd.y(2, pxd.a, pxd.b);
        CREATOR = new jid((byte) 27);
    }

    public x59(String str, byte[] bArr, ArrayList arrayList) {
        doe doeVar = doe.c;
        doe o = doe.o(bArr.length, bArr);
        f5f.h(str);
        try {
            this.a = b69.a(str);
            this.b = o;
            this.c = arrayList;
        } catch (a69 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof x59) {
            x59 x59Var = (x59) obj;
            ArrayList arrayList = x59Var.c;
            if (this.a.equals(x59Var.a) && d4f.a(this.b, x59Var.b)) {
                ArrayList arrayList2 = this.c;
                if (arrayList2 == null) {
                    if (arrayList == null) {
                        return true;
                    }
                    return false;
                } else if (arrayList != null && arrayList2.containsAll(arrayList) && arrayList.containsAll(arrayList2)) {
                    return true;
                } else {
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String b = q1e.b(this.b.p());
        return j10.k(gwb.l("PublicKeyCredentialDescriptor{\n type=", valueOf, ", \n id=", b, ", \n transports="), String.valueOf(this.c), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        this.a.getClass();
        i7f.l(parcel, 2, "public-key");
        i7f.c(parcel, 3, this.b.p());
        i7f.p(parcel, 4, this.c);
        i7f.s(parcel, r);
    }
}
