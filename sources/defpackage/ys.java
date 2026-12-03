package defpackage;

import java.util.Iterator;
public final class ys implements Iterator {
    public int a;
    public int b;
    public boolean c;
    public final byte d;
    public final Object e;

    public ys(bt btVar, byte b) {
        this(btVar.c);
        this.d = b;
        switch (b) {
            case 1:
                this.e = btVar;
                this(btVar.c);
                return;
            default:
                this.e = btVar;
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
                    f = ((bt) obj).f(i);
                    break;
                case 1:
                    f = ((bt) obj).i(i);
                    break;
                default:
                    f = ((dt) obj).b[i];
                    break;
            }
            this.b++;
            this.c = true;
            return f;
        }
        u95.m();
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
                    ((bt) obj).g(i);
                    break;
                case 1:
                    ((bt) obj).g(i);
                    break;
                default:
                    ((dt) obj).h(i);
                    break;
            }
            this.a--;
            this.c = false;
            return;
        }
        jnb.g("Call next() before removing an element.");
    }

    public ys(dt dtVar) {
        this(dtVar.c);
        this.d = (byte) 2;
        this.e = dtVar;
    }

    public ys(int i) {
        this.a = i;
    }
}
