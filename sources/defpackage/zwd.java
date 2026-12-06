package defpackage;

import j$.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;
public abstract class zwd extends qvd implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator s;
    public transient zwd w;

    public zwd(Comparator comparator) {
        super((byte) 4);
        this.s = comparator;
    }

    public static bzd E(Comparator comparator) {
        if (gyd.b != comparator) {
            htd htdVar = bvd.n;
            return new bzd(syd.w, comparator);
        }
        return bzd.y;
    }

    @Override
    public final zwd descendingSet() {
        bzd bzdVar = this.w;
        if (bzdVar == null) {
            bzd bzdVar2 = (bzd) this;
            Comparator reverseOrder = Collections.reverseOrder(bzdVar2.s);
            if (bzdVar2.isEmpty()) {
                bzdVar = E(reverseOrder);
            } else {
                bzdVar = new bzd(bzdVar2.x.y(), reverseOrder);
            }
            this.w = bzdVar;
            bzdVar.w = this;
        }
        return bzdVar;
    }

    @Override
    public final bzd subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.s.compare(obj, obj2) <= 0) {
            bzd bzdVar = (bzd) this;
            bzd H = bzdVar.H(bzdVar.G(obj, z), bzdVar.x.size());
            return H.H(0, H.F(obj2, z2));
        }
        hb8.i();
        return null;
    }

    public final void addFirst(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final void addLast(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final Comparator comparator() {
        return this.s;
    }

    public abstract Object first();

    public final Object getFirst() {
        return first();
    }

    public final Object getLast() {
        return last();
    }

    @Override
    public final java.util.SortedSet headSet(Object obj) {
        obj.getClass();
        bzd bzdVar = (bzd) this;
        return bzdVar.H(0, bzdVar.F(obj, false));
    }

    public abstract Object last();

    @Override
    public final Object pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final Object pollLast() {
        throw new UnsupportedOperationException();
    }

    public final Object removeFirst() {
        throw new UnsupportedOperationException();
    }

    public final Object removeLast() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final java.util.SortedSet subSet(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    @Override
    public final java.util.SortedSet tailSet(Object obj) {
        obj.getClass();
        bzd bzdVar = (bzd) this;
        return bzdVar.H(bzdVar.G(obj, true), bzdVar.x.size());
    }

    @Override
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        bzd bzdVar = (bzd) this;
        return bzdVar.H(0, bzdVar.F(obj, z));
    }

    @Override
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        bzd bzdVar = (bzd) this;
        return bzdVar.H(bzdVar.G(obj, z), bzdVar.x.size());
    }
}
