package defpackage;

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
public final class z0f extends xoe implements o1f, RandomAccess {
    public final ArrayList b;

    static {
        new z0f(10).a = false;
    }

    public z0f(int i) {
        this(new ArrayList(i));
    }

    @Override
    public final void add(int i, Object obj) {
        h();
        this.b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override
    public final boolean addAll(int i, Collection collection) {
        h();
        if (collection instanceof o1f) {
            collection = ((o1f) collection).zzd();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override
    public final void clear() {
        h();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override
    public final Object d(int i) {
        return this.b.get(i);
    }

    @Override
    public final void e(bte bteVar) {
        h();
        this.b.add(bteVar);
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
        if (obj instanceof bte) {
            bte bteVar = (bte) obj;
            Charset charset = qye.a;
            if (bteVar.i() == 0) {
                str = "";
            } else {
                str = new String(bteVar.b, bteVar.m(), bteVar.i(), charset);
            }
            int m = bteVar.m();
            byte[] bArr = bteVar.b;
            if (zaf.a.c(m, bteVar.i() + m, bArr)) {
                arrayList.set(i, str);
            }
            return str;
        }
        byte[] bArr2 = (byte[]) obj;
        String str2 = new String(bArr2, qye.a);
        if (zaf.a.c(0, bArr2.length, bArr2)) {
            arrayList.set(i, str2);
        }
        return str2;
    }

    @Override
    public final Object remove(int i) {
        h();
        Object remove = this.b.remove(i);
        ((AbstractList) this).modCount++;
        if (remove instanceof String) {
            return (String) remove;
        }
        if (remove instanceof bte) {
            bte bteVar = (bte) remove;
            Charset charset = qye.a;
            if (bteVar.i() == 0) {
                return "";
            }
            return new String(bteVar.b, bteVar.m(), bteVar.i(), charset);
        }
        return new String((byte[]) remove, qye.a);
    }

    @Override
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof bte) {
            bte bteVar = (bte) obj2;
            Charset charset = qye.a;
            if (bteVar.i() == 0) {
                return "";
            }
            return new String(bteVar.b, bteVar.m(), bteVar.i(), charset);
        }
        return new String((byte[]) obj2, qye.a);
    }

    @Override
    public final int size() {
        return this.b.size();
    }

    @Override
    public final uze zza(int i) {
        ArrayList arrayList = this.b;
        if (i >= arrayList.size()) {
            ArrayList arrayList2 = new ArrayList(i);
            arrayList2.addAll(arrayList);
            return new z0f(arrayList2);
        }
        af8.d();
        return null;
    }

    @Override
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override
    public final o1f zze() {
        if (this.a) {
            return new daf(this);
        }
        return this;
    }

    public z0f(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
