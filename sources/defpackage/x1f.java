package defpackage;

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
public final class x1f extends wpe implements m2f, RandomAccess {
    public final ArrayList b;

    static {
        new x1f(10).a = false;
    }

    public x1f(int i) {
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
        if (collection instanceof m2f) {
            collection = ((m2f) collection).zzd();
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
    public final void e(aue aueVar) {
        h();
        this.b.add(aueVar);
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
        if (obj instanceof aue) {
            aue aueVar = (aue) obj;
            Charset charset = oze.a;
            if (aueVar.i() == 0) {
                str = "";
            } else {
                str = new String(aueVar.b, aueVar.m(), aueVar.i(), charset);
            }
            int m = aueVar.m();
            byte[] bArr = aueVar.b;
            if (zbf.a.c(m, aueVar.i() + m, bArr)) {
                arrayList.set(i, str);
            }
            return str;
        }
        byte[] bArr2 = (byte[]) obj;
        String str2 = new String(bArr2, oze.a);
        if (zbf.a.c(0, bArr2.length, bArr2)) {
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
        if (remove instanceof aue) {
            aue aueVar = (aue) remove;
            Charset charset = oze.a;
            if (aueVar.i() == 0) {
                return "";
            }
            return new String(aueVar.b, aueVar.m(), aueVar.i(), charset);
        }
        return new String((byte[]) remove, oze.a);
    }

    @Override
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof aue) {
            aue aueVar = (aue) obj2;
            Charset charset = oze.a;
            if (aueVar.i() == 0) {
                return "";
            }
            return new String(aueVar.b, aueVar.m(), aueVar.i(), charset);
        }
        return new String((byte[]) obj2, oze.a);
    }

    @Override
    public final int size() {
        return this.b.size();
    }

    @Override
    public final s0f zza(int i) {
        ArrayList arrayList = this.b;
        if (i >= arrayList.size()) {
            ArrayList arrayList2 = new ArrayList(i);
            arrayList2.addAll(arrayList);
            return new x1f(arrayList2);
        }
        zf8.d();
        return null;
    }

    @Override
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override
    public final m2f zze() {
        if (this.a) {
            return new dbf(this);
        }
        return this;
    }

    public x1f(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
