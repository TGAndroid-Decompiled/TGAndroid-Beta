package defpackage;

import java.util.Arrays;
public final class wb0 extends cq6 {
    public final long a;
    public final Integer b;
    public final u90 c;
    public final long d;
    public final byte[] e;
    public final String f;
    public final long g;
    public final zb0 h;
    public final nb0 i;

    public wb0(long j, Integer num, u90 u90Var, long j2, byte[] bArr, String str, long j3, zb0 zb0Var, nb0 nb0Var) {
        this.a = j;
        this.b = num;
        this.c = u90Var;
        this.d = j2;
        this.e = bArr;
        this.f = str;
        this.g = j3;
        this.h = zb0Var;
        this.i = nb0Var;
    }

    public final boolean equals(Object obj) {
        wb0 wb0Var;
        if (obj != this) {
            if (obj instanceof cq6) {
                cq6 cq6Var = (cq6) obj;
                wb0 wb0Var2 = (wb0) cq6Var;
                if (this.a == wb0Var2.a) {
                    Integer num = wb0Var2.b;
                    Integer num2 = this.b;
                    if (num2 == null) {
                        if (num != null) {
                            return false;
                        }
                    } else if (!num2.equals(num)) {
                        return false;
                    }
                    u90 u90Var = wb0Var2.c;
                    u90 u90Var2 = this.c;
                    if (u90Var2 == null) {
                        if (u90Var != null) {
                            return false;
                        }
                    } else if (!u90Var2.equals(u90Var)) {
                        return false;
                    }
                    if (this.d == wb0Var2.d) {
                        if (cq6Var instanceof wb0) {
                            wb0Var = (wb0) cq6Var;
                        } else {
                            wb0Var = wb0Var2;
                        }
                        if (Arrays.equals(this.e, wb0Var.e)) {
                            String str = wb0Var2.f;
                            String str2 = this.f;
                            if (str2 == null) {
                                if (str != null) {
                                    return false;
                                }
                            } else if (!str2.equals(str)) {
                                return false;
                            }
                            if (this.g == wb0Var2.g) {
                                zb0 zb0Var = wb0Var2.h;
                                zb0 zb0Var2 = this.h;
                                if (zb0Var2 == null) {
                                    if (zb0Var != null) {
                                        return false;
                                    }
                                } else if (!zb0Var2.equals(zb0Var)) {
                                    return false;
                                }
                                nb0 nb0Var = wb0Var2.i;
                                nb0 nb0Var2 = this.i;
                                if (nb0Var2 == null) {
                                    if (nb0Var == null) {
                                        return true;
                                    }
                                    return false;
                                } else if (nb0Var2.equals(nb0Var)) {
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
        u90 u90Var = this.c;
        if (u90Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = u90Var.hashCode();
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
        zb0 zb0Var = this.h;
        if (zb0Var == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = zb0Var.hashCode();
        }
        int i5 = (i4 ^ hashCode4) * 1000003;
        nb0 nb0Var = this.i;
        if (nb0Var != null) {
            i2 = nb0Var.hashCode();
        }
        return i5 ^ i2;
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.a + ", eventCode=" + this.b + ", complianceData=" + this.c + ", eventUptimeMs=" + this.d + ", sourceExtension=" + Arrays.toString(this.e) + ", sourceExtensionJsonProto3=" + this.f + ", timezoneOffsetSeconds=" + this.g + ", networkConnectionInfo=" + this.h + ", experimentIds=" + this.i + "}";
    }
}
