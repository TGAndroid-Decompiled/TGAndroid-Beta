package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import java.util.Arrays;
import java.util.List;
public final class zyf extends c4 {
    public static final Parcelable.Creator<zyf> CREATOR = new n1g((byte) 14);
    public final int a;
    public final int b;
    public final String c;
    public final String d;
    public final int e;
    public final String f;
    public final zyf h;
    public final j3g n;

    static {
        Process.myUid();
        Process.myPid();
    }

    public zyf(int i, int i2, String str, String str2, String str3, int i3, List list, zyf zyfVar) {
        p3g p3gVar;
        p3g p3gVar2;
        j3g j3gVar;
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.f = str3;
        this.e = i3;
        b3g b3gVar = j3g.b;
        if (list instanceof w2g) {
            j3gVar = (j3g) ((w2g) list);
            if (j3gVar.k()) {
                Object[] array = j3gVar.toArray(w2g.a);
                int length = array.length;
                if (length == 0) {
                    p3gVar2 = p3g.e;
                    j3gVar = p3gVar2;
                } else {
                    p3gVar = new p3g(length, array);
                    j3gVar = p3gVar;
                }
            }
        } else {
            Object[] array2 = list.toArray();
            int length2 = array2.length;
            for (int i4 = 0; i4 < length2; i4++) {
                if (array2[i4] == null) {
                    yaf.i(ayb.i(i4, "at index "));
                    throw null;
                }
            }
            if (length2 == 0) {
                p3gVar2 = p3g.e;
                j3gVar = p3gVar2;
            } else {
                p3gVar = new p3g(length2, array2);
                j3gVar = p3gVar;
            }
        }
        this.n = j3gVar;
        this.h = zyfVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zyf) {
            zyf zyfVar = (zyf) obj;
            if (this.a == zyfVar.a && this.b == zyfVar.b && this.e == zyfVar.e && this.c.equals(zyfVar.c) && xdh.a(this.d, zyfVar.d) && xdh.a(this.f, zyfVar.f) && xdh.a(this.h, zyfVar.h) && this.n.equals(zyfVar.n)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), this.c, this.d, this.f});
    }

    public final String toString() {
        String str = this.c;
        int length = str.length() + 18;
        String str2 = this.d;
        if (str2 != null) {
            length += str2.length();
        }
        StringBuilder sb = new StringBuilder(length);
        sb.append(this.a);
        sb.append("/");
        sb.append(str);
        if (str2 != null) {
            sb.append("[");
            if (str2.startsWith(str)) {
                sb.append((CharSequence) str2, str.length(), str2.length());
            } else {
                sb.append(str2);
            }
            sb.append("]");
        }
        String str3 = this.f;
        if (str3 != null) {
            sb.append("/");
            sb.append(Integer.toHexString(str3.hashCode()));
        }
        return sb.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        g6h.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        g6h.l(parcel, 3, this.c);
        g6h.l(parcel, 4, this.d);
        g6h.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        g6h.l(parcel, 6, this.f);
        g6h.k(parcel, 7, this.h, i);
        g6h.p(parcel, 8, this.n);
        g6h.s(parcel, r);
    }
}
