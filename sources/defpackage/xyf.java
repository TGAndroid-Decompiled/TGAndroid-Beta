package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Locale;
public final class xyf extends c4 {
    public static final Parcelable.Creator<xyf> CREATOR = new f7g((byte) 9);
    public final int a;
    public final Uri b;
    public final int c;
    public final int d;

    public xyf(org.json.JSONObject r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xyf.<init>(org.json.JSONObject):void");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof xyf)) {
            xyf xyfVar = (xyf) obj;
            if (kxh.a(this.b, xyfVar.b) && this.c == xyfVar.c && this.d == xyfVar.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.b, Integer.valueOf(this.c), Integer.valueOf(this.d)});
    }

    public final String toString() {
        Locale locale = Locale.US;
        String uri = this.b.toString();
        StringBuilder p = eu2.p("Image ", this.c, "x", this.d, " ");
        p.append(uri);
        return p.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        n0i.k(parcel, 2, this.b, i);
        n0i.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        n0i.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        n0i.s(parcel, r);
    }

    public xyf(Uri uri, int i, int i2) {
        this(1, uri, i, i2);
        if (uri == null) {
            ej6.j("url cannot be null");
            throw null;
        } else if (i < 0 || i2 < 0) {
            ej6.j("width and height must not be negative");
            throw null;
        }
    }

    public xyf(int i, Uri uri, int i2, int i3) {
        this.a = i;
        this.b = uri;
        this.c = i2;
        this.d = i3;
    }
}
