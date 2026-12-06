package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class xcf extends AbstractList implements g4f, RandomAccess {
    public final r3f a;

    public xcf(r3f r3fVar) {
        this.a = r3fVar;
    }

    @Override
    public final Object d(int i) {
        return this.a.b.get(i);
    }

    @Override
    public final void e(uve uveVar) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override
    public final Iterator iterator() {
        jpd jpdVar = new jpd((byte) 3);
        jpdVar.b = this.a.iterator();
        return jpdVar;
    }

    @Override
    public final ListIterator listIterator(int i) {
        ice iceVar = new ice((byte) 1);
        iceVar.b = this.a.listIterator(i);
        return iceVar;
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
    public final g4f zze() {
        return this;
    }
}
