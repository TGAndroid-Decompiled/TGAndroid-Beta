package defpackage;

import java.io.Closeable;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;
public abstract class wh0 implements nx2, Iterator, Closeable {
    public static final vh0 c = new z1("eof ");
    public oz0 a;
    public ArrayList b;

    static {
        hi6.a(wh0.class);
    }

    public final void a(oz0 oz0Var) {
        if (oz0Var != null) {
            this.b = new ArrayList(this.b);
            oz0Var.setParent(this);
            this.b.add(oz0Var);
        }
    }

    public final long b() {
        long j = 0;
        for (int i = 0; i < this.b.size(); i++) {
            j += ((oz0) this.b.get(i)).getSize();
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
            ((oz0) obj).getBox(writableByteChannel);
        }
    }

    @Override
    public final void close() {
        throw null;
    }

    @Override
    public final boolean hasNext() {
        oz0 oz0Var = this.a;
        vh0 vh0Var = c;
        if (oz0Var == vh0Var) {
            return false;
        }
        if (oz0Var != null) {
            return true;
        }
        try {
            if (oz0Var != null && oz0Var != vh0Var) {
                this.a = oz0Var;
                return true;
            }
            this.a = vh0Var;
            throw new NoSuchElementException();
        } catch (NoSuchElementException unused) {
            this.a = vh0Var;
            return false;
        }
    }

    @Override
    public final Object next() {
        oz0 oz0Var = this.a;
        vh0 vh0Var = c;
        if (oz0Var != null && oz0Var != vh0Var) {
            this.a = null;
            return oz0Var;
        }
        this.a = vh0Var;
        u95.m();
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
            sb.append(((oz0) this.b.get(i)).toString());
        }
        sb.append("]");
        return sb.toString();
    }
}
