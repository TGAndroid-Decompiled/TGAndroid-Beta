package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
public final class zaa implements Iterator, fy2 {
    public byte a;
    public Object b;
    public fy2 c;

    public final RuntimeException a() {
        byte b = this.a;
        if (b != 4) {
            if (b != 5) {
                return new IllegalStateException("Unexpected state of the iterator: " + ((int) this.a));
            }
            return new IllegalStateException("Iterator has failed.");
        }
        return new NoSuchElementException();
    }

    public final void c(Object obj, zg9 zg9Var) {
        this.b = obj;
        this.a = (byte) 3;
        this.c = zg9Var;
    }

    @Override
    public final sy2 getContext() {
        return z34.a;
    }

    @Override
    public final boolean hasNext() {
        byte b;
        while (true) {
            b = this.a;
            if (b != 0) {
                break;
            }
            this.a = (byte) 5;
            fy2 fy2Var = this.c;
            fy2Var.getClass();
            this.c = null;
            fy2Var.resumeWith(icc.a);
        }
        if (b != 1) {
            if (b == 2 || b == 3) {
                return true;
            }
            if (b == 4) {
                return false;
            }
            throw a();
        }
        throw null;
    }

    @Override
    public final Object next() {
        byte b = this.a;
        if (b != 0 && b != 1) {
            if (b != 2) {
                if (b == 3) {
                    this.a = (byte) 0;
                    Object obj = this.b;
                    this.b = null;
                    return obj;
                }
                throw a();
            }
            this.a = (byte) 1;
            throw null;
        } else if (hasNext()) {
            return next();
        } else {
            no5.n();
            return null;
        }
    }

    @Override
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public final void resumeWith(Object obj) {
        w0f.b(obj);
        this.a = (byte) 4;
    }
}
