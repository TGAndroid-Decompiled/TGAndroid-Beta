package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class vze extends c4 {
    public static final Parcelable.Creator<vze> CREATOR = new mce((byte) 4);
    public final String a;
    public final int b;
    public final int c;

    public vze(String str, int i, int i2) {
        this.a = str;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        String str;
        String str2;
        if (this == obj) {
            return true;
        }
        if (obj != null && vze.class == obj.getClass()) {
            vze vzeVar = (vze) obj;
            if (this.b == vzeVar.b && this.c == vzeVar.c && ((str2 = this.a) == (str = vzeVar.a) || (str2 != null && str2.equals(str)))) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Integer.valueOf(this.b), Integer.valueOf(this.c)});
    }

    public final String toString() {
        Locale locale = Locale.US;
        return k10.k(lu2.o("WebIconParcelable{", this.b, "x", this.c, " - "), this.a, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.l(parcel, 1, this.a);
        r7f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        r7f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        r7f.s(parcel, r);
    }
}
