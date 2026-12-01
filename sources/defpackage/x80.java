package defpackage;

import java.util.List;
public final class x80 extends e13 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final Long e;
    public final boolean f;
    public final y80 g;
    public final x90 h;
    public final w90 i;
    public final b90 j;
    public final List k;
    public final int l;

    public x80(String str, String str2, String str3, long j, Long l, boolean z, y80 y80Var, x90 x90Var, w90 w90Var, b90 b90Var, List list, int i) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = l;
        this.f = z;
        this.g = y80Var;
        this.h = x90Var;
        this.i = w90Var;
        this.j = b90Var;
        this.k = list;
        this.l = i;
    }

    public final w80 a() {
        ?? obj = new Object();
        obj.a = this.a;
        obj.b = this.b;
        obj.c = this.c;
        obj.d = this.d;
        obj.e = this.e;
        obj.f = this.f;
        obj.g = this.g;
        obj.h = this.h;
        obj.i = this.i;
        obj.j = this.j;
        obj.k = this.k;
        obj.l = this.l;
        obj.m = (byte) 7;
        return obj;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof e13) {
                x80 x80Var = (x80) ((e13) obj);
                if (this.a.equals(x80Var.a) && this.b.equals(x80Var.b)) {
                    String str = x80Var.c;
                    String str2 = this.c;
                    if (str2 == null) {
                        if (str != null) {
                            return false;
                        }
                    } else if (!str2.equals(str)) {
                        return false;
                    }
                    if (this.d == x80Var.d) {
                        Long l = x80Var.e;
                        Long l2 = this.e;
                        if (l2 == null) {
                            if (l != null) {
                                return false;
                            }
                        } else if (!l2.equals(l)) {
                            return false;
                        }
                        if (this.f == x80Var.f && this.g.equals(x80Var.g)) {
                            x90 x90Var = x80Var.h;
                            x90 x90Var2 = this.h;
                            if (x90Var2 == null) {
                                if (x90Var != null) {
                                    return false;
                                }
                            } else if (!x90Var2.equals(x90Var)) {
                                return false;
                            }
                            w90 w90Var = x80Var.i;
                            w90 w90Var2 = this.i;
                            if (w90Var2 == null) {
                                if (w90Var != null) {
                                    return false;
                                }
                            } else if (!w90Var2.equals(w90Var)) {
                                return false;
                            }
                            b90 b90Var = x80Var.j;
                            b90 b90Var2 = this.j;
                            if (b90Var2 == null) {
                                if (b90Var != null) {
                                    return false;
                                }
                            } else if (!b90Var2.equals(b90Var)) {
                                return false;
                            }
                            List list = x80Var.k;
                            List list2 = this.k;
                            if (list2 == null) {
                                if (list != null) {
                                    return false;
                                }
                            } else if (!list2.equals(list)) {
                                return false;
                            }
                            if (this.l == x80Var.l) {
                                return true;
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
        int i;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6 = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        int i2 = 0;
        String str = this.c;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        long j = this.d;
        int i3 = (((hashCode6 ^ hashCode) * 1000003) ^ ((int) ((j >>> 32) ^ j))) * 1000003;
        Long l = this.e;
        if (l == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = l.hashCode();
        }
        int i4 = (i3 ^ hashCode2) * 1000003;
        if (this.f) {
            i = 1231;
        } else {
            i = 1237;
        }
        int hashCode7 = (((i4 ^ i) * 1000003) ^ this.g.hashCode()) * 1000003;
        x90 x90Var = this.h;
        if (x90Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = x90Var.hashCode();
        }
        int i5 = (hashCode7 ^ hashCode3) * 1000003;
        w90 w90Var = this.i;
        if (w90Var == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = w90Var.hashCode();
        }
        int i6 = (i5 ^ hashCode4) * 1000003;
        b90 b90Var = this.j;
        if (b90Var == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = b90Var.hashCode();
        }
        int i7 = (i6 ^ hashCode5) * 1000003;
        List list = this.k;
        if (list != null) {
            i2 = list.hashCode();
        }
        return ((i7 ^ i2) * 1000003) ^ this.l;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Session{generator=");
        sb.append(this.a);
        sb.append(", identifier=");
        sb.append(this.b);
        sb.append(", appQualitySessionId=");
        sb.append(this.c);
        sb.append(", startedAt=");
        sb.append(this.d);
        sb.append(", endedAt=");
        sb.append(this.e);
        sb.append(", crashed=");
        sb.append(this.f);
        sb.append(", app=");
        sb.append(this.g);
        sb.append(", user=");
        sb.append(this.h);
        sb.append(", os=");
        sb.append(this.i);
        sb.append(", device=");
        sb.append(this.j);
        sb.append(", events=");
        sb.append(this.k);
        sb.append(", generatorType=");
        return mm9.k(sb, this.l, "}");
    }
}
