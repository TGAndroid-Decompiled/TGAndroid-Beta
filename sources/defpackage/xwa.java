package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
public final class xwa extends zm9 implements gw4 {
    public Object b;
    public Iterator c;
    public int d;
    public int e;
    public byte f;
    public Object h;
    public final Iterator n;

    public xwa(Iterator it, qz2 qz2Var) {
        super(2, qz2Var);
        this.n = it;
    }

    @Override
    public final qz2 create(Object obj, qz2 qz2Var) {
        xwa xwaVar = new xwa(this.n, qz2Var);
        xwaVar.h = obj;
        return xwaVar;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((xwa) create((gha) obj, (qz2) obj2)).invokeSuspend(mjc.a);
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
        qv9 qv9Var;
        Object[] array;
        gha ghaVar = (gha) this.h;
        byte b2 = this.f;
        boolean z = true;
        m03 m03Var = m03.a;
        if (b2 != 0) {
            if (b2 != 1) {
                if (b2 != 2) {
                    if (b2 != 3) {
                        if (b2 != 4) {
                            if (b2 == 5) {
                                qv9 qv9Var2 = (qv9) this.b;
                            } else {
                                prb.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                        } else {
                            i4 = this.e;
                            i5 = this.d;
                            qv9Var = (qv9) this.b;
                            a9f.b(obj);
                            qv9Var.i();
                        }
                    } else {
                        i4 = this.e;
                        int i6 = this.d;
                        Iterator it2 = this.c;
                        qv9 qv9Var3 = (qv9) this.b;
                        a9f.b(obj);
                        qv9Var3.i();
                        while (true) {
                            int i7 = qv9Var3.b;
                            Object[] objArr = qv9Var3.a;
                            if (it2.hasNext()) {
                                Object next = it2.next();
                                boolean z2 = z;
                                if (qv9Var3.h() != i7) {
                                    int i8 = qv9Var3.c;
                                    int i9 = qv9Var3.d;
                                    objArr[(i8 + i9) % i7] = next;
                                    qv9Var3.d = i9 + 1;
                                    if (qv9Var3.h() == i7) {
                                        if (qv9Var3.d < 20) {
                                            int i10 = i7 + (i7 >> 1) + 1;
                                            if (i10 > 20) {
                                                i10 = 20;
                                            }
                                            if (qv9Var3.c == 0) {
                                                array = Arrays.copyOf(objArr, i10);
                                            } else {
                                                array = qv9Var3.toArray(new Object[i10]);
                                            }
                                            qv9Var3 = new qv9(qv9Var3.d, array);
                                        } else {
                                            ArrayList arrayList2 = new ArrayList(qv9Var3);
                                            this.h = ghaVar;
                                            this.b = qv9Var3;
                                            this.c = it2;
                                            this.d = i6;
                                            this.e = i4;
                                            this.f = (byte) 3;
                                            ghaVar.c(arrayList2, this);
                                            return m03Var;
                                        }
                                    }
                                    z = z2;
                                } else {
                                    prb.b("ring buffer is full");
                                    return null;
                                }
                            } else {
                                i5 = i6;
                                qv9Var = qv9Var3;
                                break;
                            }
                        }
                    }
                    if (qv9Var.d > 20) {
                        ArrayList arrayList3 = new ArrayList(qv9Var);
                        this.h = ghaVar;
                        this.b = qv9Var;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 4;
                        ghaVar.c(arrayList3, this);
                        return m03Var;
                    }
                    if (!qv9Var.isEmpty()) {
                        this.h = null;
                        this.b = null;
                        this.c = null;
                        this.d = i5;
                        this.e = i4;
                        this.f = (byte) 5;
                        ghaVar.c(qv9Var, this);
                        return m03Var;
                    }
                    return mjc.a;
                }
                ArrayList arrayList4 = (ArrayList) this.b;
                a9f.b(obj);
                return mjc.a;
            }
            b = 1;
            i = this.e;
            int i11 = this.d;
            Iterator it3 = this.c;
            ArrayList arrayList5 = (ArrayList) this.b;
            a9f.b(obj);
            arrayList = new ArrayList(20);
            it = it3;
            i3 = i11;
            i2 = i;
        } else {
            b = 1;
            a9f.b(obj);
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
                    this.h = ghaVar;
                    this.b = arrayList;
                    this.c = it;
                    this.d = i3;
                    this.e = i2;
                    this.f = b;
                    ghaVar.c(arrayList, this);
                    return m03Var;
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
            ghaVar.c(arrayList, this);
            return m03Var;
        }
        return mjc.a;
    }
}
