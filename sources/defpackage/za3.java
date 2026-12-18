package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
public final class za3 extends gyb implements l05 {
    public Iterator a;
    public u0b b;
    public Object c;
    public byte d;
    public Object e;
    public final List f;
    public final ArrayList h;

    public za3(List list, ArrayList arrayList, v03 v03Var) {
        super(2, v03Var);
        this.f = list;
        this.h = arrayList;
    }

    @Override
    public final v03 create(Object obj, v03 v03Var) {
        za3 za3Var = new za3(this.f, this.h, v03Var);
        za3Var.e = obj;
        return za3Var;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        return ((za3) create(obj, (v03) obj2)).invokeSuspend(fsc.a);
    }

    @Override
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.za3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
