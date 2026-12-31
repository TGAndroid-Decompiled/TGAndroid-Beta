package defpackage;

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
public final class y3i extends xrh implements n4i, RandomAccess {
    public final ArrayList b;

    static {
        new y3i(10).a = false;
    }

    public y3i(int i) {
        this(new ArrayList(i));
    }

    @Override
    public final void add(int i, Object obj) {
        c();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override
    public final boolean addAll(int i, Collection collection) {
        c();
        if (collection instanceof n4i) {
            collection = ((n4i) collection).zzd();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override
    public final void clear() {
        c();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override
    public final Object e(int i) {
        return this.b.get(i);
    }

    @Override
    public final void f(bwh bwhVar) {
        c();
        this.b.add(bwhVar);
        ((AbstractList) this).modCount++;
    }

    @Override
    public final Object get(int i) {
        String str;
        ArrayList arrayList = this.b;
        Object obj = arrayList.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof bwh) {
            bwh bwhVar = (bwh) obj;
            Charset charset = p1i.a;
            if (bwhVar.g() == 0) {
                str = "";
            } else {
                str = new String(bwhVar.b, bwhVar.m(), bwhVar.g(), charset);
            }
            int m = bwhVar.m();
            byte[] bArr = bwhVar.b;
            if (zdi.a.c(m, bwhVar.g() + m, bArr)) {
                arrayList.set(i, str);
            }
            return str;
        }
        byte[] bArr2 = (byte[]) obj;
        String str2 = new String(bArr2, p1i.a);
        if (zdi.a.c(0, bArr2.length, bArr2)) {
            arrayList.set(i, str2);
        }
        return str2;
    }

    @Override
    public final Object remove(int i) {
        c();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (remove instanceof bwh) {
            bwh bwhVar = (bwh) remove;
            Charset charset = p1i.a;
            if (bwhVar.g() == 0) {
                return "";
            }
            return new String(bwhVar.b, bwhVar.m(), bwhVar.g(), charset);
        }
        return new String((byte[]) remove, p1i.a);
    }

    @Override
    public final Object set(int i, Object obj) {
        c();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof bwh) {
            bwh bwhVar = (bwh) obj2;
            Charset charset = p1i.a;
            if (bwhVar.g() == 0) {
                return "";
            }
            return new String(bwhVar.b, bwhVar.m(), bwhVar.g(), charset);
        }
        return new String((byte[]) obj2, p1i.a);
    }

    @Override
    public final int size() {
        return this.b.size();
    }

    @Override
    public final u2i zza(int i) {
        ArrayList arrayList = this.b;
        if (i >= arrayList.size()) {
            ArrayList arrayList2 = new ArrayList(i);
            arrayList2.addAll(arrayList);
            return new y3i(arrayList2);
        }
        h58.d();
        return null;
    }

    @Override
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override
    public final n4i zze() {
        if (this.a) {
            return new cdi(this);
        }
        return this;
    }

    public y3i(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
