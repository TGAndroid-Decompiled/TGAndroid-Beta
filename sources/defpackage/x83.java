package defpackage;

import java.util.List;
public final class x83 implements x73 {
    public final xd4 a;
    public final r29 b;
    public final dy2 c;
    public int f;
    public gta g;
    public final hba i;
    public final jjb j;
    public final jjb k;
    public final i1d l;
    public final t29 d = new t29(new j83(this, null, (byte) 0), (byte) 6);
    public final hl7 e = new hl7();
    public final wj6 h = new wj6((byte) 24);

    public x83(xd4 xd4Var, List list, r29 r29Var, dy2 dy2Var) {
        this.a = xd4Var;
        this.b = r29Var;
        this.c = dy2Var;
        ?? obj = new Object();
        obj.d = this;
        obj.a = new hl7();
        obj.b = uzd.a();
        obj.c = bm2.k(list);
        this.i = obj;
        this.j = new jjb(new c83(this, (byte) 1));
        this.k = new jjb(new c83(this, (byte) 0));
        this.l = new i1d(dy2Var, new u83(this, (byte) 0), new ki1(this, null, (byte) 5));
    }

    @Override
    public final Object a(ft4 ft4Var, jx2 jx2Var) {
        edc edcVar = (edc) jx2Var.getContext().get(zh7.d);
        if (edcVar != null) {
            edcVar.a(this);
        }
        return cxd.c(new edc(edcVar, this), new ji1(this, ft4Var, null, (byte) 1), jx2Var);
    }

    public final java.lang.Object b(defpackage.jx2 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x83.b(jx2):java.lang.Object");
    }

    public final ns5 c() {
        return (ns5) this.k.getValue();
    }

    public final java.lang.Object d(defpackage.o47 r10, defpackage.jx2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x83.d(o47, jx2):java.lang.Object");
    }

    public final java.lang.Object e(defpackage.jx2 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x83.e(jx2):java.lang.Object");
    }

    public final java.lang.Object f(defpackage.jx2 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x83.f(jx2):java.lang.Object");
    }

    public final java.lang.Object g(boolean r10, defpackage.ix2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x83.g(boolean, ix2):java.lang.Object");
    }

    @Override
    public final jn4 getData() {
        return this.d;
    }

    public final java.lang.Object h(boolean r11, defpackage.jx2 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x83.h(boolean, jx2):java.lang.Object");
    }

    public final java.lang.Object i(java.lang.Object r10, boolean r11, defpackage.jx2 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x83.i(java.lang.Object, boolean, jx2):java.lang.Object");
    }
}
