package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class z7f extends c4 {
    public static final Parcelable.Creator<z7f> CREATOR = new lxe((byte) 26);
    public final String a;
    public final lsf b;
    public final int c;
    public final byte[] d;

    static {
        ArrayList arrayList = new ArrayList();
        qff[] qffVarArr = (qff[]) arrayList.toArray(new qff[arrayList.size()]);
    }

    public z7f(java.lang.String r8, defpackage.lsf r9, int r10, byte[] r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z7f.<init>(java.lang.String, lsf, int, byte[]):void");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.l(parcel, 1, this.a);
        q9f.k(parcel, 3, this.b, i);
        q9f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        q9f.c(parcel, 5, this.d);
        q9f.s(parcel, r);
    }
}
