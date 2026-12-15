package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
public final class w61 implements Iterator {
    public final byte a = 1;
    public int b = 0;
    public final int c;
    public final Object d;

    public w61(atd atdVar) {
        this.d = atdVar;
        this.c = atdVar.size();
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
                j95.p();
                return null;
            case 1:
                try {
                    int i3 = this.b;
                    this.b = i3 + 1;
                    return Byte.valueOf(((atd) obj).j(i3));
                } catch (IndexOutOfBoundsException e) {
                    throw new NoSuchElementException(e.getMessage());
                }
            case 2:
                int i4 = this.b;
                if (i4 < i) {
                    this.b = i4 + 1;
                    return Byte.valueOf(((uae) obj).i(i4));
                }
                j95.p();
                return null;
            case 3:
                int i5 = this.b;
                if (i5 < i) {
                    this.b = i5 + 1;
                    return Byte.valueOf(((kqe) obj).i(i5));
                }
                j95.p();
                return null;
            case 4:
                int i6 = this.b;
                if (i6 < i) {
                    this.b = i6 + 1;
                    return Byte.valueOf(((mye) obj).k(i6));
                }
                j95.p();
                return null;
            default:
                int i7 = this.b;
                if (i7 < i) {
                    this.b = i7 + 1;
                    return Byte.valueOf(((rtf) obj).i(i7));
                }
                j95.p();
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

    public w61(uae uaeVar) {
        this.d = uaeVar;
        this.c = uaeVar.j();
    }

    public w61(kqe kqeVar) {
        this.d = kqeVar;
        this.c = kqeVar.k();
    }

    public w61(rtf rtfVar) {
        this.d = rtfVar;
        this.c = rtfVar.j();
    }

    public w61(mye myeVar) {
        this.d = myeVar;
        this.c = myeVar.i();
    }

    public w61(z61 z61Var) {
        this.d = z61Var;
        this.c = z61Var.size();
    }
}
