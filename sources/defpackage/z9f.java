package defpackage;

import j$.util.DesugarCollections;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
public final class z9f extends AbstractList implements k1f, RandomAccess {
    public final v0f a;

    public z9f(v0f v0fVar) {
        this.a = v0fVar;
    }

    @Override
    public final Object d(int i) {
        return this.a.b.get(i);
    }

    @Override
    public final void e(xse xseVar) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final Object get(int i) {
        return (String) this.a.get(i);
    }

    @Override
    public final Iterator iterator() {
        lmd lmdVar = new lmd((byte) 3);
        lmdVar.b = this.a.iterator();
        return lmdVar;
    }

    @Override
    public final ListIterator listIterator(int i) {
        l9e l9eVar = new l9e((byte) 1);
        l9eVar.b = this.a.listIterator(i);
        return l9eVar;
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
    public final k1f zze() {
        return this;
    }
}
