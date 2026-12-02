package defpackage;
public final class za8 implements nic {
    public final byte a;
    public final ib8 b;
    public final mb8 c;

    public za8(ib8 ib8Var, mb8 mb8Var, byte b) {
        this.a = b;
        this.b = ib8Var;
        this.c = mb8Var;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        mb8 mb8Var = this.c;
        ib8 ib8Var = this.b;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                Long l2 = (Long) obj4;
                long currentTimeMillis = System.currentTimeMillis();
                ob8 ob8Var = ib8Var.x;
                z30 z30Var = ob8Var.G2;
                gib gibVar = (gib) z30Var.c;
                if (gibVar == null) {
                    ((yhb) ob8Var.K1).g(false);
                    ob8Var.setActive(true);
                    ob8Var.N3 = false;
                    ob8Var.c1 = new zu2(runnable, (byte) 5);
                    if (bool.booleanValue()) {
                        ob8Var.e1(false);
                    }
                    ol.e3(runnable, 400L);
                    return;
                }
                gibVar.firstFrameRendered = false;
                z30Var.a = false;
                gibVar.setOnReadyListener(new z98(runnable, currentTimeMillis, (byte) 1));
                ((yhb) ob8Var.K1).g(false);
                o79 o79Var = ob8Var.t0;
                if (o79Var != null) {
                    o79Var.setAnimation(mb8Var.u);
                }
                if (ob8Var.L2 > 0 && l.longValue() > ob8Var.L2 - 1400) {
                    l = 0L;
                }
                ob8Var.Q0(l.longValue(), true);
                ob8Var.N3 = false;
                ol.e3(runnable, 400L);
                if (bool.booleanValue()) {
                    ob8Var.e1(false);
                    return;
                }
                return;
            default:
                Long l3 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Boolean bool2 = (Boolean) obj3;
                Long l4 = (Long) obj4;
                long currentTimeMillis2 = System.currentTimeMillis();
                ob8 ob8Var2 = ib8Var.x;
                z30 z30Var2 = ob8Var2.G2;
                gib gibVar2 = (gib) z30Var2.c;
                if (gibVar2 == null) {
                    ((yhb) ob8Var2.K1).g(false);
                    ob8Var2.setActive(true);
                    ob8Var2.N3 = false;
                    ob8Var2.c1 = new zu2(runnable2, (byte) 6);
                    if (bool2.booleanValue()) {
                        ob8Var2.e1(false);
                    }
                    ol.e3(runnable2, 400L);
                    return;
                }
                gibVar2.firstFrameRendered = false;
                z30Var2.a = false;
                gibVar2.setOnReadyListener(new z98(runnable2, currentTimeMillis2, (byte) 2));
                ((yhb) ob8Var2.K1).g(false);
                o79 o79Var2 = ob8Var2.t0;
                if (o79Var2 != null) {
                    o79Var2.setAnimation(mb8Var.u);
                }
                if (ob8Var2.L2 > 0 && l3.longValue() > ob8Var2.L2 - 1400) {
                    l3 = 0L;
                }
                ob8Var2.Q0(l3.longValue(), true);
                ob8Var2.N3 = false;
                ol.e3(runnable2, 400L);
                if (bool2.booleanValue()) {
                    ob8Var2.e1(false);
                    return;
                }
                return;
        }
    }
}
