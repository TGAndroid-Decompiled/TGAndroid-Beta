package defpackage;

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
public final class y0f extends woe implements n1f, RandomAccess {
    public final ArrayList b;

    static {
        new y0f(10).a = false;
    }

    public y0f(int i) {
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
        if (collection instanceof n1f) {
            collection = ((n1f) collection).zzd();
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
    public final void e(ate ateVar) {
        h();
        this.b.add(ateVar);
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
        if (obj instanceof ate) {
            ate ateVar = (ate) obj;
            Charset charset = pye.a;
            if (ateVar.i() == 0) {
                str = "";
            } else {
                str = new String(ateVar.b, ateVar.m(), ateVar.i(), charset);
            }
            int m = ateVar.m();
            byte[] bArr = ateVar.b;
            if (yaf.a.c(m, ateVar.i() + m, bArr)) {
                arrayList.set(i, str);
            }
            return str;
        }
        byte[] bArr2 = (byte[]) obj;
        String str2 = new String(bArr2, pye.a);
        if (yaf.a.c(0, bArr2.length, bArr2)) {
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
        if (remove instanceof ate) {
            ate ateVar = (ate) remove;
            Charset charset = pye.a;
            if (ateVar.i() == 0) {
                return "";
            }
            return new String(ateVar.b, ateVar.m(), ateVar.i(), charset);
        }
        return new String((byte[]) remove, pye.a);
    }

    @Override
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof ate) {
            ate ateVar = (ate) obj2;
            Charset charset = pye.a;
            if (ateVar.i() == 0) {
                return "";
            }
            return new String(ateVar.b, ateVar.m(), ateVar.i(), charset);
        }
        return new String((byte[]) obj2, pye.a);
    }

    @Override
    public final int size() {
        return this.b.size();
    }

    @Override
    public final tze zza(int i) {
        ArrayList arrayList = this.b;
        if (i >= arrayList.size()) {
            ArrayList arrayList2 = new ArrayList(i);
            arrayList2.addAll(arrayList);
            return new y0f(arrayList2);
        }
        ze8.d();
        return null;
    }

    @Override
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override
    public final n1f zze() {
        if (this.a) {
            return new caf(this);
        }
        return this;
    }

    public y0f(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
