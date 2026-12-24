package defpackage;
public final class wa0 extends a53 {
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final hb0 k;
    public final cb0 l;
    public final za0 m;

    public wa0(String str, String str2, int i, String str3, String str4, String str5, String str6, String str7, String str8, hb0 hb0Var, cb0 cb0Var, za0 za0Var) {
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = str7;
        this.j = str8;
        this.k = hb0Var;
        this.l = cb0Var;
        this.m = za0Var;
    }

    public final va0 a() {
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
            if (obj instanceof a53) {
                wa0 wa0Var = (wa0) ((a53) obj);
                if (this.b.equals(wa0Var.b) && this.c.equals(wa0Var.c) && this.d == wa0Var.d && this.e.equals(wa0Var.e)) {
                    String str = wa0Var.f;
                    String str2 = this.f;
                    if (str2 == null) {
                        if (str != null) {
                            return false;
                        }
                    } else if (!str2.equals(str)) {
                        return false;
                    }
                    String str3 = wa0Var.g;
                    String str4 = this.g;
                    if (str4 == null) {
                        if (str3 != null) {
                            return false;
                        }
                    } else if (!str4.equals(str3)) {
                        return false;
                    }
                    String str5 = wa0Var.h;
                    String str6 = this.h;
                    if (str6 == null) {
                        if (str5 != null) {
                            return false;
                        }
                    } else if (!str6.equals(str5)) {
                        return false;
                    }
                    if (this.i.equals(wa0Var.i) && this.j.equals(wa0Var.j)) {
                        hb0 hb0Var = wa0Var.k;
                        hb0 hb0Var2 = this.k;
                        if (hb0Var2 == null) {
                            if (hb0Var != null) {
                                return false;
                            }
                        } else if (!hb0Var2.equals(hb0Var)) {
                            return false;
                        }
                        cb0 cb0Var = wa0Var.l;
                        cb0 cb0Var2 = this.l;
                        if (cb0Var2 == null) {
                            if (cb0Var != null) {
                                return false;
                            }
                        } else if (!cb0Var2.equals(cb0Var)) {
                            return false;
                        }
                        za0 za0Var = wa0Var.m;
                        za0 za0Var2 = this.m;
                        if (za0Var2 == null) {
                            if (za0Var == null) {
                                return true;
                            }
                            return false;
                        } else if (za0Var2.equals(za0Var)) {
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
        hb0 hb0Var = this.k;
        if (hb0Var == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = hb0Var.hashCode();
        }
        int i4 = (hashCode7 ^ hashCode4) * 1000003;
        cb0 cb0Var = this.l;
        if (cb0Var == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = cb0Var.hashCode();
        }
        int i5 = (i4 ^ hashCode5) * 1000003;
        za0 za0Var = this.m;
        if (za0Var != null) {
            i = za0Var.hashCode();
        }
        return i5 ^ i;
    }

    public final String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.b + ", gmpAppId=" + this.c + ", platform=" + this.d + ", installationUuid=" + this.e + ", firebaseInstallationId=" + this.f + ", firebaseAuthenticationToken=" + this.g + ", appQualitySessionId=" + this.h + ", buildVersion=" + this.i + ", displayVersion=" + this.j + ", session=" + this.k + ", ndkPayload=" + this.l + ", appExitInfo=" + this.m + "}";
    }
}
