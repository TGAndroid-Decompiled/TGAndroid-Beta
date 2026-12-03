package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public final class y83 extends ulb implements bv4 {
    public Iterator a;
    public dpa b;
    public Object c;
    public byte d;
    public Object e;
    public final List f;
    public final ArrayList h;

    public y83(List list, ArrayList arrayList, xy2 xy2Var) {
        super(2, xy2Var);
        this.f = list;
        this.h = arrayList;
    }

    @Override
    public final xy2 create(Object obj, xy2 xy2Var) {
        y83 y83Var = new y83(this.f, this.h, xy2Var);
        y83Var.e = obj;
        return y83Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((y83) create(obj, (xy2) obj2)).invokeSuspend(gfc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y83.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
