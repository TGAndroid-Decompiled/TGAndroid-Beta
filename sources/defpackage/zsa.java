package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
public final class zsa extends cta {
    public final byte b;
    public final j16 c;
    public final j16 d;

    public zsa(j16 j16Var, j16 j16Var2, byte b) {
        super((byte) 1);
        this.b = b;
        this.c = j16Var;
        this.d = j16Var2;
    }

    @Override
    public final boolean contains(Object obj) {
        byte b = this.b;
        j16 j16Var = this.d;
        j16 j16Var2 = this.c;
        switch (b) {
            case 0:
                if (!j16Var2.contains(obj) || !j16Var.contains(obj)) {
                    return false;
                }
                return true;
            default:
                if (!j16Var2.contains(obj) || ((b5b) j16Var).d.equals(obj)) {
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
        j16 j16Var = this.c;
        j16 j16Var2 = this.d;
        switch (b) {
            case 0:
                return Collections.disjoint(j16Var2, j16Var);
            default:
                return ((b5b) j16Var2).containsAll(j16Var);
        }
    }

    @Override
    public final Iterator iterator() {
        switch (this.b) {
            case 0:
                return new l76(this);
            default:
                return new l76(this, (byte) 0);
        }
    }

    @Override
    public final int size() {
        byte b = this.b;
        j16 j16Var = this.d;
        j16<Object> j16Var2 = this.c;
        int i = 0;
        switch (b) {
            case 0:
                for (Object obj : j16Var2) {
                    if (j16Var.contains(obj)) {
                        i++;
                    }
                }
                return i;
            default:
                for (Object obj2 : j16Var2) {
                    if (!((b5b) j16Var).d.equals(obj2)) {
                        i++;
                    }
                }
                return i;
        }
    }
}
