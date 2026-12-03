package defpackage;

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
public final class w1f extends vpe implements l2f, RandomAccess {
    public final ArrayList b;

    static {
        new w1f(10).a = false;
    }

    public w1f(int i) {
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
        if (collection instanceof l2f) {
            collection = ((l2f) collection).zzd();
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
    public final void e(zte zteVar) {
        h();
        this.b.add(zteVar);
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
        if (obj instanceof zte) {
            zte zteVar = (zte) obj;
            Charset charset = nze.a;
            if (zteVar.i() == 0) {
                str = "";
            } else {
                str = new String(zteVar.b, zteVar.m(), zteVar.i(), charset);
            }
            int m = zteVar.m();
            byte[] bArr = zteVar.b;
            if (ybf.a.c(m, zteVar.i() + m, bArr)) {
                arrayList.set(i, str);
            }
            return str;
        }
        byte[] bArr2 = (byte[]) obj;
        String str2 = new String(bArr2, nze.a);
        if (ybf.a.c(0, bArr2.length, bArr2)) {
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
        if (remove instanceof zte) {
            zte zteVar = (zte) remove;
            Charset charset = nze.a;
            if (zteVar.i() == 0) {
                return "";
            }
            return new String(zteVar.b, zteVar.m(), zteVar.i(), charset);
        }
        return new String((byte[]) remove, nze.a);
    }

    @Override
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof zte) {
            zte zteVar = (zte) obj2;
            Charset charset = nze.a;
            if (zteVar.i() == 0) {
                return "";
            }
            return new String(zteVar.b, zteVar.m(), zteVar.i(), charset);
        }
        return new String((byte[]) obj2, nze.a);
    }

    @Override
    public final int size() {
        return this.b.size();
    }

    @Override
    public final r0f zza(int i) {
        ArrayList arrayList = this.b;
        if (i >= arrayList.size()) {
            ArrayList arrayList2 = new ArrayList(i);
            arrayList2.addAll(arrayList);
            return new w1f(arrayList2);
        }
        yf8.d();
        return null;
    }

    @Override
    public final List zzd() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    @Override
    public final l2f zze() {
        if (this.a) {
            return new cbf(this);
        }
        return this;
    }

    public w1f(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
