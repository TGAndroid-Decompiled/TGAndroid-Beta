package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
public final class zya extends zo9 implements ow4 {
    public Object b;
    public Iterator c;
    public int d;
    public int e;
    public byte f;
    public Object h;
    public final Iterator n;

    public zya(Iterator it, nz2 nz2Var) {
        super(2, nz2Var);
        this.n = it;
    }

    @Override
    public final nz2 create(Object obj, nz2 nz2Var) {
        zya zyaVar = new zya(this.n, nz2Var);
        zyaVar.h = obj;
        return zyaVar;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((zya) create((fja) obj, (nz2) obj2)).invokeSuspend(emc.a);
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
        ox9 ox9Var;
        Object[] array;
        fja fjaVar = (fja) this.h;
        byte b2 = this.f;
        boolean z = true;
        j03 j03Var = j03.a;
        if (b2 != 0) {
            if (b2 != 1) {
                if (b2 != 2) {
                    if (b2 != 3) {
                        if (b2 != 4) {
                            if (b2 == 5) {
                                ox9 ox9Var2 = (ox9) this.b;
                            } else {
                                cub.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                        } else {
                            i4 = this.e;
                            i5 = this.d;
                            ox9Var = (ox9) this.b;
                            jcf.b(obj);
                            ox9Var.i();
                        }
                    } else {
                        i4 = this.e;
                        int i6 = this.d;
                        Iterator it2 = this.c;
                        ox9 ox9Var3 = (ox9) this.b;
                        jcf.b(obj);
                        ox9Var3.i();
                        while (true) {
                            int i7 = ox9Var3.b;
                            Object[] objArr = ox9Var3.a;
                            if (it2.hasNext()) {
                                Object next = it2.next();
                                boolean z2 = z;
                                if (ox9Var3.c() != i7) {
                                    int i8 = ox9Var3.c;
                                    int i9 = ox9Var3.d;
                                    objArr[(i8 + i9) % i7] = next;
                                    ox9Var3.d = i9 + 1;
                                    if (ox9Var3.c() == i7) {
                                        if (ox9Var3.d < 20) {
                                            int i10 = i7 + (i7 >> 1) + 1;
                                            if (i10 > 20) {
                                                i10 = 20;
                                            }
                                            if (ox9Var3.c == 0) {
                                                array = Arrays.copyOf(objArr, i10);
                                            } else {
                                                array = ox9Var3.toArray(new Object[i10]);
                                            }
                                            ox9Var3 = new ox9(ox9Var3.d, array);
                                        } else {
                                            ArrayList arrayList2 = new ArrayList(ox9Var3);
                                            this.h = fjaVar;
                                            this.b = ox9Var3;
                                            this.c = it2;
                                            this.d = i6;
                                            this.e = i4;
                                            this.f = (byte) 3;
                                            fjaVar.c(arrayList2, this);
                                            return j03Var;
                                        }
                                    }
                                    z = z2;
                                } else {
                                    cub.b("ring buffer is full");
                                    return null;
                                }
                            } else {
                                i5 = i6;
                                ox9Var = ox9Var3;
                                break;
                            }
                        }
                    }
                    if (ox9Var.d > 20) {
                        ArrayList arrayList3 = new ArrayList(ox9Var);
                        this.h = fjaVar;
                        this.b = ox9Var;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 4;
                        fjaVar.c(arrayList3, this);
                        return j03Var;
                    }
                    if (!ox9Var.isEmpty()) {
                        this.h = null;
                        this.b = null;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 5;
                        fjaVar.c(ox9Var, this);
                        return j03Var;
                    }
                    return emc.a;
                }
                ArrayList arrayList4 = (ArrayList) this.b;
                jcf.b(obj);
                return emc.a;
            }
            b = 1;
            i = this.e;
            int i11 = this.d;
            Iterator it3 = this.c;
            ArrayList arrayList5 = (ArrayList) this.b;
            jcf.b(obj);
            arrayList = new ArrayList(20);
            it = it3;
            i3 = i11;
            i2 = i;
        } else {
            b = 1;
            jcf.b(obj);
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
                    this.h = fjaVar;
                    this.b = arrayList;
                    this.c = it;
                    this.d = i3;
                    this.e = i2;
                    this.f = b;
                    fjaVar.c(arrayList, this);
                    return j03Var;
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
            fjaVar.c(arrayList, this);
            return j03Var;
        }
        return emc.a;
    }
}
