package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
public final class y89 extends c4 {
    public static final Parcelable.Creator<y89> CREATOR;
    public final c99 a;
    public final ste b;
    public final ArrayList c;

    static {
        s1e.y(2, u0e.a, u0e.b);
        CREATOR = new ynd((byte) 27);
    }

    public y89(String str, byte[] bArr, ArrayList arrayList) {
        ste steVar = ste.c;
        ste o = ste.o(bArr.length, bArr);
        raf.h(str);
        try {
            this.a = c99.a(str);
            this.b = o;
            this.c = arrayList;
        } catch (b99 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof y89) {
            y89 y89Var = (y89) obj;
            ArrayList arrayList = y89Var.c;
            if (this.a.equals(y89Var.a) && o9f.a(this.b, y89Var.b)) {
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
        String b = e7e.b(this.b.p());
        return o40.l(m0c.l("PublicKeyCredentialDescriptor{\n type=", valueOf, ", \n id=", b, ", \n transports="), String.valueOf(this.c), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        this.a.getClass();
        ucf.l(parcel, 2, "public-key");
        ucf.c(parcel, 3, this.b.p());
        ucf.p(parcel, 4, this.c);
        ucf.s(parcel, r);
    }
}
