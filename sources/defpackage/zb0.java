package defpackage;

import java.util.Arrays;
public final class zb0 extends bi6 {
    public final long a;
    public final Integer b;
    public final x90 c;
    public final long d;
    public final byte[] e;
    public final String f;
    public final long g;
    public final cc0 h;
    public final qb0 i;

    public zb0(long j, Integer num, x90 x90Var, long j2, byte[] bArr, String str, long j3, cc0 cc0Var, qb0 qb0Var) {
        this.a = j;
        this.b = num;
        this.c = x90Var;
        this.d = j2;
        this.e = bArr;
        this.f = str;
        this.g = j3;
        this.h = cc0Var;
        this.i = qb0Var;
    }

    public final boolean equals(Object obj) {
        zb0 zb0Var;
        if (obj != this) {
            if (obj instanceof bi6) {
                bi6 bi6Var = (bi6) obj;
                zb0 zb0Var2 = (zb0) bi6Var;
                if (this.a == zb0Var2.a) {
                    Integer num = zb0Var2.b;
                    Integer num2 = this.b;
                    if (num2 == null) {
                        if (num != null) {
                            return false;
                        }
                    } else if (!num2.equals(num)) {
                        return false;
                    }
                    x90 x90Var = zb0Var2.c;
                    x90 x90Var2 = this.c;
                    if (x90Var2 == null) {
                        if (x90Var != null) {
                            return false;
                        }
                    } else if (!x90Var2.equals(x90Var)) {
                        return false;
                    }
                    if (this.d == zb0Var2.d) {
                        if (bi6Var instanceof zb0) {
                            zb0Var = (zb0) bi6Var;
                        } else {
                            zb0Var = zb0Var2;
                        }
                        if (Arrays.equals(this.e, zb0Var.e)) {
                            String str = zb0Var2.f;
                            String str2 = this.f;
                            if (str2 == null) {
                                if (str != null) {
                                    return false;
                                }
                            } else if (!str2.equals(str)) {
                                return false;
                            }
                            if (this.g == zb0Var2.g) {
                                cc0 cc0Var = zb0Var2.h;
                                cc0 cc0Var2 = this.h;
                                if (cc0Var2 == null) {
                                    if (cc0Var != null) {
                                        return false;
                                    }
                                } else if (!cc0Var2.equals(cc0Var)) {
                                    return false;
                                }
                                qb0 qb0Var = zb0Var2.i;
                                qb0 qb0Var2 = this.i;
                                if (qb0Var2 == null) {
                                    if (qb0Var == null) {
                                        return true;
                                    }
                                    return false;
                                } else if (qb0Var2.equals(qb0Var)) {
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
        x90 x90Var = this.c;
        if (x90Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = x90Var.hashCode();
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
        cc0 cc0Var = this.h;
        if (cc0Var == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = cc0Var.hashCode();
        }
        int i5 = (i4 ^ hashCode4) * 1000003;
        qb0 qb0Var = this.i;
        if (qb0Var != null) {
            i2 = qb0Var.hashCode();
        }
        return i5 ^ i2;
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.a + ", eventCode=" + this.b + ", complianceData=" + this.c + ", eventUptimeMs=" + this.d + ", sourceExtension=" + Arrays.toString(this.e) + ", sourceExtensionJsonProto3=" + this.f + ", timezoneOffsetSeconds=" + this.g + ", networkConnectionInfo=" + this.h + ", experimentIds=" + this.i + "}";
    }
}
