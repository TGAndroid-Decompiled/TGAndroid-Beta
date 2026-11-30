package defpackage;

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
public final class wze extends une implements l0f, RandomAccess {
    public final ArrayList b;

    static {
        new wze(10).a = false;
    }

    public wze(int i) {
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
        if (collection instanceof l0f) {
            collection = ((l0f) collection).zzd();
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
    public final void e(yre yreVar) {
        h();
        this.b.add(yreVar);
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
        if (obj instanceof yre) {
            yre yreVar = (yre) obj;
            Charset charset = nxe.a;
            if (yreVar.i() == 0) {
                str = "";
            } else {
                str = new String(yreVar.b, yreVar.m(), yreVar.i(), charset);
            }
            int m = yreVar.m();
            byte[] bArr = yreVar.b;
            if (w9f.a.c(m, yreVar.i() + m, bArr)) {
                arrayList.set(i, str);
            }
            return str;
        }
        byte[] bArr2 = (byte[]) obj;
        String str2 = new String(bArr2, nxe.a);
        if (w9f.a.c(0, bArr2.length, bArr2)) {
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
        if (remove instanceof yre) {
            yre yreVar = (yre) remove;
            Charset charset = nxe.a;
            if (yreVar.i() == 0) {
                return "";
            }
            return new String(yreVar.b, yreVar.m(), yreVar.i(), charset);
        }
        return new String((byte[]) remove, nxe.a);
    }

    @Override
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof yre) {
            yre yreVar = (yre) obj2;
            Charset charset = nxe.a;
            if (yreVar.i() == 0) {
                return "";
            }
            return new String(yreVar.b, yreVar.m(), yreVar.i(), charset);
        }
        return new String((byte[]) obj2, nxe.a);
    }

    @Override
    public final int size() {
        return this.b.size();
    }

    @Override
    public final rye zza(int i) {
        ArrayList arrayList = this.b;
        if (i >= arrayList.size()) {
            ArrayList arrayList2 = new ArrayList(i);
            arrayList2.addAll(arrayList);
            return new wze(arrayList2);
        }
        vd8.d();
        return null;
    }

    @Override
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override
    public final l0f zze() {
        if (this.a) {
            return new a9f(this);
        }
        return this;
    }

    public wze(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
