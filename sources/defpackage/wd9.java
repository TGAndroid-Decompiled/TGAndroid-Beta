package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
public final class wd9 extends c4 {
    public static final Parcelable.Creator<wd9> CREATOR;
    public final ae9 a;
    public final q0f b;
    public final ArrayList c;

    static {
        o8e.y(2, hae.a, hae.b);
        CREATOR = new evd((byte) 27);
    }

    public wd9(String str, byte[] bArr, ArrayList arrayList) {
        q0f q0fVar = q0f.c;
        q0f o = q0f.o(bArr.length, bArr);
        mif.h(str);
        try {
            this.a = ae9.a(str);
            this.b = o;
            this.c = arrayList;
        } catch (zd9 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof wd9) {
            wd9 wd9Var = (wd9) obj;
            ArrayList arrayList = wd9Var.c;
            if (this.a.equals(wd9Var.a) && ghf.a(this.b, wd9Var.b)) {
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
        String b = oee.b(this.b.p());
        return y40.k(cyb.j("PublicKeyCredentialDescriptor{\n type=", valueOf, ", \n id=", b, ", \n transports="), String.valueOf(this.c), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        this.a.getClass();
        hkf.l(parcel, 2, "public-key");
        hkf.c(parcel, 3, this.b.p());
        hkf.p(parcel, 4, this.c);
        hkf.s(parcel, r);
    }
}
