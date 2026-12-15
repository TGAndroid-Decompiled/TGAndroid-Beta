package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class zee extends AbstractList implements k2e, RandomAccess {
    public final z1e a;

    public zee(z1e z1eVar) {
        this.a = z1eVar;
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
        bsd bsdVar = new bsd((byte) 2);
        bsdVar.b = this.a.iterator();
        return bsdVar;
    }

    @Override
    public final ListIterator listIterator(int i) {
        afe afeVar = new afe((byte) 0);
        afeVar.b = this.a.listIterator(i);
        return afeVar;
    }

    @Override
    public final int size() {
        return this.a.size();
    }

    @Override
    public final k2e g() {
        return this;
    }
}
