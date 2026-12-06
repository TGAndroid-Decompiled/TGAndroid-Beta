package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
public final class vua extends hl9 implements ov4 {
    public Object b;
    public Iterator c;
    public int d;
    public int e;
    public byte f;
    public Object h;
    public final Iterator n;

    public vua(Iterator it, bz2 bz2Var) {
        super(2, bz2Var);
        this.n = it;
    }

    @Override
    public final bz2 create(Object obj, bz2 bz2Var) {
        vua vuaVar = new vua(this.n, bz2Var);
        vuaVar.h = obj;
        return vuaVar;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((vua) create((lfa) obj, (bz2) obj2)).invokeSuspend(chc.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        byte b;
        int i;
        int i2;
        ArrayList arrayList;
        Iterator it;
        int i3;
        int i4;
        int i5;
        ut9 ut9Var;
        Object[] array;
        lfa lfaVar = (lfa) this.h;
        byte b2 = this.f;
        boolean z = true;
        xz2 xz2Var = xz2.a;
        if (b2 != 0) {
            if (b2 != 1) {
                if (b2 != 2) {
                    if (b2 != 3) {
                        if (b2 != 4) {
                            if (b2 == 5) {
                                ut9 ut9Var2 = (ut9) this.b;
                            } else {
                                fpb.c("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                        } else {
                            i4 = this.e;
                            i5 = this.d;
                            ut9Var = (ut9) this.b;
                            i6f.b(obj);
                            ut9Var.i();
                        }
                    } else {
                        i4 = this.e;
                        int i6 = this.d;
                        Iterator it2 = this.c;
                        ut9 ut9Var3 = (ut9) this.b;
                        i6f.b(obj);
                        ut9Var3.i();
                        while (true) {
                            int i7 = ut9Var3.b;
                            Object[] objArr = ut9Var3.a;
                            if (it2.hasNext()) {
                                Object next = it2.next();
                                boolean z2 = z;
                                if (ut9Var3.h() != i7) {
                                    int i8 = ut9Var3.c;
                                    int i9 = ut9Var3.d;
                                    objArr[(i8 + i9) % i7] = next;
                                    ut9Var3.d = i9 + 1;
                                    if (ut9Var3.h() == i7) {
                                        if (ut9Var3.d < 20) {
                                            int i10 = i7 + (i7 >> 1) + 1;
                                            if (i10 > 20) {
                                                i10 = 20;
                                            }
                                            if (ut9Var3.c == 0) {
                                                array = Arrays.copyOf(objArr, i10);
                                            } else {
                                                array = ut9Var3.toArray(new Object[i10]);
                                            }
                                            ut9Var3 = new ut9(ut9Var3.d, array);
                                        } else {
                                            ArrayList arrayList2 = new ArrayList(ut9Var3);
                                            this.h = lfaVar;
                                            this.b = ut9Var3;
                                            this.c = it2;
                                            this.d = i6;
                                            this.e = i4;
                                            this.f = (byte) 3;
                                            lfaVar.c(arrayList2, this);
                                            return xz2Var;
                                        }
                                    }
                                    z = z2;
                                } else {
                                    fpb.c("ring buffer is full");
                                    return null;
                                }
                            } else {
                                i5 = i6;
                                ut9Var = ut9Var3;
                                break;
                            }
                        }
                    }
                    if (ut9Var.d > 20) {
                        ArrayList arrayList3 = new ArrayList(ut9Var);
                        this.h = lfaVar;
                        this.b = ut9Var;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 4;
                        lfaVar.c(arrayList3, this);
                        return xz2Var;
                    }
                    if (!ut9Var.isEmpty()) {
                        this.h = null;
                        this.b = null;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 5;
                        lfaVar.c(ut9Var, this);
                        return xz2Var;
                    }
                    return chc.a;
                }
                ArrayList arrayList4 = (ArrayList) this.b;
                i6f.b(obj);
                return chc.a;
            }
            b = 1;
            i = this.e;
            int i11 = this.d;
            Iterator it3 = this.c;
            ArrayList arrayList5 = (ArrayList) this.b;
            i6f.b(obj);
            arrayList = new ArrayList(20);
            it = it3;
            i3 = i11;
            i2 = i;
        } else {
            b = 1;
            i6f.b(obj);
            i = 0;
            i2 = 0;
            arrayList = new ArrayList(20);
            it = this.n;
            i3 = 20;
        }
        while (it.hasNext()) {
            Object next2 = it.next();
            if (i > 0) {
                i--;
            } else {
                arrayList.add(next2);
                if (arrayList.size() == 20) {
                    this.h = lfaVar;
                    this.b = arrayList;
                    this.c = it;
                    this.d = i3;
                    this.e = i2;
                    this.f = b;
                    lfaVar.c(arrayList, this);
                    return xz2Var;
                }
            }
        }
        if (!arrayList.isEmpty()) {
            this.h = null;
            this.b = null;
            this.c = null;
            this.d = i3;
            this.e = i2;
            this.f = (byte) 2;
            lfaVar.c(arrayList, this);
            return xz2Var;
        }
        return chc.a;
    }
}
