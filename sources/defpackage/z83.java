package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public final class z83 extends lqb implements lx4 {
    public Iterator a;
    public vsa b;
    public Object c;
    public byte d;
    public Object e;
    public final List f;
    public final ArrayList h;

    public z83(List list, ArrayList arrayList, wy2 wy2Var) {
        super(2, wy2Var);
        this.f = list;
        this.h = arrayList;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        z83 z83Var = new z83(this.f, this.h, wy2Var);
        z83Var.e = obj;
        return z83Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((z83) create(obj, (wy2) obj2)).invokeSuspend(a8f.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z83.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
