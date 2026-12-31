package defpackage;

import java.util.Iterator;
public final class zt implements Iterator {
    public int a;
    public int b;
    public boolean c;
    public final byte d;
    public final Object e;

    public zt(cu cuVar, byte b) {
        this(cuVar.c);
        this.d = b;
        switch (b) {
            case 1:
                this.e = cuVar;
                this(cuVar.c);
                return;
            default:
                this.e = cuVar;
                return;
        }
    }

    @Override
    public final boolean hasNext() {
        if (this.b < this.a) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        Object f;
        if (hasNext()) {
            int i = this.b;
            byte b = this.d;
            Object obj = this.e;
            switch (b) {
                case 0:
                    f = ((cu) obj).f(i);
                    break;
                case 1:
                    f = ((cu) obj).i(i);
                    break;
                default:
                    f = ((eu) obj).b[i];
                    break;
            }
            this.b++;
            this.c = true;
            return f;
        }
        c85.o();
        return null;
    }

    @Override
    public final void remove() {
        if (this.c) {
            int i = this.b - 1;
            this.b = i;
            byte b = this.d;
            Object obj = this.e;
            switch (b) {
                case 0:
                    ((cu) obj).g(i);
                    break;
                case 1:
                    ((cu) obj).g(i);
                    break;
                default:
                    ((eu) obj).c(i);
                    break;
            }
            this.a--;
            this.c = false;
            return;
        }
        une.b("Call next() before removing an element.");
    }

    public zt(eu euVar) {
        this(euVar.c);
        this.d = (byte) 2;
        this.e = euVar;
    }

    public zt(int i) {
        this.a = i;
    }
}
