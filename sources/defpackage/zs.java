package defpackage;

import java.util.Iterator;
public final class zs implements Iterator {
    public int a;
    public int b;
    public boolean c;
    public final byte d;
    public final Object e;

    public zs(ct ctVar, byte b) {
        this(ctVar.c);
        this.d = b;
        switch (b) {
            case 1:
                this.e = ctVar;
                this(ctVar.c);
                return;
            default:
                this.e = ctVar;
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
                    f = ((ct) obj).f(i);
                    break;
                case 1:
                    f = ((ct) obj).i(i);
                    break;
                default:
                    f = ((et) obj).b[i];
                    break;
            }
            this.b++;
            this.c = true;
            return f;
        }
        ea5.o();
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
                    ((ct) obj).g(i);
                    break;
                case 1:
                    ((ct) obj).g(i);
                    break;
                default:
                    ((et) obj).h(i);
                    break;
            }
            this.a--;
            this.c = false;
            return;
        }
        xob.c("Call next() before removing an element.");
    }

    public zs(et etVar) {
        this(etVar.c);
        this.d = (byte) 2;
        this.e = etVar;
    }

    public zs(int i) {
        this.a = i;
    }
}
