package defpackage;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
public final class wd6 implements Iterable {
    public final sd6 a;
    public final lc4 c;
    public final vd6 d;
    public boolean f;
    public final ArrayList b = new ArrayList();
    public final ArrayList e = new ArrayList();

    public wd6(sd6 sd6Var, Interpolator interpolator, long j) {
        this.a = sd6Var;
        this.d = new vd6(this, sd6Var);
        if (interpolator != null && j > 0) {
            this.c = new lc4(0, new bf3(this, (byte) 16), interpolator, j);
        } else {
            this.c = null;
        }
    }

    public final void c(float f) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        vd6 vd6Var = this.d;
        boolean a = vd6Var.b.a(f);
        if (!vd6Var.d.a(f) && !a) {
            z = false;
        } else {
            z = true;
        }
        if (!vd6Var.e.a(f) && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!vd6Var.f.a(f) && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!vd6Var.g.a(f) && !z3) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!vd6Var.c.a(f) && !z4) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (!vd6Var.a.y(f) && !z5) {
            z6 = false;
        } else {
            z6 = true;
        }
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            td6 td6Var = (td6) obj;
            boolean a2 = td6Var.c.a(f);
            if (!td6Var.d.a(f) && !a2) {
                z7 = false;
            } else {
                z7 = true;
            }
            if (!td6Var.e.a(f) && !z7) {
                z8 = false;
            } else {
                z8 = true;
            }
            if (!td6Var.f.a(f) && !z8) {
                z9 = false;
            } else {
                z9 = true;
            }
            Object obj2 = td6Var.a;
            if (obj2 instanceof p8f) {
                if (!((p8f) obj2).a(f) && !z9) {
                    z9 = false;
                } else {
                    z9 = true;
                }
            }
            if (!z9 && !z6) {
                z6 = false;
            } else {
                z6 = true;
            }
        }
        if (z6) {
            this.a.J0();
            if (f == 1.0f) {
                l(true);
            }
        }
    }

    public final td6 g(int i) {
        return (td6) this.b.get(i);
    }

    public final void h(boolean z) {
        ArrayList arrayList;
        boolean z2;
        ArrayList arrayList2 = this.e;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList2.get(i5);
            i5++;
            td6 td6Var = (td6) obj;
            Object obj2 = td6Var.a;
            o8f o8fVar = td6Var.f;
            p8f p8fVar = td6Var.e;
            if (obj2 instanceof ud6) {
                ud6 ud6Var = (ud6) obj2;
                if (td6Var.b == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                arrayList2.size();
                int b = ud6Var.b(z2);
                int width = ud6Var.getWidth();
                int height = ud6Var.getHeight();
                int i6 = b + width + i;
                int i7 = i2 + b + height;
                if (z && td6Var.c() > 0.0f) {
                    float f = i;
                    float f2 = i2;
                    float f3 = i6;
                    arrayList = arrayList2;
                    float f4 = i7;
                    if (p8fVar.b(f, f2, f3, f4)) {
                        k();
                        p8fVar.e(f, f2, f3, f4);
                    }
                    float f5 = b;
                    if (o8fVar.b(f5)) {
                        k();
                        o8fVar.c = f5;
                    }
                } else {
                    arrayList = arrayList2;
                    p8fVar.d(i, i2, i6, i7);
                    o8fVar.d(b);
                }
                i3 = Math.max(i3, width);
                i4 = Math.max(i4, height);
                i2 = i7;
                i = i6;
            } else {
                arrayList = arrayList2;
            }
            arrayList2 = arrayList;
        }
        ArrayList arrayList3 = this.b;
        if (z) {
            int size2 = arrayList3.size();
            int i8 = 0;
            while (i8 < size2) {
                Object obj3 = arrayList3.get(i8);
                i8++;
                Object obj4 = ((td6) obj3).a;
            }
        }
        int size3 = arrayList3.size();
        int i9 = 0;
        while (i9 < size3) {
            Object obj5 = arrayList3.get(i9);
            i9++;
            Object obj6 = ((td6) obj5).a;
        }
        vd6 vd6Var = this.d;
        if (z) {
            o8f o8fVar2 = vd6Var.f;
            sd6 sd6Var = vd6Var.a;
            o8f o8fVar3 = vd6Var.e;
            o8f o8fVar4 = vd6Var.d;
            o8f o8fVar5 = vd6Var.g;
            float f6 = i;
            if (o8fVar2.b(f6)) {
                k();
                vd6Var.f.c = f6;
            }
            float f7 = i2;
            if (o8fVar5.b(f7)) {
                k();
                o8fVar5.c = f7;
            }
            float f8 = i3;
            if (o8fVar4.b(f8)) {
                k();
                o8fVar4.c = f8;
            }
            float f9 = i4;
            if (o8fVar3.b(f9)) {
                k();
                o8fVar3.c = f9;
            }
            if (sd6Var.s()) {
                k();
                sd6Var.B();
                return;
            }
            return;
        }
        vd6Var.f.d(i);
        vd6Var.g.d(i2);
        vd6Var.d.d(i3);
        vd6Var.e.d(i4);
        vd6Var.a.b();
    }

    @Override
    public final Iterator iterator() {
        return this.b.iterator();
    }

    public final void k() {
        if (!this.f) {
            this.f = true;
            lc4 lc4Var = this.c;
            if (lc4Var != null) {
                lc4Var.b();
                l(false);
                lc4Var.c(0.0f);
                return;
            }
            l(false);
        }
    }

    public final void l(boolean z) {
        ArrayList arrayList = this.b;
        boolean z2 = false;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            td6 td6Var = (td6) arrayList.get(size);
            td6Var.a(z);
            if (td6Var.c() == 0.0f && td6Var.h) {
                arrayList.remove(size);
                Object obj = td6Var.a;
                if (obj instanceof gi3) {
                    ((gi3) obj).a();
                }
                z2 = true;
            }
        }
        if (z2) {
            arrayList.trimToSize();
        }
        vd6 vd6Var = this.d;
        vd6Var.b.c(z);
        vd6Var.d.c(z);
        vd6Var.e.c(z);
        vd6Var.f.c(z);
        vd6Var.g.c(z);
        vd6Var.c.c(z);
        vd6Var.a.o(z);
    }

    public final void m(List list, boolean z) {
        boolean isEmpty;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        int i2;
        lc4 lc4Var = this.c;
        vd6 vd6Var = this.d;
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.b;
        if (!z) {
            if (lc4Var != null) {
                lc4Var.b();
                l(false);
                lc4Var.c(0.0f);
            } else {
                l(false);
            }
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                Object obj = ((td6) arrayList2.get(size)).a;
                if (obj instanceof gi3) {
                    ((gi3) obj).a();
                }
            }
            arrayList2.clear();
            arrayList.clear();
            if (list != null) {
                i2 = list.size();
            } else {
                i2 = 0;
            }
            if (i2 > 0) {
                arrayList2.ensureCapacity(i2);
                arrayList.ensureCapacity(i2);
                for (Object obj2 : list) {
                    td6 td6Var = new td6(arrayList.size(), obj2, true);
                    arrayList2.add(td6Var);
                    arrayList.add(td6Var);
                }
                arrayList2.trimToSize();
                arrayList.trimToSize();
            }
            vd6Var.a(i2, false);
            h(false);
            this.a.J0();
            return;
        }
        if (list != null && !list.isEmpty()) {
            if (arrayList.size() == list.size()) {
                for (int i3 = 0; i3 < list.size(); i3++) {
                    if (((td6) arrayList.get(i3)).equals(list.get(i3))) {
                    }
                }
                isEmpty = true;
            }
            isEmpty = false;
            break;
        }
        isEmpty = arrayList.isEmpty();
        if (!isEmpty) {
            k();
            if (list != null && !list.isEmpty()) {
                boolean z5 = false;
                int i4 = 0;
                boolean z6 = false;
                for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                    td6 td6Var2 = (td6) arrayList2.get(i5);
                    Object obj3 = td6Var2.a;
                    o8f o8fVar = td6Var2.d;
                    o8f o8fVar2 = td6Var2.c;
                    int indexOf = list.indexOf(obj3);
                    if (indexOf != -1) {
                        i4++;
                        float f = indexOf;
                        if (o8fVar2.b(f)) {
                            k();
                            o8fVar2.c = f;
                        }
                        if (td6Var2.b != indexOf) {
                            td6Var2.b = indexOf;
                            if (!z5 && td6Var2.h) {
                                z5 = false;
                            } else {
                                z5 = true;
                            }
                            z6 = true;
                        }
                        if (o8fVar.b(1.0f)) {
                            k();
                            o8fVar.c = 1.0f;
                            td6Var2.h = false;
                            arrayList.add(td6Var2);
                            vd6Var.a(arrayList.size(), true);
                            z5 = true;
                        }
                    } else if (o8fVar.b(0.0f)) {
                        k();
                        o8fVar.c = 0.0f;
                        td6Var2.h = true;
                        if (z5) {
                            z4 = arrayList.remove(td6Var2);
                        } else {
                            int binarySearch = Collections.binarySearch(arrayList, td6Var2);
                            if (binarySearch >= 0) {
                                arrayList.remove(binarySearch);
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                        }
                        if (z4) {
                            vd6Var.a(arrayList.size(), true);
                        } else {
                            q78.d();
                            return;
                        }
                    } else {
                        continue;
                    }
                }
                if (z5) {
                    Collections.sort(arrayList);
                }
                if (i4 < list.size()) {
                    arrayList2.ensureCapacity((list.size() - i4) + arrayList2.size());
                    int i6 = 0;
                    for (Object obj4 : list) {
                        if (obj4 == null) {
                            int size2 = arrayList2.size();
                            i = 0;
                            int i7 = 0;
                            while (i7 < size2) {
                                Object obj5 = arrayList2.get(i7);
                                i7++;
                                if (((td6) obj5).a == null) {
                                    break;
                                }
                                i++;
                            }
                            i = -1;
                        } else {
                            int size3 = arrayList2.size();
                            i = 0;
                            int i8 = 0;
                            while (i8 < size3) {
                                Object obj6 = arrayList2.get(i8);
                                i8++;
                                if (obj4.equals(((td6) obj6).a)) {
                                    break;
                                }
                                i++;
                            }
                            i = -1;
                        }
                        if (i == -1) {
                            if (i6 != arrayList2.size()) {
                                z6 = true;
                            }
                            k();
                            td6 td6Var3 = new td6(i6, obj4, false);
                            td6Var3.d.c = 1.0f;
                            td6Var3.h = false;
                            arrayList2.add(td6Var3);
                            int binarySearch2 = Collections.binarySearch(arrayList, td6Var3);
                            if (binarySearch2 < 0) {
                                arrayList.add((-binarySearch2) - 1, td6Var3);
                                vd6Var.a(arrayList.size(), true);
                            } else {
                                ji6.l("Element already exists in list");
                                return;
                            }
                        }
                        i6++;
                    }
                }
                z3 = z6;
                z2 = true;
            } else {
                if (!this.f) {
                    int size4 = arrayList2.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 >= size4) {
                            break;
                        }
                        Object obj7 = arrayList2.get(i9);
                        i9++;
                        if (((td6) obj7).d.b(0.0f)) {
                            k();
                            break;
                        }
                    }
                }
                if (this.f) {
                    int size5 = arrayList2.size();
                    int i10 = 0;
                    while (i10 < size5) {
                        Object obj8 = arrayList2.get(i10);
                        i10++;
                        td6 td6Var4 = (td6) obj8;
                        if (td6Var4.d.b(0.0f)) {
                            k();
                            td6Var4.d.c = 0.0f;
                            td6Var4.h = true;
                            int binarySearch3 = Collections.binarySearch(arrayList, td6Var4);
                            if (binarySearch3 >= 0) {
                                arrayList.remove(binarySearch3);
                            }
                            vd6Var.a(arrayList.size(), true);
                        }
                    }
                }
                z2 = true;
                z3 = false;
            }
            if (z3) {
                Collections.sort(arrayList2);
            }
            h(z2);
            if (this.f) {
                this.f = false;
                if (lc4Var != null) {
                    lc4Var.a(1.0f);
                }
            } else if (lc4Var == null) {
                int size6 = arrayList2.size();
                int i11 = 0;
                while (i11 < size6) {
                    Object obj9 = arrayList2.get(i11);
                    i11++;
                    td6 td6Var5 = (td6) obj9;
                    o8f o8fVar3 = td6Var5.d;
                    o8fVar3.b = o8fVar3.a;
                    o8f o8fVar4 = td6Var5.c;
                    o8fVar4.b = o8fVar4.a;
                }
            }
        }
    }
}
