package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class xif extends AbstractList implements haf, RandomAccess {
    public final s9f a;

    public xif(s9f s9fVar) {
        this.a = s9fVar;
    }

    @Override
    public final Object e(int i) {
        return this.a.b.get(i);
    }

    @Override
    public final void f(u1f u1fVar) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override
    public final Iterator iterator() {
        jvd jvdVar = new jvd((byte) 3);
        jvdVar.b = this.a.iterator();
        return jvdVar;
    }

    @Override
    public final ListIterator listIterator(int i) {
        jie jieVar = new jie((byte) 1);
        jieVar.b = this.a.listIterator(i);
        return jieVar;
    }

    @Override
    public final int size() {
        return this.a.size();
    }

    @Override
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.a.b);
    }

    @Override
    public final haf zze() {
        return this;
    }
}
