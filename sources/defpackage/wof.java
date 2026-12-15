package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class wof extends c4 {
    public static final Parcelable.Creator<wof> CREATOR = new sff((byte) 18);
    public final int a;
    public final ArrayList b;
    public final p1f c;

    public wof(int i, ArrayList arrayList, p1f p1fVar) {
        this.a = i;
        this.b = arrayList;
        this.c = p1fVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        m9f.p(parcel, 2, this.b);
        m9f.k(parcel, 3, this.c, i);
        m9f.s(parcel, r);
    }
}
