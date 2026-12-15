package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
public final class w61 implements Iterator {
    public final byte a = 3;
    public int b = 0;
    public final int c;
    public final Object d;

    public w61(wsd wsdVar) {
        this.d = wsdVar;
        this.c = wsdVar.size();
    }

    @Override
    public final boolean hasNext() {
        switch (this.a) {
            case 0:
                if (this.b < this.c) {
                    return true;
                }
                return false;
            case 1:
                if (this.b < this.c) {
                    return true;
                }
                return false;
            case 2:
                if (this.b < this.c) {
                    return true;
                }
                return false;
            case 3:
                if (this.b < this.c) {
                    return true;
                }
                return false;
            case 4:
                if (this.b < this.c) {
                    return true;
                }
                return false;
            default:
                if (this.b < this.c) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final Object next() {
        byte b = this.a;
        int i = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                int i2 = this.b;
                if (i2 < i) {
                    this.b = i2 + 1;
                    return Byte.valueOf(((z61) obj).m(i2));
                }
                g95.p();
                return null;
            case 1:
                try {
                    int i3 = this.b;
                    this.b = i3 + 1;
                    return Byte.valueOf(((wsd) obj).j(i3));
                } catch (IndexOutOfBoundsException e) {
                    throw new NoSuchElementException(e.getMessage());
                }
            case 2:
                int i4 = this.b;
                if (i4 < i) {
                    this.b = i4 + 1;
                    return Byte.valueOf(((qae) obj).i(i4));
                }
                g95.p();
                return null;
            case 3:
                int i5 = this.b;
                if (i5 < i) {
                    this.b = i5 + 1;
                    return Byte.valueOf(((gqe) obj).i(i5));
                }
                g95.p();
                return null;
            case 4:
                int i6 = this.b;
                if (i6 < i) {
                    this.b = i6 + 1;
                    return Byte.valueOf(((iye) obj).k(i6));
                }
                g95.p();
                return null;
            default:
                int i7 = this.b;
                if (i7 < i) {
                    this.b = i7 + 1;
                    return Byte.valueOf(((ntf) obj).i(i7));
                }
                g95.p();
                return null;
        }
    }

    @Override
    public final void remove() {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            case 3:
                throw new UnsupportedOperationException();
            case 4:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public w61(qae qaeVar) {
        this.d = qaeVar;
        this.c = qaeVar.j();
    }

    public w61(gqe gqeVar) {
        this.d = gqeVar;
        this.c = gqeVar.k();
    }

    public w61(ntf ntfVar) {
        this.d = ntfVar;
        this.c = ntfVar.j();
    }

    public w61(iye iyeVar) {
        this.d = iyeVar;
        this.c = iyeVar.i();
    }

    public w61(z61 z61Var) {
        this.d = z61Var;
        this.c = z61Var.size();
    }
}
