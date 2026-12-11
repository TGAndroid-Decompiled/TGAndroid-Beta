package defpackage;

import java.util.Iterator;
public final class yz9 extends b0a implements Iterator {
    public zz9 a;
    public zz9 b;
    public final byte c;

    public yz9(zz9 zz9Var, zz9 zz9Var2, byte b) {
        this.c = b;
        this.a = zz9Var2;
        this.b = zz9Var;
    }

    @Override
    public final void a(zz9 zz9Var) {
        zz9 zz9Var2;
        zz9 zz9Var3 = this.a;
        zz9 zz9Var4 = null;
        if (zz9Var3 == zz9Var && zz9Var == this.b) {
            this.b = null;
            this.a = null;
            zz9Var3 = null;
        }
        zz9 zz9Var5 = zz9Var3;
        if (zz9Var3 == zz9Var) {
            switch (this.c) {
                case 0:
                    zz9Var2 = zz9Var3.d;
                    break;
                default:
                    zz9Var2 = zz9Var3.c;
                    break;
            }
            zz9Var5 = zz9Var2;
            this.a = zz9Var5;
        }
        zz9 zz9Var6 = this.b;
        if (zz9Var6 == zz9Var) {
            if (zz9Var6 != zz9Var5 && zz9Var5 != null) {
                zz9Var4 = b(zz9Var6);
            }
            this.b = zz9Var4;
        }
    }

    public final zz9 b(zz9 zz9Var) {
        switch (this.c) {
            case 0:
                return zz9Var.c;
            default:
                return zz9Var.d;
        }
    }

    @Override
    public final boolean hasNext() {
        if (this.b != null) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        zz9 zz9Var;
        zz9 zz9Var2 = this.b;
        zz9 zz9Var3 = this.a;
        if (zz9Var2 != zz9Var3 && zz9Var3 != null) {
            zz9Var = b(zz9Var2);
        } else {
            zz9Var = null;
        }
        this.b = zz9Var;
        return zz9Var2;
    }
}
