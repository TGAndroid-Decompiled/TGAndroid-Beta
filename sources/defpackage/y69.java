package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
public final class y69 extends c4 {
    public static final Parcelable.Creator<y69> CREATOR;
    public final c79 a;
    public final wpe b;
    public final ArrayList c;

    static {
        uxd.y(2, hzd.a, hzd.b);
        CREATOR = new dkd((byte) 27);
    }

    public y69(String str, byte[] bArr, ArrayList arrayList) {
        wpe wpeVar = wpe.c;
        wpe o = wpe.o(bArr.length, bArr);
        z6f.h(str);
        try {
            this.a = c79.a(str);
            this.b = o;
            this.c = arrayList;
        } catch (b79 e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof y69) {
            y69 y69Var = (y69) obj;
            ArrayList arrayList = y69Var.c;
            if (this.a.equals(y69Var.a) && x5f.a(this.b, y69Var.b)) {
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
        String b = i3e.b(this.b.p());
        return o40.l(c4c.l("PublicKeyCredentialDescriptor{\n type=", valueOf, ", \n id=", b, ", \n transports="), String.valueOf(this.c), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        this.a.getClass();
        c9f.l(parcel, 2, "public-key");
        c9f.c(parcel, 3, this.b.p());
        c9f.p(parcel, 4, this.c);
        c9f.s(parcel, r);
    }
}
