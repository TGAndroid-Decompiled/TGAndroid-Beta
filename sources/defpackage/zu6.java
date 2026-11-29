package defpackage;

import android.net.Uri;
import android.os.Bundle;
import j$.util.Objects;
public final class zu6 {
    public static final zu6 d = new zu6(new wn3((byte) 17, false));
    public static final String e;
    public static final String f;
    public static final String g;
    public final Uri a;
    public final String b;
    public final Bundle c;

    static {
        String str = ifc.a;
        e = "0";
        f = "1";
        g = "2";
    }

    public zu6(wn3 wn3Var) {
        this.a = (Uri) wn3Var.b;
        this.b = (String) wn3Var.c;
        this.c = (Bundle) wn3Var.d;
    }

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zu6)) {
            return false;
        }
        zu6 zu6Var = (zu6) obj;
        if (Objects.equals(this.a, zu6Var.a) && Objects.equals(this.b, zu6Var.b)) {
            if (this.c == null) {
                z = true;
            } else {
                z = false;
            }
            if (zu6Var.c == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z == z2) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int i = 0;
        Uri uri = this.a;
        if (uri == null) {
            hashCode = 0;
        } else {
            hashCode = uri.hashCode();
        }
        int i2 = hashCode * 31;
        String str = this.b;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int i3 = (i2 + hashCode2) * 31;
        if (this.c != null) {
            i = 1;
        }
        return i3 + i;
    }
}
