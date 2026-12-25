package defpackage;

import java.util.Arrays;
public final class wc0 extends ir6 {
    public final long a;
    public final Integer b;
    public final ua0 c;
    public final long d;
    public final byte[] e;
    public final String f;
    public final long g;
    public final zc0 h;
    public final nc0 i;

    public wc0(long j, Integer num, ua0 ua0Var, long j2, byte[] bArr, String str, long j3, zc0 zc0Var, nc0 nc0Var) {
        this.a = j;
        this.b = num;
        this.c = ua0Var;
        this.d = j2;
        this.e = bArr;
        this.f = str;
        this.g = j3;
        this.h = zc0Var;
        this.i = nc0Var;
    }

    public final boolean equals(Object obj) {
        wc0 wc0Var;
        if (obj != this) {
            if (obj instanceof ir6) {
                ir6 ir6Var = (ir6) obj;
                wc0 wc0Var2 = (wc0) ir6Var;
                if (this.a == wc0Var2.a) {
                    Integer num = wc0Var2.b;
                    Integer num2 = this.b;
                    if (num2 == null) {
                        if (num != null) {
                            return false;
                        }
                    } else if (!num2.equals(num)) {
                        return false;
                    }
                    ua0 ua0Var = wc0Var2.c;
                    ua0 ua0Var2 = this.c;
                    if (ua0Var2 == null) {
                        if (ua0Var != null) {
                            return false;
                        }
                    } else if (!ua0Var2.equals(ua0Var)) {
                        return false;
                    }
                    if (this.d == wc0Var2.d) {
                        if (ir6Var instanceof wc0) {
                            wc0Var = (wc0) ir6Var;
                        } else {
                            wc0Var = wc0Var2;
                        }
                        if (Arrays.equals(this.e, wc0Var.e)) {
                            String str = wc0Var2.f;
                            String str2 = this.f;
                            if (str2 == null) {
                                if (str != null) {
                                    return false;
                                }
                            } else if (!str2.equals(str)) {
                                return false;
                            }
                            if (this.g == wc0Var2.g) {
                                zc0 zc0Var = wc0Var2.h;
                                zc0 zc0Var2 = this.h;
                                if (zc0Var2 == null) {
                                    if (zc0Var != null) {
                                        return false;
                                    }
                                } else if (!zc0Var2.equals(zc0Var)) {
                                    return false;
                                }
                                nc0 nc0Var = wc0Var2.i;
                                nc0 nc0Var2 = this.i;
                                if (nc0Var2 == null) {
                                    if (nc0Var == null) {
                                        return true;
                                    }
                                    return false;
                                } else if (nc0Var2.equals(nc0Var)) {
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
        long j = this.a;
        int i = (((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003;
        int i2 = 0;
        Integer num = this.b;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int i3 = (i ^ hashCode) * 1000003;
        ua0 ua0Var = this.c;
        if (ua0Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = ua0Var.hashCode();
        }
        long j2 = this.d;
        int hashCode5 = (((((i3 ^ hashCode2) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ Arrays.hashCode(this.e)) * 1000003;
        String str = this.f;
        if (str == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str.hashCode();
        }
        long j3 = this.g;
        int i4 = (((hashCode5 ^ hashCode3) * 1000003) ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003;
        zc0 zc0Var = this.h;
        if (zc0Var == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = zc0Var.hashCode();
        }
        int i5 = (i4 ^ hashCode4) * 1000003;
        nc0 nc0Var = this.i;
        if (nc0Var != null) {
            i2 = nc0Var.hashCode();
        }
        return i5 ^ i2;
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.a + ", eventCode=" + this.b + ", complianceData=" + this.c + ", eventUptimeMs=" + this.d + ", sourceExtension=" + Arrays.toString(this.e) + ", sourceExtensionJsonProto3=" + this.f + ", timezoneOffsetSeconds=" + this.g + ", networkConnectionInfo=" + this.h + ", experimentIds=" + this.i + "}";
    }
}
