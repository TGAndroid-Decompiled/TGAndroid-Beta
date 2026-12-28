package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public final class y83 extends dob implements kx4 {
    public Iterator a;
    public cra b;
    public Object c;
    public byte d;
    public Object e;
    public final List f;
    public final ArrayList h;

    public y83(List list, ArrayList arrayList, uy2 uy2Var) {
        super(2, uy2Var);
        this.f = list;
        this.h = arrayList;
    }

    @Override
    public final uy2 create(Object obj, uy2 uy2Var) {
        y83 y83Var = new y83(this.f, this.h, uy2Var);
        y83Var.e = obj;
        return y83Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((y83) create(obj, (uy2) obj2)).invokeSuspend(j4f.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y83.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
