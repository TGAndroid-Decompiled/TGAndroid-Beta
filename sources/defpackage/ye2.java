package defpackage;

import org.telegram.ui.Wallet.c;
public final class ye2 implements rjf {
    public final byte a;
    public final Object b;
    public final Object c;

    public ye2(c cVar, String str, yjf yjfVar) {
        this.a = (byte) 17;
        this.b = str;
        this.c = yjfVar;
    }

    private final void b(Object obj, Object obj2) {
        boolean z;
        ra8 ra8Var = (ra8) this.b;
        zje zjeVar = (zje) this.c;
        dsd dsdVar = (dsd) obj;
        jxb jxbVar = (jxb) obj2;
        lc6 lc6Var = ra8Var.c0;
        int i = ra8Var.R;
        boolean z2 = false;
        ra8Var.b0 = false;
        c2c c2cVar = ra8Var.S;
        if (c2cVar != null && c2cVar.id == zjeVar.call.id) {
            if (dsdVar != null) {
                gg7.w1(i).o4(dsdVar.users, false);
                gg7.w1(i).h4(dsdVar.chats, false);
                int i2 = 0;
                while (true) {
                    if (i2 >= dsdVar.top_donors.size()) {
                        break;
                    } else if (dsdVar.top_donors.get(i2).my) {
                        if (dsdVar.top_donors.get(i2).stars > 0) {
                            z = true;
                        }
                    } else {
                        i2++;
                    }
                }
                z = false;
                long j = dsdVar.total_stars;
                if (j != ra8Var.U || ra8Var.W != z) {
                    z2 = true;
                }
                ra8Var.U = j;
                ra8Var.a0 = dsdVar.top_donors;
                ra8Var.W = z;
                if (z2) {
                    ra8Var.i();
                }
                ra8Var.s();
            }
            if (ra8Var.isAttachedToWindow()) {
                pm.r(lc6Var);
                pm.i3(lc6Var, 5000L);
            }
        }
    }

    @Override
    public final void a(java.lang.Object r23, java.lang.Object r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ye2.a(java.lang.Object, java.lang.Object):void");
    }

    public ye2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
