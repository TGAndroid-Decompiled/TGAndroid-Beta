package defpackage;

import java.io.Closeable;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
public abstract class zh0 implements ww2, Iterator, Closeable {
    public static final yh0 c = new z1("eof ");
    public qz0 a;
    public ArrayList b;

    static {
        gg6.a(zh0.class);
    }

    public final void a(qz0 qz0Var) {
        if (qz0Var != null) {
            this.b = new ArrayList(this.b);
            qz0Var.setParent(this);
            this.b.add(qz0Var);
        }
    }

    public final long b() {
        long j = 0;
        for (int i = 0; i < this.b.size(); i++) {
            j += ((qz0) this.b.get(i)).getSize();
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
            ((qz0) obj).getBox(writableByteChannel);
        }
    }

    @Override
    public final void close() {
        throw null;
    }

    @Override
    public final boolean hasNext() {
        qz0 qz0Var = this.a;
        yh0 yh0Var = c;
        if (qz0Var == yh0Var) {
            return false;
        }
        if (qz0Var != null) {
            return true;
        }
        try {
            if (qz0Var != null && qz0Var != yh0Var) {
                this.a = qz0Var;
                return true;
            }
            this.a = yh0Var;
            throw new NoSuchElementException();
        } catch (NoSuchElementException unused) {
            this.a = yh0Var;
            return false;
        }
    }

    @Override
    public final Object next() {
        qz0 qz0Var = this.a;
        yh0 yh0Var = c;
        if (qz0Var != null && qz0Var != yh0Var) {
            this.a = null;
            return qz0Var;
        }
        this.a = yh0Var;
        no5.n();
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
            sb.append(((qz0) this.b.get(i)).toString());
        }
        sb.append("]");
        return sb.toString();
    }
}
