package defpackage;

import j$.util.Map;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
public abstract class ymd implements Map, Serializable, j$.util.Map {
    public final byte a;
    public transient AbstractCollection b;
    public transient AbstractCollection c;
    public transient AbstractCollection d;

    public ymd(byte b) {
        this.a = b;
    }

    public static void b(java.util.Set r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ymd.b(java.util.Set):void");
    }

    @Override
    public final void clear() {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            case 3:
                throw new UnsupportedOperationException();
            case 4:
                throw new UnsupportedOperationException();
            case 5:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override
    public final Object compute(Object obj, BiFunction biFunction) {
        byte b = this.a;
        return Map.CC.$default$compute(this, obj, biFunction);
    }

    @Override
    public final Object computeIfAbsent(Object obj, Function function) {
        byte b = this.a;
        return Map.CC.$default$computeIfAbsent(this, obj, function);
    }

    @Override
    public final Object computeIfPresent(Object obj, BiFunction biFunction) {
        byte b = this.a;
        return Map.CC.$default$computeIfPresent(this, obj, biFunction);
    }

    @Override
    public final boolean containsKey(Object obj) {
        switch (this.a) {
            case 0:
                if (get(obj) != null) {
                    return true;
                }
                return false;
            case 1:
                if (get(obj) != null) {
                    return true;
                }
                return false;
            case 2:
                if (get(obj) != null) {
                    return true;
                }
                return false;
            case 3:
                if (get(obj) != null) {
                    return true;
                }
                return false;
            case 4:
                if (get(obj) != null) {
                    return true;
                }
                return false;
            case 5:
                if (get(obj) != null) {
                    return true;
                }
                return false;
            default:
                if (get(obj) != null) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final boolean containsValue(Object obj) {
        switch (this.a) {
            case 0:
                lod lodVar = (lod) this.d;
                if (lodVar == null) {
                    ood oodVar = (ood) this;
                    lod lodVar2 = new lod(1, oodVar.h, oodVar.f);
                    this.d = lodVar2;
                    lodVar = lodVar2;
                }
                return lodVar.contains(obj);
            case 1:
                bud budVar = (bud) this.d;
                if (budVar == null) {
                    bud budVar2 = new bud(1, ((eud) this).e);
                    this.d = budVar2;
                    budVar = budVar2;
                }
                return budVar.contains(obj);
            case 2:
                rvd rvdVar = (rvd) this.d;
                if (rvdVar == null) {
                    rvd rvdVar2 = new rvd(1, ((xvd) this).e);
                    this.d = rvdVar2;
                    rvdVar = rvdVar2;
                }
                return rvdVar.contains(obj);
            case 3:
                cyd cydVar = (cyd) this.d;
                if (cydVar == null) {
                    iyd iydVar = (iyd) this;
                    cyd cydVar2 = new cyd(1, iydVar.h, iydVar.f);
                    this.d = cydVar2;
                    cydVar = cydVar2;
                }
                return cydVar.contains(obj);
            case 4:
                kme kmeVar = (kme) this.d;
                if (kmeVar == null) {
                    qme qmeVar = (qme) this;
                    kme kmeVar2 = new kme(1, qmeVar.h, qmeVar.f);
                    this.d = kmeVar2;
                    kmeVar = kmeVar2;
                }
                return kmeVar.contains(obj);
            case 5:
                jxf jxfVar = (jxf) this.d;
                if (jxfVar == null) {
                    jxf jxfVar2 = new jxf(1, ((qxf) this).e);
                    this.d = jxfVar2;
                    jxfVar = jxfVar2;
                }
                return jxfVar.contains(obj);
            default:
                lld lldVar = (lld) this.d;
                if (lldVar == null) {
                    lld lldVar2 = new lld(1, ((vld) this).e);
                    this.d = lldVar2;
                    lldVar = lldVar2;
                }
                return lldVar.contains(obj);
        }
    }

    @Override
    public final Set entrySet() {
        switch (this.a) {
            case 0:
                eod eodVar = (eod) this.b;
                if (eodVar == null) {
                    ood oodVar = (ood) this;
                    eod eodVar2 = new eod(oodVar, oodVar.f, oodVar.h);
                    this.b = eodVar2;
                    return eodVar2;
                }
                return eodVar;
            case 1:
                utd utdVar = (utd) this.b;
                if (utdVar == null) {
                    eud eudVar = (eud) this;
                    utd utdVar2 = new utd(eudVar, eudVar.e);
                    this.b = utdVar2;
                    return utdVar2;
                }
                return utdVar;
            case 2:
                ivd ivdVar = (ivd) this.b;
                if (ivdVar == null) {
                    xvd xvdVar = (xvd) this;
                    ivd ivdVar2 = new ivd(xvdVar, xvdVar.e);
                    this.b = ivdVar2;
                    return ivdVar2;
                }
                return ivdVar;
            case 3:
                sxd sxdVar = (sxd) this.b;
                if (sxdVar == null) {
                    iyd iydVar = (iyd) this;
                    sxd sxdVar2 = new sxd(iydVar, iydVar.f, iydVar.h);
                    this.b = sxdVar2;
                    return sxdVar2;
                }
                return sxdVar;
            case 4:
                lle lleVar = (lle) this.b;
                if (lleVar == null) {
                    qme qmeVar = (qme) this;
                    lle lleVar2 = new lle(qmeVar, qmeVar.f, qmeVar.h);
                    this.b = lleVar2;
                    return lleVar2;
                }
                return lleVar;
            case 5:
                lwf lwfVar = (lwf) this.b;
                if (lwfVar == null) {
                    qxf qxfVar = (qxf) this;
                    lwf lwfVar2 = new lwf(qxfVar, qxfVar.e);
                    this.b = lwfVar2;
                    return lwfVar2;
                }
                return lwfVar;
            default:
                vkd vkdVar = (vkd) this.b;
                if (vkdVar == null) {
                    vld vldVar = (vld) this;
                    vkd vkdVar2 = new vkd(vldVar, vldVar.e);
                    this.b = vkdVar2;
                    return vkdVar2;
                }
                return vkdVar;
        }
    }

    @Override
    public final boolean equals(Object obj) {
        switch (this.a) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof java.util.Map)) {
                    return false;
                }
                return entrySet().equals(((java.util.Map) obj).entrySet());
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof java.util.Map)) {
                    return false;
                }
                return entrySet().equals(((java.util.Map) obj).entrySet());
            case 2:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof java.util.Map)) {
                    return false;
                }
                return entrySet().equals(((java.util.Map) obj).entrySet());
            case 3:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof java.util.Map)) {
                    return false;
                }
                return entrySet().equals(((java.util.Map) obj).entrySet());
            case 4:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof java.util.Map)) {
                    return false;
                }
                return entrySet().equals(((java.util.Map) obj).entrySet());
            case 5:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof java.util.Map)) {
                    return false;
                }
                return entrySet().equals(((java.util.Map) obj).entrySet());
            default:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof java.util.Map)) {
                    return false;
                }
                return entrySet().equals(((java.util.Map) obj).entrySet());
        }
    }

    @Override
    public final void forEach(BiConsumer biConsumer) {
        byte b = this.a;
        Map.CC.$default$forEach(this, biConsumer);
    }

    @Override
    public abstract Object get(Object obj);

    @Override
    public final Object getOrDefault(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Object obj3 = get(obj);
                if (obj3 != null) {
                    return obj3;
                }
                return obj2;
            case 1:
                Object obj4 = get(obj);
                if (obj4 != null) {
                    return obj4;
                }
                return obj2;
            case 2:
                Object obj5 = get(obj);
                if (obj5 != null) {
                    return obj5;
                }
                return obj2;
            case 3:
                Object obj6 = get(obj);
                if (obj6 != null) {
                    return obj6;
                }
                return obj2;
            case 4:
                Object obj7 = get(obj);
                if (obj7 != null) {
                    return obj7;
                }
                return obj2;
            case 5:
                Object obj8 = get(obj);
                if (obj8 != null) {
                    return obj8;
                }
                return obj2;
            default:
                Object obj9 = get(obj);
                if (obj9 != null) {
                    return obj9;
                }
                return obj2;
        }
    }

    @Override
    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        switch (this.a) {
            case 0:
                eod eodVar = (eod) this.b;
                if (eodVar == null) {
                    ood oodVar = (ood) this;
                    eod eodVar2 = new eod(oodVar, oodVar.f, oodVar.h);
                    this.b = eodVar2;
                    eodVar = eodVar2;
                }
                int i8 = 0;
                for (Object obj : eodVar) {
                    if (obj != null) {
                        i = obj.hashCode();
                    } else {
                        i = 0;
                    }
                    i8 += i;
                }
                return i8;
            case 1:
                utd utdVar = (utd) this.b;
                if (utdVar == null) {
                    eud eudVar = (eud) this;
                    utd utdVar2 = new utd(eudVar, eudVar.e);
                    this.b = utdVar2;
                    utdVar = utdVar2;
                }
                int i9 = 0;
                for (Object obj2 : utdVar) {
                    if (obj2 != null) {
                        i2 = obj2.hashCode();
                    } else {
                        i2 = 0;
                    }
                    i9 += i2;
                }
                return i9;
            case 2:
                ivd ivdVar = (ivd) this.b;
                if (ivdVar == null) {
                    xvd xvdVar = (xvd) this;
                    ivd ivdVar2 = new ivd(xvdVar, xvdVar.e);
                    this.b = ivdVar2;
                    ivdVar = ivdVar2;
                }
                int i10 = 0;
                for (Object obj3 : ivdVar) {
                    if (obj3 != null) {
                        i3 = obj3.hashCode();
                    } else {
                        i3 = 0;
                    }
                    i10 += i3;
                }
                return i10;
            case 3:
                sxd sxdVar = (sxd) this.b;
                if (sxdVar == null) {
                    iyd iydVar = (iyd) this;
                    sxd sxdVar2 = new sxd(iydVar, iydVar.f, iydVar.h);
                    this.b = sxdVar2;
                    sxdVar = sxdVar2;
                }
                int i11 = 0;
                for (Object obj4 : sxdVar) {
                    if (obj4 != null) {
                        i4 = obj4.hashCode();
                    } else {
                        i4 = 0;
                    }
                    i11 += i4;
                }
                return i11;
            case 4:
                lle lleVar = (lle) this.b;
                if (lleVar == null) {
                    qme qmeVar = (qme) this;
                    lle lleVar2 = new lle(qmeVar, qmeVar.f, qmeVar.h);
                    this.b = lleVar2;
                    lleVar = lleVar2;
                }
                int i12 = 0;
                for (Object obj5 : lleVar) {
                    if (obj5 != null) {
                        i5 = obj5.hashCode();
                    } else {
                        i5 = 0;
                    }
                    i12 += i5;
                }
                return i12;
            case 5:
                lwf lwfVar = (lwf) this.b;
                if (lwfVar == null) {
                    qxf qxfVar = (qxf) this;
                    lwf lwfVar2 = new lwf(qxfVar, qxfVar.e);
                    this.b = lwfVar2;
                    lwfVar = lwfVar2;
                }
                int i13 = 0;
                for (Object obj6 : lwfVar) {
                    if (obj6 != null) {
                        i6 = obj6.hashCode();
                    } else {
                        i6 = 0;
                    }
                    i13 += i6;
                }
                return i13;
            default:
                vkd vkdVar = (vkd) this.b;
                if (vkdVar == null) {
                    vld vldVar = (vld) this;
                    vkd vkdVar2 = new vkd(vldVar, vldVar.e);
                    this.b = vkdVar2;
                    vkdVar = vkdVar2;
                }
                int i14 = 0;
                for (Object obj7 : vkdVar) {
                    if (obj7 != null) {
                        i7 = obj7.hashCode();
                    } else {
                        i7 = 0;
                    }
                    i14 += i7;
                }
                return i14;
        }
    }

    @Override
    public final boolean isEmpty() {
        switch (this.a) {
            case 0:
                if (((ood) this).size() == 0) {
                    return true;
                }
                return false;
            case 1:
            case 2:
            case 5:
            default:
                return false;
            case 3:
                if (((iyd) this).size() == 0) {
                    return true;
                }
                return false;
            case 4:
                if (((qme) this).size() == 0) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final Set keySet() {
        switch (this.a) {
            case 0:
                god godVar = (god) this.c;
                if (godVar == null) {
                    ood oodVar = (ood) this;
                    god godVar2 = new god(oodVar, new lod(0, oodVar.h, oodVar.f));
                    this.c = godVar2;
                    return godVar2;
                }
                return godVar;
            case 1:
                ytd ytdVar = (ytd) this.c;
                if (ytdVar == null) {
                    eud eudVar = (eud) this;
                    ytd ytdVar2 = new ytd(eudVar, new bud(0, eudVar.e));
                    this.c = ytdVar2;
                    return ytdVar2;
                }
                return ytdVar;
            case 2:
                nvd nvdVar = (nvd) this.c;
                if (nvdVar == null) {
                    xvd xvdVar = (xvd) this;
                    nvd nvdVar2 = new nvd(xvdVar, new rvd(0, xvdVar.e));
                    this.c = nvdVar2;
                    return nvdVar2;
                }
                return nvdVar;
            case 3:
                yxd yxdVar = (yxd) this.c;
                if (yxdVar == null) {
                    iyd iydVar = (iyd) this;
                    yxd yxdVar2 = new yxd(iydVar, new cyd(0, iydVar.h, iydVar.f));
                    this.c = yxdVar2;
                    return yxdVar2;
                }
                return yxdVar;
            case 4:
                eme emeVar = (eme) this.c;
                if (emeVar == null) {
                    qme qmeVar = (qme) this;
                    eme emeVar2 = new eme(qmeVar, new kme(0, qmeVar.h, qmeVar.f));
                    this.c = emeVar2;
                    return emeVar2;
                }
                return emeVar;
            case 5:
                axf axfVar = (axf) this.c;
                if (axfVar == null) {
                    qxf qxfVar = (qxf) this;
                    axf axfVar2 = new axf(qxfVar, new jxf(0, qxfVar.e));
                    this.c = axfVar2;
                    return axfVar2;
                }
                return axfVar;
            default:
                jld jldVar = (jld) this.c;
                if (jldVar == null) {
                    vld vldVar = (vld) this;
                    jld jldVar2 = new jld(vldVar, new lld(0, vldVar.e));
                    this.c = jldVar2;
                    return jldVar2;
                }
                return jldVar;
        }
    }

    @Override
    public final Object merge(Object obj, Object obj2, BiFunction biFunction) {
        byte b = this.a;
        return Map.CC.$default$merge(this, obj, obj2, biFunction);
    }

    @Override
    public final Object put(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            case 3:
                throw new UnsupportedOperationException();
            case 4:
                throw new UnsupportedOperationException();
            case 5:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override
    public final void putAll(java.util.Map map) {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            case 3:
                throw new UnsupportedOperationException();
            case 4:
                throw new UnsupportedOperationException();
            case 5:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override
    public final Object putIfAbsent(Object obj, Object obj2) {
        byte b = this.a;
        return Map.CC.$default$putIfAbsent(this, obj, obj2);
    }

    @Override
    public final Object remove(Object obj) {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            case 3:
                throw new UnsupportedOperationException();
            case 4:
                throw new UnsupportedOperationException();
            case 5:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override
    public final Object replace(Object obj, Object obj2) {
        byte b = this.a;
        return Map.CC.$default$replace(this, obj, obj2);
    }

    @Override
    public final void replaceAll(BiFunction biFunction) {
        byte b = this.a;
        Map.CC.$default$replaceAll(this, biFunction);
    }

    public final String toString() {
        boolean z = true;
        switch (this.a) {
            case 0:
                int i = ((ood) this).h;
                if (i >= 0) {
                    StringBuilder sb = new StringBuilder((int) Math.min(i << 3, 1073741824L));
                    sb.append('{');
                    Iterator it = ((eod) entrySet()).iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (!z) {
                            sb.append(", ");
                        }
                        sb.append(entry.getKey());
                        sb.append('=');
                        sb.append(entry.getValue());
                        z = false;
                    }
                    sb.append('}');
                    return sb.toString();
                }
                gi6.j(ps9.j(i, "size cannot be negative but was: "));
                return null;
            case 1:
                StringBuilder sb2 = new StringBuilder((int) 8);
                sb2.append('{');
                Iterator it2 = ((utd) entrySet()).iterator();
                while (it2.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it2.next();
                    if (!z) {
                        sb2.append(", ");
                    }
                    sb2.append(entry2.getKey());
                    sb2.append('=');
                    sb2.append(entry2.getValue());
                    z = false;
                }
                sb2.append('}');
                return sb2.toString();
            case 2:
                StringBuilder sb3 = new StringBuilder((int) 8);
                sb3.append('{');
                Iterator it3 = ((ivd) entrySet()).iterator();
                while (it3.hasNext()) {
                    Map.Entry entry3 = (Map.Entry) it3.next();
                    if (!z) {
                        sb3.append(", ");
                    }
                    sb3.append(entry3.getKey());
                    sb3.append('=');
                    sb3.append(entry3.getValue());
                    z = false;
                }
                sb3.append('}');
                return sb3.toString();
            case 3:
                int i2 = ((iyd) this).h;
                if (i2 >= 0) {
                    StringBuilder sb4 = new StringBuilder((int) Math.min(i2 << 3, 1073741824L));
                    sb4.append('{');
                    Iterator it4 = ((sxd) entrySet()).iterator();
                    while (it4.hasNext()) {
                        Map.Entry entry4 = (Map.Entry) it4.next();
                        if (!z) {
                            sb4.append(", ");
                        }
                        sb4.append(entry4.getKey());
                        sb4.append('=');
                        sb4.append(entry4.getValue());
                        z = false;
                    }
                    sb4.append('}');
                    return sb4.toString();
                }
                gi6.j(ps9.j(i2, "size cannot be negative but was: "));
                return null;
            case 4:
                int i3 = ((qme) this).h;
                if (i3 >= 0) {
                    StringBuilder sb5 = new StringBuilder((int) Math.min(i3 << 3, 1073741824L));
                    sb5.append('{');
                    Iterator it5 = ((lle) entrySet()).iterator();
                    while (it5.hasNext()) {
                        Map.Entry entry5 = (Map.Entry) it5.next();
                        if (!z) {
                            sb5.append(", ");
                        }
                        sb5.append(entry5.getKey());
                        sb5.append('=');
                        sb5.append(entry5.getValue());
                        z = false;
                    }
                    sb5.append('}');
                    return sb5.toString();
                }
                gi6.j(ps9.j(i3, "size cannot be negative but was: "));
                return null;
            case 5:
                StringBuilder sb6 = new StringBuilder((int) 8);
                sb6.append('{');
                Iterator it6 = ((lwf) entrySet()).iterator();
                while (it6.hasNext()) {
                    Map.Entry entry6 = (Map.Entry) it6.next();
                    if (!z) {
                        sb6.append(", ");
                    }
                    sb6.append(entry6.getKey());
                    sb6.append('=');
                    sb6.append(entry6.getValue());
                    z = false;
                }
                sb6.append('}');
                return sb6.toString();
            default:
                StringBuilder sb7 = new StringBuilder((int) 8);
                sb7.append('{');
                Iterator it7 = ((vkd) entrySet()).iterator();
                while (it7.hasNext()) {
                    Map.Entry entry7 = (Map.Entry) it7.next();
                    if (!z) {
                        sb7.append(", ");
                    }
                    sb7.append(entry7.getKey());
                    sb7.append('=');
                    sb7.append(entry7.getValue());
                    z = false;
                }
                sb7.append('}');
                return sb7.toString();
        }
    }

    @Override
    public final Collection values() {
        switch (this.a) {
            case 0:
                lod lodVar = (lod) this.d;
                if (lodVar == null) {
                    ood oodVar = (ood) this;
                    lod lodVar2 = new lod(1, oodVar.h, oodVar.f);
                    this.d = lodVar2;
                    return lodVar2;
                }
                return lodVar;
            case 1:
                bud budVar = (bud) this.d;
                if (budVar == null) {
                    bud budVar2 = new bud(1, ((eud) this).e);
                    this.d = budVar2;
                    return budVar2;
                }
                return budVar;
            case 2:
                rvd rvdVar = (rvd) this.d;
                if (rvdVar == null) {
                    rvd rvdVar2 = new rvd(1, ((xvd) this).e);
                    this.d = rvdVar2;
                    return rvdVar2;
                }
                return rvdVar;
            case 3:
                cyd cydVar = (cyd) this.d;
                if (cydVar == null) {
                    iyd iydVar = (iyd) this;
                    cyd cydVar2 = new cyd(1, iydVar.h, iydVar.f);
                    this.d = cydVar2;
                    return cydVar2;
                }
                return cydVar;
            case 4:
                kme kmeVar = (kme) this.d;
                if (kmeVar == null) {
                    qme qmeVar = (qme) this;
                    kme kmeVar2 = new kme(1, qmeVar.h, qmeVar.f);
                    this.d = kmeVar2;
                    return kmeVar2;
                }
                return kmeVar;
            case 5:
                jxf jxfVar = (jxf) this.d;
                if (jxfVar == null) {
                    jxf jxfVar2 = new jxf(1, ((qxf) this).e);
                    this.d = jxfVar2;
                    return jxfVar2;
                }
                return jxfVar;
            default:
                lld lldVar = (lld) this.d;
                if (lldVar == null) {
                    lld lldVar2 = new lld(1, ((vld) this).e);
                    this.d = lldVar2;
                    return lldVar2;
                }
                return lldVar;
        }
    }

    @Override
    public final boolean replace(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        return Map.CC.$default$replace(this, obj, obj2, obj3);
    }

    @Override
    public final boolean remove(Object obj, Object obj2) {
        byte b = this.a;
        return Map.CC.$default$remove(this, obj, obj2);
    }
}
