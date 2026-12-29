package defpackage;

import java.util.Iterator;
public final class yt implements Iterator {
    public int a;
    public int b;
    public boolean c;
    public final byte d;
    public final Object e;

    public yt(bu buVar, byte b) {
        this(buVar.c);
        this.d = b;
        switch (b) {
            case 1:
                this.e = buVar;
                this(buVar.c);
                return;
            default:
                this.e = buVar;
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
                    f = ((bu) obj).f(i);
                    break;
                case 1:
                    f = ((bu) obj).i(i);
                    break;
                default:
                    f = ((du) obj).b[i];
                    break;
            }
            this.b++;
            this.c = true;
            return f;
        }
        wa5.o();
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
                    ((bu) obj).g(i);
                    break;
                case 1:
                    ((bu) obj).g(i);
                    break;
                default:
                    ((du) obj).c(i);
                    break;
            }
            this.a--;
            this.c = false;
            return;
        }
        rfe.b("Call next() before removing an element.");
    }

    public yt(du duVar) {
        this(duVar.c);
        this.d = (byte) 2;
        this.e = duVar;
    }

    public yt(int i) {
        this.a = i;
    }
}
