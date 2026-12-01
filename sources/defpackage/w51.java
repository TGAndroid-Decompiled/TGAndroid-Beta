package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
public final class w51 implements Iterator {
    public final byte a = 5;
    public int b = 0;
    public final int c;
    public final Object d;

    public w51(lnd lndVar) {
        this.d = lndVar;
        this.c = lndVar.size();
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
                    return Byte.valueOf(((z51) obj).m(i2));
                }
                a95.m();
                return null;
            case 1:
                try {
                    int i3 = this.b;
                    this.b = i3 + 1;
                    return Byte.valueOf(((lnd) obj).j(i3));
                } catch (IndexOutOfBoundsException e) {
                    throw new NoSuchElementException(e.getMessage());
                }
            case 2:
                int i4 = this.b;
                if (i4 < i) {
                    this.b = i4 + 1;
                    return Byte.valueOf(((f5e) obj).i(i4));
                }
                a95.m();
                return null;
            case 3:
                int i5 = this.b;
                if (i5 < i) {
                    this.b = i5 + 1;
                    return Byte.valueOf(((vke) obj).i(i5));
                }
                a95.m();
                return null;
            case 4:
                int i6 = this.b;
                if (i6 < i) {
                    this.b = i6 + 1;
                    return Byte.valueOf(((xse) obj).k(i6));
                }
                a95.m();
                return null;
            default:
                int i7 = this.b;
                if (i7 < i) {
                    this.b = i7 + 1;
                    return Byte.valueOf(((bof) obj).i(i7));
                }
                a95.m();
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

    public w51(f5e f5eVar) {
        this.d = f5eVar;
        this.c = f5eVar.j();
    }

    public w51(vke vkeVar) {
        this.d = vkeVar;
        this.c = vkeVar.k();
    }

    public w51(bof bofVar) {
        this.d = bofVar;
        this.c = bofVar.j();
    }

    public w51(xse xseVar) {
        this.d = xseVar;
        this.c = xseVar.i();
    }

    public w51(z51 z51Var) {
        this.d = z51Var;
        this.c = z51Var.size();
    }
}
