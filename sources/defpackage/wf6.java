package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.DesugarCollections;
import java.util.ArrayList;
public final class wf6 extends c4 {
    public static final Parcelable.Creator<wf6> CREATOR = new cpf((byte) 15);
    public final ArrayList a;
    public final boolean b;
    public final boolean c;

    public wf6(ArrayList arrayList, boolean z, boolean z2) {
        this.a = arrayList;
        this.b = z;
        this.c = z2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.p(parcel, 1, DesugarCollections.unmodifiableList(this.a));
        u2f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        u2f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        u2f.s(parcel, r);
    }
}
