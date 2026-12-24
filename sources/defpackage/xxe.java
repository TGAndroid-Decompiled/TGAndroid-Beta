package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class xxe extends c4 {
    public static final Parcelable.Creator<xxe> CREATOR = new gre((byte) 5);
    public final int a;
    public final String b;
    public final byte[] c;
    public final String d;

    public xxe(int i, String str, String str2, byte[] bArr) {
        this.a = i;
        this.b = str;
        this.c = bArr;
        this.d = str2;
    }

    public final String toString() {
        Object valueOf;
        byte[] bArr = this.c;
        if (bArr == null) {
            valueOf = "null";
        } else {
            valueOf = Integer.valueOf(bArr.length);
        }
        String obj = valueOf.toString();
        StringBuilder sb = new StringBuilder("MessageEventParcelable[");
        sb.append(this.a);
        sb.append(",");
        sb.append(this.b);
        sb.append(", size=");
        return y50.k(sb, obj, "]");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        umf.l(parcel, 3, this.b);
        umf.c(parcel, 4, this.c);
        umf.l(parcel, 5, this.d);
        umf.s(parcel, r);
    }
}
