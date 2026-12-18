package defpackage;
public final class w90 extends x33 {
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final ha0 k;
    public final ca0 l;
    public final z90 m;

    public w90(String str, String str2, int i, String str3, String str4, String str5, String str6, String str7, String str8, ha0 ha0Var, ca0 ca0Var, z90 z90Var) {
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = str7;
        this.j = str8;
        this.k = ha0Var;
        this.l = ca0Var;
        this.m = z90Var;
    }

    public final v90 a() {
        ?? obj = new Object();
        obj.a = this.b;
        obj.b = this.c;
        obj.c = this.d;
        obj.d = this.e;
        obj.e = this.f;
        obj.f = this.g;
        obj.g = this.h;
        obj.h = this.i;
        obj.i = this.j;
        obj.j = this.k;
        obj.k = this.l;
        obj.l = this.m;
        obj.m = (byte) 1;
        return obj;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof x33) {
                w90 w90Var = (w90) ((x33) obj);
                if (this.b.equals(w90Var.b) && this.c.equals(w90Var.c) && this.d == w90Var.d && this.e.equals(w90Var.e)) {
                    String str = w90Var.f;
                    String str2 = this.f;
                    if (str2 == null) {
                        if (str != null) {
                            return false;
                        }
                    } else if (!str2.equals(str)) {
                        return false;
                    }
                    String str3 = w90Var.g;
                    String str4 = this.g;
                    if (str4 == null) {
                        if (str3 != null) {
                            return false;
                        }
                    } else if (!str4.equals(str3)) {
                        return false;
                    }
                    String str5 = w90Var.h;
                    String str6 = this.h;
                    if (str6 == null) {
                        if (str5 != null) {
                            return false;
                        }
                    } else if (!str6.equals(str5)) {
                        return false;
                    }
                    if (this.i.equals(w90Var.i) && this.j.equals(w90Var.j)) {
                        ha0 ha0Var = w90Var.k;
                        ha0 ha0Var2 = this.k;
                        if (ha0Var2 == null) {
                            if (ha0Var != null) {
                                return false;
                            }
                        } else if (!ha0Var2.equals(ha0Var)) {
                            return false;
                        }
                        ca0 ca0Var = w90Var.l;
                        ca0 ca0Var2 = this.l;
                        if (ca0Var2 == null) {
                            if (ca0Var != null) {
                                return false;
                            }
                        } else if (!ca0Var2.equals(ca0Var)) {
                            return false;
                        }
                        z90 z90Var = w90Var.m;
                        z90 z90Var2 = this.m;
                        if (z90Var2 == null) {
                            if (z90Var == null) {
                                return true;
                            }
                            return false;
                        } else if (z90Var2.equals(z90Var)) {
                            return true;
                        } else {
                            return false;
                        }
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6 = (((((((this.b.hashCode() ^ 1000003) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d) * 1000003) ^ this.e.hashCode()) * 1000003;
        int i = 0;
        String str = this.f;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i2 = (hashCode6 ^ hashCode) * 1000003;
        String str2 = this.g;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i3 = (i2 ^ hashCode2) * 1000003;
        String str3 = this.h;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int hashCode7 = (((((i3 ^ hashCode3) * 1000003) ^ this.i.hashCode()) * 1000003) ^ this.j.hashCode()) * 1000003;
        ha0 ha0Var = this.k;
        if (ha0Var == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = ha0Var.hashCode();
        }
        int i4 = (hashCode7 ^ hashCode4) * 1000003;
        ca0 ca0Var = this.l;
        if (ca0Var == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = ca0Var.hashCode();
        }
        int i5 = (i4 ^ hashCode5) * 1000003;
        z90 z90Var = this.m;
        if (z90Var != null) {
            i = z90Var.hashCode();
        }
        return i5 ^ i;
    }

    public final String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.b + ", gmpAppId=" + this.c + ", platform=" + this.d + ", installationUuid=" + this.e + ", firebaseInstallationId=" + this.f + ", firebaseAuthenticationToken=" + this.g + ", appQualitySessionId=" + this.h + ", buildVersion=" + this.i + ", displayVersion=" + this.j + ", session=" + this.k + ", ndkPayload=" + this.l + ", appExitInfo=" + this.m + "}";
    }
}
