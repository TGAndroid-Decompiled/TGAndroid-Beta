package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public final class x83 extends tlb implements zu4 {
    public Iterator a;
    public cpa b;
    public Object c;
    public byte d;
    public Object e;
    public final List f;
    public final ArrayList h;

    public x83(List list, ArrayList arrayList, wy2 wy2Var) {
        super(2, wy2Var);
        this.f = list;
        this.h = arrayList;
    }

    @Override
    public final wy2 create(Object obj, wy2 wy2Var) {
        x83 x83Var = new x83(this.f, this.h, wy2Var);
        x83Var.e = obj;
        return x83Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((x83) create(obj, (wy2) obj2)).invokeSuspend(ffc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x83.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
