package defpackage;

import java.io.Serializable;
public final class yo2 implements tz2, Serializable {
    public final tz2 a;
    public final rz2 b;

    public yo2(rz2 rz2Var, tz2 tz2Var) {
        tz2Var.getClass();
        this.a = tz2Var;
        this.b = rz2Var;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (this != obj) {
            if (obj instanceof yo2) {
                yo2 yo2Var = (yo2) obj;
                int i = 2;
                yo2 yo2Var2 = yo2Var;
                int i2 = 2;
                while (true) {
                    tz2 tz2Var = yo2Var2.a;
                    if (tz2Var instanceof yo2) {
                        yo2Var2 = (yo2) tz2Var;
                    } else {
                        yo2Var2 = null;
                    }
                    if (yo2Var2 == null) {
                        break;
                    }
                    i2++;
                }
                yo2 yo2Var3 = this;
                while (true) {
                    tz2 tz2Var2 = yo2Var3.a;
                    if (tz2Var2 instanceof yo2) {
                        yo2Var3 = (yo2) tz2Var2;
                    } else {
                        yo2Var3 = null;
                    }
                    if (yo2Var3 == null) {
                        break;
                    }
                    i++;
                }
                if (i2 == i) {
                    while (true) {
                        rz2 rz2Var = this.b;
                        if (!hx5.a(yo2Var.get(rz2Var.getKey()), rz2Var)) {
                            z = false;
                            break;
                        }
                        tz2 tz2Var3 = this.a;
                        if (tz2Var3 instanceof yo2) {
                            this = (yo2) tz2Var3;
                        } else {
                            tz2Var3.getClass();
                            rz2 rz2Var2 = (rz2) tz2Var3;
                            z = hx5.a(yo2Var.get(rz2Var2.getKey()), rz2Var2);
                            break;
                        }
                    }
                    if (z) {
                        return true;
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override
    public final Object fold(Object obj, tv4 tv4Var) {
        return tv4Var.invoke(this.a.fold(obj, tv4Var), this.b);
    }

    @Override
    public final rz2 get(sz2 sz2Var) {
        sz2Var.getClass();
        while (true) {
            rz2 rz2Var = this.b.get(sz2Var);
            if (rz2Var != null) {
                return rz2Var;
            }
            tz2 tz2Var = this.a;
            if (tz2Var instanceof yo2) {
                this = (yo2) tz2Var;
            } else {
                return tz2Var.get(sz2Var);
            }
        }
    }

    public final int hashCode() {
        return this.b.hashCode() + this.a.hashCode();
    }

    @Override
    public final tz2 minusKey(sz2 sz2Var) {
        sz2Var.getClass();
        rz2 rz2Var = this.b;
        rz2 rz2Var2 = rz2Var.get(sz2Var);
        tz2 tz2Var = this.a;
        if (rz2Var2 != null) {
            return tz2Var;
        }
        tz2 minusKey = tz2Var.minusKey(sz2Var);
        if (minusKey == tz2Var) {
            return this;
        }
        if (minusKey == g54.a) {
            return rz2Var;
        }
        return new yo2(rz2Var, minusKey);
    }

    @Override
    public final tz2 plus(tz2 tz2Var) {
        tz2Var.getClass();
        if (tz2Var == g54.a) {
            return this;
        }
        return (tz2) tz2Var.fold(this, new xo2((byte) 1));
    }

    public final String toString() {
        return "[" + ((String) fold("", new xo2((byte) 0))) + ']';
    }
}
