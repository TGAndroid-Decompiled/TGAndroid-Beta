package defpackage;

import java.io.Closeable;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
public abstract class yi0 implements ox2, Iterator, Closeable {
    public static final xi0 c = new y1("eof ");
    public g01 a;
    public ArrayList b;

    static {
        yl6.a(yi0.class);
    }

    public final void a(g01 g01Var) {
        if (g01Var != null) {
            this.b = new ArrayList(this.b);
            g01Var.setParent(this);
            this.b.add(g01Var);
        }
    }

    public final long b() {
        long j = 0;
        for (int i = 0; i < this.b.size(); i++) {
            j += ((g01) this.b.get(i)).getSize();
        }
        return j;
    }

    @Override
    public final void close() {
        throw null;
    }

    public final void d(WritableByteChannel writableByteChannel) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((g01) obj).getBox(writableByteChannel);
        }
    }

    @Override
    public final boolean hasNext() {
        g01 g01Var = this.a;
        xi0 xi0Var = c;
        if (g01Var == xi0Var) {
            return false;
        }
        if (g01Var != null) {
            return true;
        }
        try {
            if (g01Var != null && g01Var != xi0Var) {
                this.a = g01Var;
                return true;
            }
            this.a = xi0Var;
            throw new NoSuchElementException();
        } catch (NoSuchElementException unused) {
            this.a = xi0Var;
            return false;
        }
    }

    @Override
    public final Object next() {
        g01 g01Var = this.a;
        xi0 xi0Var = c;
        if (g01Var != null && g01Var != xi0Var) {
            this.a = null;
            return g01Var;
        }
        this.a = xi0Var;
        wa5.o();
        return null;
    }

    @Override
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append("[");
        for (int i = 0; i < this.b.size(); i++) {
            if (i > 0) {
                sb.append(";");
            }
            sb.append(((g01) this.b.get(i)).toString());
        }
        sb.append("]");
        return sb.toString();
    }
}
