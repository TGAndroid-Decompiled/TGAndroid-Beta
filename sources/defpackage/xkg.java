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
public abstract class xkg implements Map, Serializable, j$.util.Map {
    public final byte a;
    public transient AbstractCollection b;
    public transient AbstractCollection c;
    public transient AbstractCollection d;

    public xkg(byte b) {
        this.a = b;
    }

    public static void b(java.util.Set r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xkg.b(java.util.Set):void");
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
                kmg kmgVar = (kmg) this.d;
                if (kmgVar == null) {
                    nmg nmgVar = (nmg) this;
                    kmg kmgVar2 = new kmg(1, nmgVar.h, nmgVar.f);
                    this.d = kmgVar2;
                    kmgVar = kmgVar2;
                }
                return kmgVar.contains(obj);
            case 1:
                yrg yrgVar = (yrg) this.d;
                if (yrgVar == null) {
                    yrg yrgVar2 = new yrg(1, ((bsg) this).e);
                    this.d = yrgVar2;
                    yrgVar = yrgVar2;
                }
                return yrgVar.contains(obj);
            case 2:
                ptg ptgVar = (ptg) this.d;
                if (ptgVar == null) {
                    ptg ptgVar2 = new ptg(1, ((vtg) this).e);
                    this.d = ptgVar2;
                    ptgVar = ptgVar2;
                }
                return ptgVar.contains(obj);
            case 3:
                zvg zvgVar = (zvg) this.d;
                if (zvgVar == null) {
                    fwg fwgVar = (fwg) this;
                    zvg zvgVar2 = new zvg(1, fwgVar.h, fwgVar.f);
                    this.d = zvgVar2;
                    zvgVar = zvgVar2;
                }
                return zvgVar.contains(obj);
            case 4:
                ekh ekhVar = (ekh) this.d;
                if (ekhVar == null) {
                    kkh kkhVar = (kkh) this;
                    ekh ekhVar2 = new ekh(1, kkhVar.h, kkhVar.f);
                    this.d = ekhVar2;
                    ekhVar = ekhVar2;
                }
                return ekhVar.contains(obj);
            case 5:
                yui yuiVar = (yui) this.d;
                if (yuiVar == null) {
                    yui yuiVar2 = new yui(1, ((fvi) this).e);
                    this.d = yuiVar2;
                    yuiVar = yuiVar2;
                }
                return yuiVar.contains(obj);
            default:
                njg njgVar = (njg) this.d;
                if (njgVar == null) {
                    njg njgVar2 = new njg(1, ((wjg) this).e);
                    this.d = njgVar2;
                    njgVar = njgVar2;
                }
                return njgVar.contains(obj);
        }
    }

    @Override
    public final Set entrySet() {
        switch (this.a) {
            case 0:
                dmg dmgVar = (dmg) this.b;
                if (dmgVar == null) {
                    nmg nmgVar = (nmg) this;
                    dmg dmgVar2 = new dmg(nmgVar, nmgVar.f, nmgVar.h);
                    this.b = dmgVar2;
                    return dmgVar2;
                }
                return dmgVar;
            case 1:
                rrg rrgVar = (rrg) this.b;
                if (rrgVar == null) {
                    bsg bsgVar = (bsg) this;
                    rrg rrgVar2 = new rrg(bsgVar, bsgVar.e);
                    this.b = rrgVar2;
                    return rrgVar2;
                }
                return rrgVar;
            case 2:
                gtg gtgVar = (gtg) this.b;
                if (gtgVar == null) {
                    vtg vtgVar = (vtg) this;
                    gtg gtgVar2 = new gtg(vtgVar, vtgVar.e);
                    this.b = gtgVar2;
                    return gtgVar2;
                }
                return gtgVar;
            case 3:
                qvg qvgVar = (qvg) this.b;
                if (qvgVar == null) {
                    fwg fwgVar = (fwg) this;
                    qvg qvgVar2 = new qvg(fwgVar, fwgVar.f, fwgVar.h);
                    this.b = qvgVar2;
                    return qvgVar2;
                }
                return qvgVar;
            case 4:
                gjh gjhVar = (gjh) this.b;
                if (gjhVar == null) {
                    kkh kkhVar = (kkh) this;
                    gjh gjhVar2 = new gjh(kkhVar, kkhVar.f, kkhVar.h);
                    this.b = gjhVar2;
                    return gjhVar2;
                }
                return gjhVar;
            case 5:
                aui auiVar = (aui) this.b;
                if (auiVar == null) {
                    fvi fviVar = (fvi) this;
                    aui auiVar2 = new aui(fviVar, fviVar.e);
                    this.b = auiVar2;
                    return auiVar2;
                }
                return auiVar;
            default:
                xig xigVar = (xig) this.b;
                if (xigVar == null) {
                    wjg wjgVar = (wjg) this;
                    xig xigVar2 = new xig(wjgVar, wjgVar.e);
                    this.b = xigVar2;
                    return xigVar2;
                }
                return xigVar;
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
                dmg dmgVar = (dmg) this.b;
                if (dmgVar == null) {
                    nmg nmgVar = (nmg) this;
                    dmg dmgVar2 = new dmg(nmgVar, nmgVar.f, nmgVar.h);
                    this.b = dmgVar2;
                    dmgVar = dmgVar2;
                }
                int i8 = 0;
                for (Object obj : dmgVar) {
                    if (obj != null) {
                        i = obj.hashCode();
                    } else {
                        i = 0;
                    }
                    i8 += i;
                }
                return i8;
            case 1:
                rrg rrgVar = (rrg) this.b;
                if (rrgVar == null) {
                    bsg bsgVar = (bsg) this;
                    rrg rrgVar2 = new rrg(bsgVar, bsgVar.e);
                    this.b = rrgVar2;
                    rrgVar = rrgVar2;
                }
                int i9 = 0;
                for (Object obj2 : rrgVar) {
                    if (obj2 != null) {
                        i2 = obj2.hashCode();
                    } else {
                        i2 = 0;
                    }
                    i9 += i2;
                }
                return i9;
            case 2:
                gtg gtgVar = (gtg) this.b;
                if (gtgVar == null) {
                    vtg vtgVar = (vtg) this;
                    gtg gtgVar2 = new gtg(vtgVar, vtgVar.e);
                    this.b = gtgVar2;
                    gtgVar = gtgVar2;
                }
                int i10 = 0;
                for (Object obj3 : gtgVar) {
                    if (obj3 != null) {
                        i3 = obj3.hashCode();
                    } else {
                        i3 = 0;
                    }
                    i10 += i3;
                }
                return i10;
            case 3:
                qvg qvgVar = (qvg) this.b;
                if (qvgVar == null) {
                    fwg fwgVar = (fwg) this;
                    qvg qvgVar2 = new qvg(fwgVar, fwgVar.f, fwgVar.h);
                    this.b = qvgVar2;
                    qvgVar = qvgVar2;
                }
                int i11 = 0;
                for (Object obj4 : qvgVar) {
                    if (obj4 != null) {
                        i4 = obj4.hashCode();
                    } else {
                        i4 = 0;
                    }
                    i11 += i4;
                }
                return i11;
            case 4:
                gjh gjhVar = (gjh) this.b;
                if (gjhVar == null) {
                    kkh kkhVar = (kkh) this;
                    gjh gjhVar2 = new gjh(kkhVar, kkhVar.f, kkhVar.h);
                    this.b = gjhVar2;
                    gjhVar = gjhVar2;
                }
                int i12 = 0;
                for (Object obj5 : gjhVar) {
                    if (obj5 != null) {
                        i5 = obj5.hashCode();
                    } else {
                        i5 = 0;
                    }
                    i12 += i5;
                }
                return i12;
            case 5:
                aui auiVar = (aui) this.b;
                if (auiVar == null) {
                    fvi fviVar = (fvi) this;
                    aui auiVar2 = new aui(fviVar, fviVar.e);
                    this.b = auiVar2;
                    auiVar = auiVar2;
                }
                int i13 = 0;
                for (Object obj6 : auiVar) {
                    if (obj6 != null) {
                        i6 = obj6.hashCode();
                    } else {
                        i6 = 0;
                    }
                    i13 += i6;
                }
                return i13;
            default:
                xig xigVar = (xig) this.b;
                if (xigVar == null) {
                    wjg wjgVar = (wjg) this;
                    xig xigVar2 = new xig(wjgVar, wjgVar.e);
                    this.b = xigVar2;
                    xigVar = xigVar2;
                }
                int i14 = 0;
                for (Object obj7 : xigVar) {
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
                if (((nmg) this).size() == 0) {
                    return true;
                }
                return false;
            case 1:
            case 2:
            case 5:
            default:
                return false;
            case 3:
                if (((fwg) this).size() == 0) {
                    return true;
                }
                return false;
            case 4:
                if (((kkh) this).size() == 0) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final Set keySet() {
        switch (this.a) {
            case 0:
                gmg gmgVar = (gmg) this.c;
                if (gmgVar == null) {
                    nmg nmgVar = (nmg) this;
                    gmg gmgVar2 = new gmg(nmgVar, new kmg(0, nmgVar.h, nmgVar.f));
                    this.c = gmgVar2;
                    return gmgVar2;
                }
                return gmgVar;
            case 1:
                vrg vrgVar = (vrg) this.c;
                if (vrgVar == null) {
                    bsg bsgVar = (bsg) this;
                    vrg vrgVar2 = new vrg(bsgVar, new yrg(0, bsgVar.e));
                    this.c = vrgVar2;
                    return vrgVar2;
                }
                return vrgVar;
            case 2:
                ltg ltgVar = (ltg) this.c;
                if (ltgVar == null) {
                    vtg vtgVar = (vtg) this;
                    ltg ltgVar2 = new ltg(vtgVar, new ptg(0, vtgVar.e));
                    this.c = ltgVar2;
                    return ltgVar2;
                }
                return ltgVar;
            case 3:
                wvg wvgVar = (wvg) this.c;
                if (wvgVar == null) {
                    fwg fwgVar = (fwg) this;
                    wvg wvgVar2 = new wvg(fwgVar, new zvg(0, fwgVar.h, fwgVar.f));
                    this.c = wvgVar2;
                    return wvgVar2;
                }
                return wvgVar;
            case 4:
                yjh yjhVar = (yjh) this.c;
                if (yjhVar == null) {
                    kkh kkhVar = (kkh) this;
                    yjh yjhVar2 = new yjh(kkhVar, new ekh(0, kkhVar.h, kkhVar.f));
                    this.c = yjhVar2;
                    return yjhVar2;
                }
                return yjhVar;
            case 5:
                pui puiVar = (pui) this.c;
                if (puiVar == null) {
                    fvi fviVar = (fvi) this;
                    pui puiVar2 = new pui(fviVar, new yui(0, fviVar.e));
                    this.c = puiVar2;
                    return puiVar2;
                }
                return puiVar;
            default:
                ljg ljgVar = (ljg) this.c;
                if (ljgVar == null) {
                    wjg wjgVar = (wjg) this;
                    ljg ljgVar2 = new ljg(wjgVar, new njg(0, wjgVar.e));
                    this.c = ljgVar2;
                    return ljgVar2;
                }
                return ljgVar;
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
                int i = ((nmg) this).h;
                if (i >= 0) {
                    StringBuilder sb = new StringBuilder((int) Math.min(i << 3, 1073741824L));
                    sb.append('{');
                    Iterator it = ((dmg) entrySet()).iterator();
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
                qf6.j(loa.k(i, "size cannot be negative but was: "));
                return null;
            case 1:
                StringBuilder sb2 = new StringBuilder((int) 8);
                sb2.append('{');
                Iterator it2 = ((rrg) entrySet()).iterator();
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
                Iterator it3 = ((gtg) entrySet()).iterator();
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
                int i2 = ((fwg) this).h;
                if (i2 >= 0) {
                    StringBuilder sb4 = new StringBuilder((int) Math.min(i2 << 3, 1073741824L));
                    sb4.append('{');
                    Iterator it4 = ((qvg) entrySet()).iterator();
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
                qf6.j(loa.k(i2, "size cannot be negative but was: "));
                return null;
            case 4:
                int i3 = ((kkh) this).h;
                if (i3 >= 0) {
                    StringBuilder sb5 = new StringBuilder((int) Math.min(i3 << 3, 1073741824L));
                    sb5.append('{');
                    Iterator it5 = ((gjh) entrySet()).iterator();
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
                qf6.j(loa.k(i3, "size cannot be negative but was: "));
                return null;
            case 5:
                StringBuilder sb6 = new StringBuilder((int) 8);
                sb6.append('{');
                Iterator it6 = ((aui) entrySet()).iterator();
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
                Iterator it7 = ((xig) entrySet()).iterator();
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
                kmg kmgVar = (kmg) this.d;
                if (kmgVar == null) {
                    nmg nmgVar = (nmg) this;
                    kmg kmgVar2 = new kmg(1, nmgVar.h, nmgVar.f);
                    this.d = kmgVar2;
                    return kmgVar2;
                }
                return kmgVar;
            case 1:
                yrg yrgVar = (yrg) this.d;
                if (yrgVar == null) {
                    yrg yrgVar2 = new yrg(1, ((bsg) this).e);
                    this.d = yrgVar2;
                    return yrgVar2;
                }
                return yrgVar;
            case 2:
                ptg ptgVar = (ptg) this.d;
                if (ptgVar == null) {
                    ptg ptgVar2 = new ptg(1, ((vtg) this).e);
                    this.d = ptgVar2;
                    return ptgVar2;
                }
                return ptgVar;
            case 3:
                zvg zvgVar = (zvg) this.d;
                if (zvgVar == null) {
                    fwg fwgVar = (fwg) this;
                    zvg zvgVar2 = new zvg(1, fwgVar.h, fwgVar.f);
                    this.d = zvgVar2;
                    return zvgVar2;
                }
                return zvgVar;
            case 4:
                ekh ekhVar = (ekh) this.d;
                if (ekhVar == null) {
                    kkh kkhVar = (kkh) this;
                    ekh ekhVar2 = new ekh(1, kkhVar.h, kkhVar.f);
                    this.d = ekhVar2;
                    return ekhVar2;
                }
                return ekhVar;
            case 5:
                yui yuiVar = (yui) this.d;
                if (yuiVar == null) {
                    yui yuiVar2 = new yui(1, ((fvi) this).e);
                    this.d = yuiVar2;
                    return yuiVar2;
                }
                return yuiVar;
            default:
                njg njgVar = (njg) this.d;
                if (njgVar == null) {
                    njg njgVar2 = new njg(1, ((wjg) this).e);
                    this.d = njgVar2;
                    return njgVar2;
                }
                return njgVar;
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
