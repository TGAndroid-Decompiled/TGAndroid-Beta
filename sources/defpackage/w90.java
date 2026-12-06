package defpackage;
public final class w90 extends z13 {
    public final long a;
    public final String b;
    public final y90 c;
    public final ia0 d;
    public final ja0 e;
    public final na0 f;

    public w90(long j, String str, y90 y90Var, ia0 ia0Var, ja0 ja0Var, na0 na0Var) {
        this.a = j;
        this.b = str;
        this.c = y90Var;
        this.d = ia0Var;
        this.e = ja0Var;
        this.f = na0Var;
    }

    public final v90 a() {
        ?? obj = new Object();
        obj.a = this.a;
        obj.b = this.b;
        obj.c = this.c;
        obj.d = this.d;
        obj.e = this.e;
        obj.f = this.f;
        obj.g = (byte) 1;
        return obj;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof z13) {
                w90 w90Var = (w90) ((z13) obj);
                if (this.a == w90Var.a && this.b.equals(w90Var.b) && this.c.equals(w90Var.c) && this.d.equals(w90Var.d)) {
                    ja0 ja0Var = w90Var.e;
                    ja0 ja0Var2 = this.e;
                    if (ja0Var2 == null) {
                        if (ja0Var != null) {
                            return false;
                        }
                    } else if (!ja0Var2.equals(ja0Var)) {
                        return false;
                    }
                    na0 na0Var = w90Var.f;
                    na0 na0Var2 = this.f;
                    if (na0Var2 == null) {
                        if (na0Var == null) {
                            return true;
                        }
                        return false;
                    } else if (na0Var2.equals(na0Var)) {
                        return true;
                    } else {
                        return false;
                    }
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode;
        long j = this.a;
        int hashCode2 = (((((((((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003;
        int i = 0;
        ja0 ja0Var = this.e;
        if (ja0Var == null) {
            hashCode = 0;
        } else {
            hashCode = ja0Var.hashCode();
        }
        int i2 = (hashCode2 ^ hashCode) * 1000003;
        na0 na0Var = this.f;
        if (na0Var != null) {
            i = na0Var.hashCode();
        }
        return i2 ^ i;
    }

    public final String toString() {
        return "Event{timestamp=" + this.a + ", type=" + this.b + ", app=" + this.c + ", device=" + this.d + ", log=" + this.e + ", rollouts=" + this.f + "}";
    }
}
