package defpackage;

import android.net.Uri;
import android.os.Bundle;
import j$.util.Objects;
public final class z57 {
    public static final z57 d = new z57(new z63((byte) 22, false));
    public static final String e;
    public static final String f;
    public static final String g;
    public final Uri a;
    public final String b;
    public final Bundle c;

    static {
        String str = swc.a;
        e = "0";
        f = "1";
        g = "2";
    }

    public z57(z63 z63Var) {
        this.a = (Uri) z63Var.b;
        this.b = (String) z63Var.c;
        this.c = (Bundle) z63Var.d;
    }

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z57)) {
            return false;
        }
        z57 z57Var = (z57) obj;
        if (Objects.equals(this.a, z57Var.a) && Objects.equals(this.b, z57Var.b)) {
            if (this.c == null) {
                z = true;
            } else {
                z = false;
            }
            if (z57Var.c == null) {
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
