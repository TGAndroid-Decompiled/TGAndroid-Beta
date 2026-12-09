package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import java.util.Arrays;
import java.util.List;
public final class x0e extends c4 {
    public static final Parcelable.Creator<x0e> CREATOR = new n3e((byte) 14);
    public final int a;
    public final int b;
    public final String c;
    public final String d;
    public final int e;
    public final String f;
    public final x0e h;
    public final j5e n;

    static {
        Process.myUid();
        Process.myPid();
    }

    public x0e(int i, int i2, String str, String str2, String str3, int i3, List list, x0e x0eVar) {
        p5e p5eVar;
        p5e p5eVar2;
        j5e j5eVar;
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.f = str3;
        this.e = i3;
        b5e b5eVar = j5e.b;
        if (list instanceof w4e) {
            j5eVar = (j5e) ((w4e) list);
            if (j5eVar.k()) {
                Object[] array = j5eVar.toArray(w4e.a);
                int length = array.length;
                if (length == 0) {
                    p5eVar2 = p5e.e;
                    j5eVar = p5eVar2;
                } else {
                    p5eVar = new p5e(length, array);
                    j5eVar = p5eVar;
                }
            }
        } else {
            Object[] array2 = list.toArray();
            int length2 = array2.length;
            for (int i4 = 0; i4 < length2; i4++) {
                if (array2[i4] == null) {
                    c9d.i(op9.k(i4, "at index "));
                    throw null;
                }
            }
            if (length2 == 0) {
                p5eVar2 = p5e.e;
                j5eVar = p5eVar2;
            } else {
                p5eVar = new p5e(length2, array2);
                j5eVar = p5eVar;
            }
        }
        this.n = j5eVar;
        this.h = x0eVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof x0e) {
            x0e x0eVar = (x0e) obj;
            if (this.a == x0eVar.a && this.b == x0eVar.b && this.e == x0eVar.e && this.c.equals(x0eVar.c) && lff.a(this.d, x0eVar.d) && lff.a(this.f, x0eVar.f) && lff.a(this.h, x0eVar.h) && this.n.equals(x0eVar.n)) {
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
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        r7f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        r7f.l(parcel, 3, this.c);
        r7f.l(parcel, 4, this.d);
        r7f.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        r7f.l(parcel, 6, this.f);
        r7f.k(parcel, 7, this.h, i);
        r7f.p(parcel, 8, this.n);
        r7f.s(parcel, r);
    }
}
