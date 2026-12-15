package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class x7f extends c4 {
    public static final Parcelable.Creator<x7f> CREATOR = new jxe((byte) 26);
    public final String a;
    public final jsf b;
    public final int c;
    public final byte[] d;

    static {
        ArrayList arrayList = new ArrayList();
        off[] offVarArr = (off[]) arrayList.toArray(new off[arrayList.size()]);
    }

    public x7f(java.lang.String r8, defpackage.jsf r9, int r10, byte[] r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x7f.<init>(java.lang.String, jsf, int, byte[]):void");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.l(parcel, 1, this.a);
        o9f.k(parcel, 3, this.b, i);
        o9f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        o9f.c(parcel, 5, this.d);
        o9f.s(parcel, r);
    }
}
