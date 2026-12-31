package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class wp extends e4 {
    public static final Parcelable.Creator<wp> CREATOR = m41.b;
    public static final wp d;
    public final jq2 a;
    public final boolean b;
    public boolean c;

    static {
        wp wpVar = new wp(null, false);
        wpVar.c = false;
        d = wpVar;
    }

    public wp(jq2 jq2Var, boolean z) {
        this.a = jq2Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof wp) {
            wp wpVar = (wp) obj;
            if (t5i.a(this.a, wpVar.a) && this.c == wpVar.c && this.b == wpVar.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Boolean.valueOf(this.c), Boolean.valueOf(this.b)});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        return zo6.q("ApiMetadata(complianceOptions=", valueOf, ")", new StringBuilder(valueOf.length() + 31));
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        if (this.c) {
            parcel.setDataPosition(parcel.dataPosition() - 4);
            parcel.setDataSize(parcel.dataSize() - 4);
            return;
        }
        parcel.writeInt(-204102970);
        int r = o8i.r(parcel, 20293);
        o8i.k(parcel, 1, this.a, i);
        o8i.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        o8i.s(parcel, r);
    }
}
