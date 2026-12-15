package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import java.util.Arrays;
import java.util.List;
public final class x2e extends c4 {
    public static final Parcelable.Creator<x2e> CREATOR = new m5e((byte) 14);
    public final int a;
    public final int b;
    public final String c;
    public final String d;
    public final int e;
    public final String f;
    public final x2e h;
    public final i7e n;

    static {
        Process.myUid();
        Process.myPid();
    }

    public x2e(int i, int i2, String str, String str2, String str3, int i3, List list, x2e x2eVar) {
        o7e o7eVar;
        o7e o7eVar2;
        i7e i7eVar;
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.f = str3;
        this.e = i3;
        a7e a7eVar = i7e.b;
        if (list instanceof v6e) {
            i7eVar = (i7e) ((v6e) list);
            if (i7eVar.k()) {
                Object[] array = i7eVar.toArray(v6e.a);
                int length = array.length;
                if (length == 0) {
                    o7eVar2 = o7e.e;
                    i7eVar = o7eVar2;
                } else {
                    o7eVar = new o7e(length, array);
                    i7eVar = o7eVar;
                }
            }
        } else {
            Object[] array2 = list.toArray();
            int length2 = array2.length;
            for (int i4 = 0; i4 < length2; i4++) {
                if (array2[i4] == null) {
                    bbd.f(ss9.j(i4, "at index "));
                    throw null;
                }
            }
            if (length2 == 0) {
                o7eVar2 = o7e.e;
                i7eVar = o7eVar2;
            } else {
                o7eVar = new o7e(length2, array2);
                i7eVar = o7eVar;
            }
        }
        this.n = i7eVar;
        this.h = x2eVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof x2e) {
            x2e x2eVar = (x2e) obj;
            if (this.a == x2eVar.a && this.b == x2eVar.b && this.e == x2eVar.e && this.c.equals(x2eVar.c) && khf.a(this.d, x2eVar.d) && khf.a(this.f, x2eVar.f) && khf.a(this.h, x2eVar.h) && this.n.equals(x2eVar.n)) {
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
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        q9f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        q9f.l(parcel, 3, this.c);
        q9f.l(parcel, 4, this.d);
        q9f.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        q9f.l(parcel, 6, this.f);
        q9f.k(parcel, 7, this.h, i);
        q9f.p(parcel, 8, this.n);
        q9f.s(parcel, r);
    }
}
