package defpackage;

import java.io.Serializable;
public final class yo2 implements qz2, Serializable {
    public final qz2 a;
    public final oz2 b;

    public yo2(oz2 oz2Var, qz2 qz2Var) {
        qz2Var.getClass();
        this.a = qz2Var;
        this.b = oz2Var;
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
                    qz2 qz2Var = yo2Var2.a;
                    if (qz2Var instanceof yo2) {
                        yo2Var2 = (yo2) qz2Var;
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
                    qz2 qz2Var2 = yo2Var3.a;
                    if (qz2Var2 instanceof yo2) {
                        yo2Var3 = (yo2) qz2Var2;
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
                        oz2 oz2Var = this.b;
                        if (!fx5.a(yo2Var.get(oz2Var.getKey()), oz2Var)) {
                            z = false;
                            break;
                        }
                        qz2 qz2Var3 = this.a;
                        if (qz2Var3 instanceof yo2) {
                            this = (yo2) qz2Var3;
                        } else {
                            qz2Var3.getClass();
                            oz2 oz2Var2 = (oz2) qz2Var3;
                            z = fx5.a(yo2Var.get(oz2Var2.getKey()), oz2Var2);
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
    public final Object fold(Object obj, rv4 rv4Var) {
        return rv4Var.invoke(this.a.fold(obj, rv4Var), this.b);
    }

    @Override
    public final oz2 get(pz2 pz2Var) {
        pz2Var.getClass();
        while (true) {
            oz2 oz2Var = this.b.get(pz2Var);
            if (oz2Var != null) {
                return oz2Var;
            }
            qz2 qz2Var = this.a;
            if (qz2Var instanceof yo2) {
                this = (yo2) qz2Var;
            } else {
                return qz2Var.get(pz2Var);
            }
        }
    }

    public final int hashCode() {
        return this.b.hashCode() + this.a.hashCode();
    }

    @Override
    public final qz2 minusKey(pz2 pz2Var) {
        pz2Var.getClass();
        oz2 oz2Var = this.b;
        oz2 oz2Var2 = oz2Var.get(pz2Var);
        qz2 qz2Var = this.a;
        if (oz2Var2 != null) {
            return qz2Var;
        }
        qz2 minusKey = qz2Var.minusKey(pz2Var);
        if (minusKey == qz2Var) {
            return this;
        }
        if (minusKey == e54.a) {
            return oz2Var;
        }
        return new yo2(oz2Var, minusKey);
    }

    @Override
    public final qz2 plus(qz2 qz2Var) {
        qz2Var.getClass();
        if (qz2Var == e54.a) {
            return this;
        }
        return (qz2) qz2Var.fold(this, new xo2((byte) 1));
    }

    public final String toString() {
        return "[" + ((String) fold("", new xo2((byte) 0))) + ']';
    }
}
