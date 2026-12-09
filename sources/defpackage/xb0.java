package defpackage;
public final class xb0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final byte e;
    public final jj2 f;

    public xb0(String str, String str2, String str3, String str4, int i, jj2 jj2Var) {
        if (str != null) {
            this.a = str;
            if (str2 != null) {
                this.b = str2;
                if (str3 != null) {
                    this.c = str3;
                    if (str4 != null) {
                        this.d = str4;
                        this.e = i;
                        this.f = jj2Var;
                        return;
                    }
                    c9d.i("Null installUuid");
                    throw null;
                }
                c9d.i("Null versionName");
                throw null;
            }
            c9d.i("Null versionCode");
            throw null;
        }
        c9d.i("Null appIdentifier");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof xb0) {
            xb0 xb0Var = (xb0) obj;
            if (this.a.equals(xb0Var.a) && this.b.equals(xb0Var.b) && this.c.equals(xb0Var.c) && this.d.equals(xb0Var.d) && this.e == xb0Var.e && this.f == xb0Var.f) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e) * 1000003) ^ this.f.hashCode();
    }

    public final String toString() {
        return "AppData{appIdentifier=" + this.a + ", versionCode=" + this.b + ", versionName=" + this.c + ", installUuid=" + this.d + ", deliveryMechanism=" + ((int) this.e) + ", developmentPlatformProvider=" + this.f + "}";
    }
}
