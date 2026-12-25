package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class yqf extends AbstractList implements jif, RandomAccess {
    public final uhf a;

    public yqf(uhf uhfVar) {
        this.a = uhfVar;
    }

    @Override
    public final Object e(int i) {
        return this.a.b.get(i);
    }

    @Override
    public final void f(x9f x9fVar) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override
    public final Iterator iterator() {
        n3e n3eVar = new n3e((byte) 3);
        n3eVar.b = this.a.iterator();
        return n3eVar;
    }

    @Override
    public final ListIterator listIterator(int i) {
        mqe mqeVar = new mqe((byte) 1);
        mqeVar.b = this.a.listIterator(i);
        return mqeVar;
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
    public final jif zze() {
        return this;
    }
}
