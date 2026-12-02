package defpackage;

import j$.util.DesugarCollections;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
public final class yqf extends tof implements RandomAccess, arf {
    public final List b;

    static {
        new yqf();
    }

    public yqf(int i) {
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
        if (collection instanceof arf) {
            collection = ((arf) collection).zzh();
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
        if (obj instanceof fpf) {
            fpf fpfVar = (fpf) obj;
            Charset charset = mqf.a;
            if (fpfVar.j() == 0) {
                str = "";
            } else {
                str = new String(fpfVar.b, 0, fpfVar.j(), charset);
            }
            int j = fpfVar.j();
            byte[] bArr = fpfVar.b;
            qsf.a.getClass();
            if (xmd.b(j, bArr)) {
                list.set(i, str);
            }
            return str;
        }
        byte[] bArr2 = (byte[]) obj;
        String str2 = new String(bArr2, mqf.a);
        xmd xmdVar = qsf.a;
        int length = bArr2.length;
        xmdVar.getClass();
        if (xmd.b(length, bArr2)) {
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
        if (remove instanceof fpf) {
            fpf fpfVar = (fpf) remove;
            Charset charset = mqf.a;
            if (fpfVar.j() == 0) {
                return "";
            }
            return new String(fpfVar.b, 0, fpfVar.j(), charset);
        }
        return new String((byte[]) remove, mqf.a);
    }

    @Override
    public final Object set(int i, Object obj) {
        h();
        Object obj2 = this.b.set(i, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof fpf) {
            fpf fpfVar = (fpf) obj2;
            Charset charset = mqf.a;
            if (fpfVar.j() == 0) {
                return "";
            }
            return new String(fpfVar.b, 0, fpfVar.j(), charset);
        }
        return new String((byte[]) obj2, mqf.a);
    }

    @Override
    public final int size() {
        return this.b.size();
    }

    @Override
    public final arf zzd() {
        if (this.a) {
            return new msf(this);
        }
        return this;
    }

    @Override
    public final lqf zzg(int i) {
        List list = this.b;
        if (i >= list.size()) {
            ArrayList arrayList = new ArrayList(i);
            arrayList.addAll(list);
            return new yqf(arrayList);
        }
        zf8.d();
        return null;
    }

    @Override
    public final List zzh() {
        return DesugarCollections.unmodifiableList(this.b);
    }

    public yqf(ArrayList arrayList) {
        super(true);
        this.b = arrayList;
    }

    public yqf() {
        super(false);
        this.b = Collections.EMPTY_LIST;
    }

    @Override
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
