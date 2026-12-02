package defpackage;

import java.util.Arrays;
public final class za0 extends ci6 {
    public final long a;
    public final Integer b;
    public final x80 c;
    public final long d;
    public final byte[] e;
    public final String f;
    public final long g;
    public final cb0 h;
    public final qa0 i;

    public za0(long j, Integer num, x80 x80Var, long j2, byte[] bArr, String str, long j3, cb0 cb0Var, qa0 qa0Var) {
        this.a = j;
        this.b = num;
        this.c = x80Var;
        this.d = j2;
        this.e = bArr;
        this.f = str;
        this.g = j3;
        this.h = cb0Var;
        this.i = qa0Var;
    }

    public final boolean equals(Object obj) {
        za0 za0Var;
        if (obj != this) {
            if (obj instanceof ci6) {
                ci6 ci6Var = (ci6) obj;
                za0 za0Var2 = (za0) ci6Var;
                if (this.a == za0Var2.a) {
                    Integer num = za0Var2.b;
                    Integer num2 = this.b;
                    if (num2 == null) {
                        if (num != null) {
                            return false;
                        }
                    } else if (!num2.equals(num)) {
                        return false;
                    }
                    x80 x80Var = za0Var2.c;
                    x80 x80Var2 = this.c;
                    if (x80Var2 == null) {
                        if (x80Var != null) {
                            return false;
                        }
                    } else if (!x80Var2.equals(x80Var)) {
                        return false;
                    }
                    if (this.d == za0Var2.d) {
                        if (ci6Var instanceof za0) {
                            za0Var = (za0) ci6Var;
                        } else {
                            za0Var = za0Var2;
                        }
                        if (Arrays.equals(this.e, za0Var.e)) {
                            String str = za0Var2.f;
                            String str2 = this.f;
                            if (str2 == null) {
                                if (str != null) {
                                    return false;
                                }
                            } else if (!str2.equals(str)) {
                                return false;
                            }
                            if (this.g == za0Var2.g) {
                                cb0 cb0Var = za0Var2.h;
                                cb0 cb0Var2 = this.h;
                                if (cb0Var2 == null) {
                                    if (cb0Var != null) {
                                        return false;
                                    }
                                } else if (!cb0Var2.equals(cb0Var)) {
                                    return false;
                                }
                                qa0 qa0Var = za0Var2.i;
                                qa0 qa0Var2 = this.i;
                                if (qa0Var2 == null) {
                                    if (qa0Var == null) {
                                        return true;
                                    }
                                    return false;
                                } else if (qa0Var2.equals(qa0Var)) {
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
        x80 x80Var = this.c;
        if (x80Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = x80Var.hashCode();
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
        cb0 cb0Var = this.h;
        if (cb0Var == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = cb0Var.hashCode();
        }
        int i5 = (i4 ^ hashCode4) * 1000003;
        qa0 qa0Var = this.i;
        if (qa0Var != null) {
            i2 = qa0Var.hashCode();
        }
        return i5 ^ i2;
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.a + ", eventCode=" + this.b + ", complianceData=" + this.c + ", eventUptimeMs=" + this.d + ", sourceExtension=" + Arrays.toString(this.e) + ", sourceExtensionJsonProto3=" + this.f + ", timezoneOffsetSeconds=" + this.g + ", networkConnectionInfo=" + this.h + ", experimentIds=" + this.i + "}";
    }
}
