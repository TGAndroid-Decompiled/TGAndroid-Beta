package defpackage;
public final class z80 extends y13 {
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final k90 k;
    public final f90 l;
    public final c90 m;

    public z80(String str, String str2, int i, String str3, String str4, String str5, String str6, String str7, String str8, k90 k90Var, f90 f90Var, c90 c90Var) {
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = str7;
        this.j = str8;
        this.k = k90Var;
        this.l = f90Var;
        this.m = c90Var;
    }

    public final y80 a() {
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
            if (obj instanceof y13) {
                z80 z80Var = (z80) ((y13) obj);
                if (this.b.equals(z80Var.b) && this.c.equals(z80Var.c) && this.d == z80Var.d && this.e.equals(z80Var.e)) {
                    String str = z80Var.f;
                    String str2 = this.f;
                    if (str2 == null) {
                        if (str != null) {
                            return false;
                        }
                    } else if (!str2.equals(str)) {
                        return false;
                    }
                    String str3 = z80Var.g;
                    String str4 = this.g;
                    if (str4 == null) {
                        if (str3 != null) {
                            return false;
                        }
                    } else if (!str4.equals(str3)) {
                        return false;
                    }
                    String str5 = z80Var.h;
                    String str6 = this.h;
                    if (str6 == null) {
                        if (str5 != null) {
                            return false;
                        }
                    } else if (!str6.equals(str5)) {
                        return false;
                    }
                    if (this.i.equals(z80Var.i) && this.j.equals(z80Var.j)) {
                        k90 k90Var = z80Var.k;
                        k90 k90Var2 = this.k;
                        if (k90Var2 == null) {
                            if (k90Var != null) {
                                return false;
                            }
                        } else if (!k90Var2.equals(k90Var)) {
                            return false;
                        }
                        f90 f90Var = z80Var.l;
                        f90 f90Var2 = this.l;
                        if (f90Var2 == null) {
                            if (f90Var != null) {
                                return false;
                            }
                        } else if (!f90Var2.equals(f90Var)) {
                            return false;
                        }
                        c90 c90Var = z80Var.m;
                        c90 c90Var2 = this.m;
                        if (c90Var2 == null) {
                            if (c90Var == null) {
                                return true;
                            }
                            return false;
                        } else if (c90Var2.equals(c90Var)) {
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
        k90 k90Var = this.k;
        if (k90Var == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = k90Var.hashCode();
        }
        int i4 = (hashCode7 ^ hashCode4) * 1000003;
        f90 f90Var = this.l;
        if (f90Var == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = f90Var.hashCode();
        }
        int i5 = (i4 ^ hashCode5) * 1000003;
        c90 c90Var = this.m;
        if (c90Var != null) {
            i = c90Var.hashCode();
        }
        return i5 ^ i;
    }

    public final String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.b + ", gmpAppId=" + this.c + ", platform=" + this.d + ", installationUuid=" + this.e + ", firebaseInstallationId=" + this.f + ", firebaseAuthenticationToken=" + this.g + ", appQualitySessionId=" + this.h + ", buildVersion=" + this.i + ", displayVersion=" + this.j + ", session=" + this.k + ", ndkPayload=" + this.l + ", appExitInfo=" + this.m + "}";
    }
}
