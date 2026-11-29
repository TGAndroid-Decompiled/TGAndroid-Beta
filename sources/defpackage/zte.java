package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class zte extends c4 {
    public static final Parcelable.Creator<zte> CREATOR = new q6e((byte) 4);
    public final String a;
    public final int b;
    public final int c;

    public zte(String str, int i, int i2) {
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
        if (obj != null && zte.class == obj.getClass()) {
            zte zteVar = (zte) obj;
            if (this.b == zteVar.b && this.c == zteVar.c && ((str2 = this.a) == (str = zteVar.a) || (str2 != null && str2.equals(str)))) {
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
        return b10.k(ht2.p("WebIconParcelable{", this.b, "x", this.c, " - "), this.a, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.l(parcel, 1, this.a);
        m1f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        m1f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        m1f.s(parcel, r);
    }
}
