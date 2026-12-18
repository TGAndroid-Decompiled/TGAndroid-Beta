package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class yd9 extends c4 {
    public static final Parcelable.Creator<yd9> CREATOR = new evd((byte) 29);
    public final String a;
    public final String b;
    public final String c;

    public yd9(String str, String str2, String str3) {
        mif.h(str);
        this.a = str;
        mif.h(str2);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof yd9)) {
            return false;
        }
        yd9 yd9Var = (yd9) obj;
        if (!ghf.a(this.a, yd9Var.a) || !ghf.a(this.b, yd9Var.b) || !ghf.a(this.c, yd9Var.c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PublicKeyCredentialRpEntity{\n id='");
        sb.append(this.a);
        sb.append("', \n name='");
        sb.append(this.b);
        sb.append("', \n icon='");
        return y40.k(sb, this.c, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 2, this.a);
        hkf.l(parcel, 3, this.b);
        hkf.l(parcel, 4, this.c);
        hkf.s(parcel, r);
    }
}
