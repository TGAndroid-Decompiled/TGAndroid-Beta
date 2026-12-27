package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class z3h extends c4 {
    public static final Parcelable.Creator<z3h> CREATOR = new ltg((byte) 26);
    public final String a;
    public final joh b;
    public final int c;
    public final byte[] d;

    static {
        ArrayList arrayList = new ArrayList();
        pbh[] pbhVarArr = (pbh[]) arrayList.toArray(new pbh[arrayList.size()]);
    }

    public z3h(java.lang.String r8, defpackage.joh r9, int r10, byte[] r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z3h.<init>(java.lang.String, joh, int, byte[]):void");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 1, this.a);
        g6h.k(parcel, 3, this.b, i);
        g6h.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        g6h.c(parcel, 5, this.d);
        g6h.s(parcel, r);
    }
}
