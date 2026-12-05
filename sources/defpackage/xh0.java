package defpackage;

import java.io.Closeable;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
public abstract class xh0 implements nx2, Iterator, Closeable {
    public static final wh0 c = new z1("eof ");
    public pz0 a;
    public ArrayList b;

    static {
        ti6.a(xh0.class);
    }

    public final void a(pz0 pz0Var) {
        if (pz0Var != null) {
            this.b = new ArrayList(this.b);
            pz0Var.setParent(this);
            this.b.add(pz0Var);
        }
    }

    public final long b() {
        long j = 0;
        for (int i = 0; i < this.b.size(); i++) {
            j += ((pz0) this.b.get(i)).getSize();
        }
        return j;
    }

    public final void c(WritableByteChannel writableByteChannel) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((pz0) obj).getBox(writableByteChannel);
        }
    }

    @Override
    public final void close() {
        throw null;
    }

    @Override
    public final boolean hasNext() {
        pz0 pz0Var = this.a;
        wh0 wh0Var = c;
        if (pz0Var == wh0Var) {
            return false;
        }
        if (pz0Var != null) {
            return true;
        }
        try {
            if (pz0Var != null && pz0Var != wh0Var) {
                this.a = pz0Var;
                return true;
            }
            this.a = wh0Var;
            throw new NoSuchElementException();
        } catch (NoSuchElementException unused) {
            this.a = wh0Var;
            return false;
        }
    }

    @Override
    public final Object next() {
        pz0 pz0Var = this.a;
        wh0 wh0Var = c;
        if (pz0Var != null && pz0Var != wh0Var) {
            this.a = null;
            return pz0Var;
        }
        this.a = wh0Var;
        ea5.o();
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
            sb.append(((pz0) this.b.get(i)).toString());
        }
        sb.append("]");
        return sb.toString();
    }
}
