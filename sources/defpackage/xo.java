package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
public final class xo extends c4 {
    public static final Parcelable.Creator<xo> CREATOR = new eed((byte) 6);
    public final ArrayList a;
    public final boolean b;
    public final String c;
    public final String d;

    public xo(ArrayList arrayList, boolean z, String str, String str2) {
        r4f.h(arrayList);
        this.a = arrayList;
        this.b = z;
        this.c = str;
        this.d = str2;
    }

    public static xo b(List list, boolean z) {
        TreeSet treeSet = new TreeSet(bz6.h);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Collections.addAll(treeSet, ((l08) it.next()).a());
        }
        return new xo(new ArrayList(treeSet), z, null, null);
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof xo)) {
            xo xoVar = (xo) obj;
            if (this.b == xoVar.b && o3f.a(this.a, xoVar.a) && o3f.a(this.c, xoVar.c) && o3f.a(this.d, xoVar.d)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.b), this.a, this.c, this.d});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.p(parcel, 1, this.a);
        u6f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        u6f.l(parcel, 3, this.c);
        u6f.l(parcel, 4, this.d);
        u6f.s(parcel, r);
    }
}
