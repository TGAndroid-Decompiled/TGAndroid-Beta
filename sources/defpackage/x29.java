package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class x29 extends e4 {
    public static final Parcelable.Creator<x29> CREATOR = new pig((byte) 29);
    public final String a;
    public final String b;
    public final String c;

    public x29(String str, String str2, String str3) {
        z6i.h(str);
        this.a = str;
        z6i.h(str2);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof x29)) {
            return false;
        }
        x29 x29Var = (x29) obj;
        if (!t5i.a(this.a, x29Var.a) || !t5i.a(this.b, x29Var.b) || !t5i.a(this.c, x29Var.c)) {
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
        return c50.k(sb, this.c, "'}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 2, this.a);
        o8i.l(parcel, 3, this.b);
        o8i.l(parcel, 4, this.c);
        o8i.s(parcel, r);
    }
}
