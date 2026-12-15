package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class xee extends AbstractList implements i2e, RandomAccess {
    public final x1e a;

    public xee(x1e x1eVar) {
        this.a = x1eVar;
    }

    @Override
    public final List c() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override
    public final Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override
    public final Iterator iterator() {
        zrd zrdVar = new zrd((byte) 2);
        zrdVar.b = this.a.iterator();
        return zrdVar;
    }

    @Override
    public final ListIterator listIterator(int i) {
        yee yeeVar = new yee((byte) 0);
        yeeVar.b = this.a.listIterator(i);
        return yeeVar;
    }

    @Override
    public final int size() {
        return this.a.size();
    }

    @Override
    public final i2e g() {
        return this;
    }
}
