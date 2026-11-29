package defpackage;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
public final class z86 implements Iterable {
    public final v86 a;
    public final w94 c;
    public final y86 d;
    public boolean f;
    public final ArrayList b = new ArrayList();
    public final ArrayList e = new ArrayList();

    public z86(v86 v86Var, Interpolator interpolator, long j) {
        this.a = v86Var;
        this.d = new y86(this, v86Var);
        if (interpolator != null && j > 0) {
            this.c = new w94(0, new tk3(this, (byte) 14), interpolator, j);
        } else {
            this.c = null;
        }
    }

    public final void h(float f) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        y86 y86Var = this.d;
        boolean a = y86Var.b.a(f);
        if (!y86Var.d.a(f) && !a) {
            z = false;
        } else {
            z = true;
        }
        if (!y86Var.e.a(f) && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!y86Var.f.a(f) && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!y86Var.g.a(f) && !z3) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!y86Var.c.a(f) && !z4) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (!y86Var.a.n(f) && !z5) {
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
            w86 w86Var = (w86) obj;
            boolean a2 = w86Var.c.a(f);
            if (!w86Var.d.a(f) && !a2) {
                z7 = false;
            } else {
                z7 = true;
            }
            if (!w86Var.e.a(f) && !z7) {
                z8 = false;
            } else {
                z8 = true;
            }
            if (!w86Var.f.a(f) && !z8) {
                z9 = false;
            } else {
                z9 = true;
            }
            Object obj2 = w86Var.a;
            if (obj2 instanceof dgc) {
                if (!((dgc) obj2).a(f) && !z9) {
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
            this.a.A();
            if (f == 1.0f) {
                l(true);
            }
        }
    }

    public final w86 i(int i) {
        return (w86) this.b.get(i);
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
            w86 w86Var = (w86) obj;
            Object obj2 = w86Var.a;
            cgc cgcVar = w86Var.f;
            dgc dgcVar = w86Var.e;
            if (obj2 instanceof x86) {
                x86 x86Var = (x86) obj2;
                if (w86Var.b == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                arrayList2.size();
                int b = x86Var.b(z2);
                int width = x86Var.getWidth();
                int height = x86Var.getHeight();
                int i6 = b + width + i;
                int i7 = i2 + b + height;
                if (z && w86Var.c() > 0.0f) {
                    float f = i;
                    float f2 = i2;
                    float f3 = i6;
                    arrayList = arrayList2;
                    float f4 = i7;
                    if (dgcVar.b(f, f2, f3, f4)) {
                        k();
                        dgcVar.e(f, f2, f3, f4);
                    }
                    float f5 = b;
                    if (cgcVar.b(f5)) {
                        k();
                        cgcVar.c = f5;
                    }
                } else {
                    arrayList = arrayList2;
                    dgcVar.d(i, i2, i6, i7);
                    cgcVar.d(b);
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
                Object obj4 = ((w86) obj3).a;
            }
        }
        int size3 = arrayList3.size();
        int i9 = 0;
        while (i9 < size3) {
            Object obj5 = arrayList3.get(i9);
            i9++;
            Object obj6 = ((w86) obj5).a;
        }
        y86 y86Var = this.d;
        if (z) {
            cgc cgcVar2 = y86Var.f;
            v86 v86Var = y86Var.a;
            cgc cgcVar3 = y86Var.e;
            cgc cgcVar4 = y86Var.d;
            cgc cgcVar5 = y86Var.g;
            float f6 = i;
            if (cgcVar2.b(f6)) {
                k();
                y86Var.f.c = f6;
            }
            float f7 = i2;
            if (cgcVar5.b(f7)) {
                k();
                cgcVar5.c = f7;
            }
            float f8 = i3;
            if (cgcVar4.b(f8)) {
                k();
                cgcVar4.c = f8;
            }
            float f9 = i4;
            if (cgcVar3.b(f9)) {
                k();
                cgcVar3.c = f9;
            }
            if (v86Var.l()) {
                k();
                v86Var.p();
                return;
            }
            return;
        }
        y86Var.f.d(i);
        y86Var.g.d(i2);
        y86Var.d.d(i3);
        y86Var.e.d(i4);
        y86Var.a.c();
    }

    public final void k() {
        if (!this.f) {
            this.f = true;
            w94 w94Var = this.c;
            if (w94Var != null) {
                w94Var.b();
                l(false);
                w94Var.c(0.0f);
                return;
            }
            l(false);
        }
    }

    public final void l(boolean z) {
        ArrayList arrayList = this.b;
        boolean z2 = false;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            w86 w86Var = (w86) arrayList.get(size);
            w86Var.a(z);
            if (w86Var.c() == 0.0f && w86Var.h) {
                arrayList.remove(size);
                Object obj = w86Var.a;
                if (obj instanceof eg3) {
                    ((eg3) obj).a();
                }
                z2 = true;
            }
        }
        if (z2) {
            arrayList.trimToSize();
        }
        y86 y86Var = this.d;
        y86Var.b.c(z);
        y86Var.d.c(z);
        y86Var.e.c(z);
        y86Var.f.c(z);
        y86Var.g.c(z);
        y86Var.c.c(z);
        y86Var.a.k(z);
    }

    public final void m(List list, boolean z) {
        boolean isEmpty;
        boolean z2;
        boolean z3;
        int i;
        boolean z4;
        int i2;
        w94 w94Var = this.c;
        y86 y86Var = this.d;
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.b;
        if (!z) {
            if (w94Var != null) {
                w94Var.b();
                l(false);
                w94Var.c(0.0f);
            } else {
                l(false);
            }
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                Object obj = ((w86) arrayList2.get(size)).a;
                if (obj instanceof eg3) {
                    ((eg3) obj).a();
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
                    w86 w86Var = new w86(arrayList.size(), obj2, true);
                    arrayList2.add(w86Var);
                    arrayList.add(w86Var);
                }
                arrayList2.trimToSize();
                arrayList.trimToSize();
            }
            y86Var.a(i2, false);
            j(false);
            this.a.A();
            return;
        }
        if (list != null && !list.isEmpty()) {
            if (arrayList.size() == list.size()) {
                for (int i3 = 0; i3 < list.size(); i3++) {
                    if (((w86) arrayList.get(i3)).equals(list.get(i3))) {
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
                    w86 w86Var2 = (w86) arrayList2.get(i5);
                    Object obj3 = w86Var2.a;
                    cgc cgcVar = w86Var2.d;
                    cgc cgcVar2 = w86Var2.c;
                    int indexOf = list.indexOf(obj3);
                    if (indexOf != -1) {
                        i4++;
                        float f = indexOf;
                        if (cgcVar2.b(f)) {
                            k();
                            cgcVar2.c = f;
                        }
                        if (w86Var2.b != indexOf) {
                            w86Var2.b = indexOf;
                            if (!z5 && w86Var2.h) {
                                z5 = false;
                            } else {
                                z5 = true;
                            }
                            z6 = true;
                        }
                        if (cgcVar.b(1.0f)) {
                            k();
                            cgcVar.c = 1.0f;
                            w86Var2.h = false;
                            arrayList.add(w86Var2);
                            y86Var.a(arrayList.size(), true);
                            z5 = true;
                        }
                    } else if (cgcVar.b(0.0f)) {
                        k();
                        cgcVar.c = 0.0f;
                        w86Var2.h = true;
                        if (z5) {
                            z4 = arrayList.remove(w86Var2);
                        } else {
                            int binarySearch = Collections.binarySearch(arrayList, w86Var2);
                            if (binarySearch >= 0) {
                                arrayList.remove(binarySearch);
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                        }
                        if (z4) {
                            y86Var.a(arrayList.size(), true);
                        } else {
                            vr8.c();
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
                                if (((w86) obj5).a == null) {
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
                                if (obj4.equals(((w86) obj6).a)) {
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
                            w86 w86Var3 = new w86(i6, obj4, false);
                            w86Var3.d.c = 1.0f;
                            w86Var3.h = false;
                            arrayList2.add(w86Var3);
                            int binarySearch2 = Collections.binarySearch(arrayList, w86Var3);
                            if (binarySearch2 < 0) {
                                arrayList.add((-binarySearch2) - 1, w86Var3);
                                y86Var.a(arrayList.size(), true);
                            } else {
                                no5.i("Element already exists in list");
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
                        if (((w86) obj7).d.b(0.0f)) {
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
                        w86 w86Var4 = (w86) obj8;
                        if (w86Var4.d.b(0.0f)) {
                            k();
                            w86Var4.d.c = 0.0f;
                            w86Var4.h = true;
                            int binarySearch3 = Collections.binarySearch(arrayList, w86Var4);
                            if (binarySearch3 >= 0) {
                                arrayList.remove(binarySearch3);
                            }
                            y86Var.a(arrayList.size(), true);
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
                if (w94Var != null) {
                    w94Var.a(1.0f);
                }
            } else if (w94Var == null) {
                int size6 = arrayList2.size();
                int i11 = 0;
                while (i11 < size6) {
                    Object obj9 = arrayList2.get(i11);
                    i11++;
                    w86 w86Var5 = (w86) obj9;
                    cgc cgcVar3 = w86Var5.d;
                    cgcVar3.b = cgcVar3.a;
                    cgc cgcVar4 = w86Var5.c;
                    cgcVar4.b = cgcVar4.a;
                }
            }
        }
    }
}
