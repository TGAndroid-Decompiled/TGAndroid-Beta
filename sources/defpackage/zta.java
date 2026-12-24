package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
public final class zta extends cua {
    public final byte b;
    public final n16 c;
    public final n16 d;

    public zta(n16 n16Var, n16 n16Var2, byte b) {
        super((byte) 1);
        this.b = b;
        this.c = n16Var;
        this.d = n16Var2;
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.b;
        n16 n16Var = this.d;
        n16 n16Var2 = this.c;
        switch (b) {
            case 0:
                if (!n16Var2.contains(obj) || !n16Var.contains(obj)) {
                    return false;
                }
                return true;
            default:
                if (!n16Var2.contains(obj) || ((a6b) n16Var).d.equals(obj)) {
                    return false;
                }
                return true;
        }
    }

    @Override
    public final boolean containsAll(Collection collection) {
        switch (this.b) {
            case 0:
                if (this.c.containsAll(collection) && this.d.containsAll(collection)) {
                    return true;
                }
                return false;
            default:
                return super.containsAll(collection);
        }
    }

    @Override
    public final boolean isEmpty() {
        byte b = this.b;
        n16 n16Var = this.c;
        n16 n16Var2 = this.d;
        switch (b) {
            case 0:
                return Collections.disjoint(n16Var2, n16Var);
            default:
                return ((a6b) n16Var2).containsAll(n16Var);
        }
    }

    @Override
    public final Iterator iterator() {
        switch (this.b) {
            case 0:
                return new o76(this);
            default:
                return new o76(this, (byte) 0);
        }
    }

    @Override
    public final int size() {
        byte b = this.b;
        n16 n16Var = this.d;
        n16<Object> n16Var2 = this.c;
        int i = 0;
        switch (b) {
            case 0:
                for (Object obj : n16Var2) {
                    if (n16Var.contains(obj)) {
                        i++;
                    }
                }
                return i;
            default:
                for (Object obj2 : n16Var2) {
                    if (!((a6b) n16Var).d.equals(obj2)) {
                        i++;
                    }
                }
                return i;
        }
    }
}
