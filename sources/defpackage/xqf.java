package defpackage;

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
public final class xqf extends sof implements RandomAccess, zqf {
    public final List b;

    static {
        new xqf();
    }

    public xqf(int i) {
        super(true);
        ArrayList arrayList = new ArrayList(i);
        this.b = arrayList;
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
        if (collection instanceof zqf) {
            collection = ((zqf) collection).zzh();
        }
        boolean addAll = this.b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override
    public final Object b(int i) {
        return this.b.get(i);
    }

    @Override
    public final void clear() {
        h();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override
    public final String get(int i) {
        String str;
        List list = this.b;
        Object obj = list.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof epf) {
            epf epfVar = (epf) obj;
            Charset charset = lqf.a;
            if (epfVar.j() == 0) {
                str = "";
            } else {
                str = new String(epfVar.b, 0, epfVar.j(), charset);
            }
            int j = epfVar.j();
            byte[] bArr = epfVar.b;
            psf.a.getClass();
            if (wmd.b(j, bArr)) {
                list.set(i, str);
            }
            return str;
        }
        byte[] bArr2 = (byte[]) obj;
        String str2 = new String(bArr2, lqf.a);
        wmd wmdVar = psf.a;
        int length = bArr2.length;
        wmdVar.getClass();
        if (wmd.b(length, bArr2)) {
            list.set(i, str2);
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
        if (remove instanceof epf) {
            epf epfVar = (epf) remove;
            Charset charset = lqf.a;
            if (epfVar.j() == 0) {
                return "";
            }
            return new String(epfVar.b, 0, epfVar.j(), charset);
        }
        return new String((byte[]) remove, lqf.a);
    }

    @Override
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof epf) {
            epf epfVar = (epf) obj2;
            Charset charset = lqf.a;
            if (epfVar.j() == 0) {
                return "";
            }
            return new String(epfVar.b, 0, epfVar.j(), charset);
        }
        return new String((byte[]) obj2, lqf.a);
    }

    @Override
    public final int size() {
        return this.b.size();
    }

    @Override
    public final zqf zzd() {
        if (this.a) {
            return new lsf(this);
        }
        return this;
    }

    @Override
    public final kqf zzg(int i) {
        List list = this.b;
        if (i >= list.size()) {
            ArrayList arrayList = new ArrayList(i);
            arrayList.addAll(list);
            return new xqf(arrayList);
        }
        zf8.d();
        return null;
    }

    @Override
    public final List zzh() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    public xqf(ArrayList arrayList) {
        super(true);
        this.b = arrayList;
    }

    public xqf() {
        super(false);
        this.b = Collections.EMPTY_LIST;
    }

    @Override
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
