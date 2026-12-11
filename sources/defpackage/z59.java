package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class z59 extends c4 {
    public static final Parcelable.Creator<z59> CREATOR = new jid((byte) 29);
    public final String a;
    public final String b;
    public final String c;

    public z59(String str, String str2, String str3) {
        f5f.h(str);
        this.a = str;
        f5f.h(str2);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof z59)) {
            return false;
        }
        z59 z59Var = (z59) obj;
        if (!d4f.a(this.a, z59Var.a) || !d4f.a(this.b, z59Var.b) || !d4f.a(this.c, z59Var.c)) {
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
        return j10.k(sb, this.c, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.l(parcel, 2, this.a);
        i7f.l(parcel, 3, this.b);
        i7f.l(parcel, 4, this.c);
        i7f.s(parcel, r);
    }
}
