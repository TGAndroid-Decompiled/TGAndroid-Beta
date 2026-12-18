package defpackage;

import j$.util.SortedSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;
public abstract class x9e extends o8e implements NavigableSet, Iterable, SortedSet {
    public final transient Comparator s;
    public transient x9e w;

    public x9e(Comparator comparator) {
        super((byte) 4);
        this.s = comparator;
    }

    public static ace E(Comparator comparator) {
        if (ebe.b != comparator) {
            f6e f6eVar = z7e.n;
            return new ace(qbe.w, comparator);
        }
        return ace.y;
    }

    @Override
    public final x9e descendingSet() {
        ace aceVar = this.w;
        if (aceVar == null) {
            ace aceVar2 = (ace) this;
            Comparator reverseOrder = Collections.reverseOrder(aceVar2.s);
            if (aceVar2.isEmpty()) {
                aceVar = E(reverseOrder);
            } else {
                aceVar = new ace(aceVar2.x.y(), reverseOrder);
            }
            this.w = aceVar;
            aceVar.w = this;
        }
        return aceVar;
    }

    @Override
    public final ace subSet(Object obj, boolean z, Object obj2, boolean z2) {
        obj.getClass();
        obj2.getClass();
        if (this.s.compare(obj, obj2) <= 0) {
            ace aceVar = (ace) this;
            ace H = aceVar.H(aceVar.G(obj, z), aceVar.x.size());
            return H.H(0, H.F(obj2, z2));
        }
        ce8.d();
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
        ace aceVar = (ace) this;
        return aceVar.H(0, aceVar.F(obj, false));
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
        ace aceVar = (ace) this;
        return aceVar.H(aceVar.G(obj, true), aceVar.x.size());
    }

    @Override
    public final NavigableSet headSet(Object obj, boolean z) {
        obj.getClass();
        ace aceVar = (ace) this;
        return aceVar.H(0, aceVar.F(obj, z));
    }

    @Override
    public final NavigableSet tailSet(Object obj, boolean z) {
        obj.getClass();
        ace aceVar = (ace) this;
        return aceVar.H(aceVar.G(obj, z), aceVar.x.size());
    }
}
