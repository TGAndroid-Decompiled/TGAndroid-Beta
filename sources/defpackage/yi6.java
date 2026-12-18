package defpackage;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
public final class yi6 implements Iterable {
    public final ui6 a;
    public final ef4 c;
    public final xi6 d;
    public boolean f;
    public final ArrayList b = new ArrayList();
    public final ArrayList e = new ArrayList();

    public yi6(ui6 ui6Var, Interpolator interpolator, long j) {
        this.a = ui6Var;
        this.d = new xi6(this, ui6Var);
        if (interpolator != null && j > 0) {
            this.c = new ef4(0, new hn4(this, (byte) 13), interpolator, j);
        } else {
            this.c = null;
        }
    }

    public final void f(float f) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        xi6 xi6Var = this.d;
        boolean a = xi6Var.b.a(f);
        if (!xi6Var.d.a(f) && !a) {
            z = false;
        } else {
            z = true;
        }
        if (!xi6Var.e.a(f) && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!xi6Var.f.a(f) && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!xi6Var.g.a(f) && !z3) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!xi6Var.c.a(f) && !z4) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (!xi6Var.a.k(f) && !z5) {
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
            vi6 vi6Var = (vi6) obj;
            boolean a2 = vi6Var.c.a(f);
            if (!vi6Var.d.a(f) && !a2) {
                z7 = false;
            } else {
                z7 = true;
            }
            if (!vi6Var.e.a(f) && !z7) {
                z8 = false;
            } else {
                z8 = true;
            }
            if (!vi6Var.f.a(f) && !z8) {
                z9 = false;
            } else {
                z9 = true;
            }
            Object obj2 = vi6Var.a;
            if (obj2 instanceof kwc) {
                if (!((kwc) obj2).a(f) && !z9) {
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
            this.a.L();
            if (f == 1.0f) {
                l(true);
            }
        }
    }

    public final vi6 g(int i) {
        return (vi6) this.b.get(i);
    }

    @Override
    public final Iterator iterator() {
        return this.b.iterator();
    }

    public final void j(boolean z) {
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
            vi6 vi6Var = (vi6) obj;
            Object obj2 = vi6Var.a;
            jwc jwcVar = vi6Var.f;
            kwc kwcVar = vi6Var.e;
            if (obj2 instanceof wi6) {
                wi6 wi6Var = (wi6) obj2;
                if (vi6Var.b == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                arrayList2.size();
                int b = wi6Var.b(z2);
                int width = wi6Var.getWidth();
                int height = wi6Var.getHeight();
                int i6 = b + width + i;
                int i7 = i2 + b + height;
                if (z && vi6Var.c() > 0.0f) {
                    float f = i;
                    float f2 = i2;
                    float f3 = i6;
                    arrayList = arrayList2;
                    float f4 = i7;
                    if (kwcVar.b(f, f2, f3, f4)) {
                        k();
                        kwcVar.e(f, f2, f3, f4);
                    }
                    float f5 = b;
                    if (jwcVar.b(f5)) {
                        k();
                        jwcVar.c = f5;
                    }
                } else {
                    arrayList = arrayList2;
                    kwcVar.d(i, i2, i6, i7);
                    jwcVar.d(b);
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
                Object obj4 = ((vi6) obj3).a;
            }
        }
        int size3 = arrayList3.size();
        int i9 = 0;
        while (i9 < size3) {
            Object obj5 = arrayList3.get(i9);
            i9++;
            Object obj6 = ((vi6) obj5).a;
        }
        xi6 xi6Var = this.d;
        if (z) {
            jwc jwcVar2 = xi6Var.f;
            ui6 ui6Var = xi6Var.a;
            jwc jwcVar3 = xi6Var.e;
            jwc jwcVar4 = xi6Var.d;
            jwc jwcVar5 = xi6Var.g;
            float f6 = i;
            if (jwcVar2.b(f6)) {
                k();
                xi6Var.f.c = f6;
            }
            float f7 = i2;
            if (jwcVar5.b(f7)) {
                k();
                jwcVar5.c = f7;
            }
            float f8 = i3;
            if (jwcVar4.b(f8)) {
                k();
                jwcVar4.c = f8;
            }
            float f9 = i4;
            if (jwcVar3.b(f9)) {
                k();
                jwcVar3.c = f9;
            }
            if (ui6Var.j()) {
                k();
                ui6Var.q();
                return;
            }
            return;
        }
        xi6Var.f.d(i);
        xi6Var.g.d(i2);
        xi6Var.d.d(i3);
        xi6Var.e.d(i4);
        xi6Var.a.c();
    }

    public final void k() {
        if (!this.f) {
            this.f = true;
            ef4 ef4Var = this.c;
            if (ef4Var != null) {
                ef4Var.b();
                l(false);
                ef4Var.c(0.0f);
                return;
            }
            l(false);
        }
    }

    public final void l(boolean z) {
        ArrayList arrayList = this.b;
        boolean z2 = false;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            vi6 vi6Var = (vi6) arrayList.get(size);
            vi6Var.a(z);
            if (vi6Var.c() == 0.0f && vi6Var.h) {
                arrayList.remove(size);
                Object obj = vi6Var.a;
                if (obj instanceof fk3) {
                    ((fk3) obj).a();
                }
                z2 = true;
            }
        }
        if (z2) {
            arrayList.trimToSize();
        }
        xi6 xi6Var = this.d;
        xi6Var.b.c(z);
        xi6Var.d.c(z);
        xi6Var.e.c(z);
        xi6Var.f.c(z);
        xi6Var.g.c(z);
        xi6Var.c.c(z);
        xi6Var.a.i(z);
    }

    public final void m(List list, boolean z) {
        boolean isEmpty;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        int i2;
        ef4 ef4Var = this.c;
        xi6 xi6Var = this.d;
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.b;
        if (!z) {
            if (ef4Var != null) {
                ef4Var.b();
                l(false);
                ef4Var.c(0.0f);
            } else {
                l(false);
            }
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                Object obj = ((vi6) arrayList2.get(size)).a;
                if (obj instanceof fk3) {
                    ((fk3) obj).a();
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
                    vi6 vi6Var = new vi6(arrayList.size(), obj2, true);
                    arrayList2.add(vi6Var);
                    arrayList.add(vi6Var);
                }
                arrayList2.trimToSize();
                arrayList.trimToSize();
            }
            xi6Var.a(i2, false);
            j(false);
            this.a.L();
            return;
        }
        if (list != null && !list.isEmpty()) {
            if (arrayList.size() == list.size()) {
                for (int i3 = 0; i3 < list.size(); i3++) {
                    if (((vi6) arrayList.get(i3)).equals(list.get(i3))) {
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
                    vi6 vi6Var2 = (vi6) arrayList2.get(i5);
                    Object obj3 = vi6Var2.a;
                    jwc jwcVar = vi6Var2.d;
                    jwc jwcVar2 = vi6Var2.c;
                    int indexOf = list.indexOf(obj3);
                    if (indexOf != -1) {
                        i4++;
                        float f = indexOf;
                        if (jwcVar2.b(f)) {
                            k();
                            jwcVar2.c = f;
                        }
                        if (vi6Var2.b != indexOf) {
                            vi6Var2.b = indexOf;
                            if (!z5 && vi6Var2.h) {
                                z5 = false;
                            } else {
                                z5 = true;
                            }
                            z6 = true;
                        }
                        if (jwcVar.b(1.0f)) {
                            k();
                            jwcVar.c = 1.0f;
                            vi6Var2.h = false;
                            arrayList.add(vi6Var2);
                            xi6Var.a(arrayList.size(), true);
                            z5 = true;
                        }
                    } else if (jwcVar.b(0.0f)) {
                        k();
                        jwcVar.c = 0.0f;
                        vi6Var2.h = true;
                        if (z5) {
                            z4 = arrayList.remove(vi6Var2);
                        } else {
                            int binarySearch = Collections.binarySearch(arrayList, vi6Var2);
                            if (binarySearch >= 0) {
                                arrayList.remove(binarySearch);
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                        }
                        if (z4) {
                            xi6Var.a(arrayList.size(), true);
                        } else {
                            ce8.d();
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
                                if (((vi6) obj5).a == null) {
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
                                if (obj4.equals(((vi6) obj6).a)) {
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
                            vi6 vi6Var3 = new vi6(i6, obj4, false);
                            vi6Var3.d.c = 1.0f;
                            vi6Var3.h = false;
                            arrayList2.add(vi6Var3);
                            int binarySearch2 = Collections.binarySearch(arrayList, vi6Var3);
                            if (binarySearch2 < 0) {
                                arrayList.add((-binarySearch2) - 1, vi6Var3);
                                xi6Var.a(arrayList.size(), true);
                            } else {
                                nn6.k("Element already exists in list");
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
                        if (((vi6) obj7).d.b(0.0f)) {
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
                        vi6 vi6Var4 = (vi6) obj8;
                        if (vi6Var4.d.b(0.0f)) {
                            k();
                            vi6Var4.d.c = 0.0f;
                            vi6Var4.h = true;
                            int binarySearch3 = Collections.binarySearch(arrayList, vi6Var4);
                            if (binarySearch3 >= 0) {
                                arrayList.remove(binarySearch3);
                            }
                            xi6Var.a(arrayList.size(), true);
                        }
                    }
                }
                z2 = true;
                z3 = false;
            }
            if (z3) {
                Collections.sort(arrayList2);
            }
            j(z2);
            if (this.f) {
                this.f = false;
                if (ef4Var != null) {
                    ef4Var.a(1.0f);
                }
            } else if (ef4Var == null) {
                int size6 = arrayList2.size();
                int i11 = 0;
                while (i11 < size6) {
                    Object obj9 = arrayList2.get(i11);
                    i11++;
                    vi6 vi6Var5 = (vi6) obj9;
                    jwc jwcVar3 = vi6Var5.d;
                    jwcVar3.b = jwcVar3.a;
                    jwc jwcVar4 = vi6Var5.c;
                    jwcVar4.b = jwcVar4.a;
                }
            }
        }
    }
}
