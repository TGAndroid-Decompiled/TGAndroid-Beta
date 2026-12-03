package defpackage;
public final class ya8 implements mic {
    public final byte a;
    public final hb8 b;
    public final lb8 c;

    public ya8(hb8 hb8Var, lb8 lb8Var, byte b) {
        this.a = b;
        this.b = hb8Var;
        this.c = lb8Var;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        lb8 lb8Var = this.c;
        hb8 hb8Var = this.b;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                Long l2 = (Long) obj4;
                long currentTimeMillis = System.currentTimeMillis();
                nb8 nb8Var = hb8Var.x;
                z30 z30Var = nb8Var.G2;
                fib fibVar = (fib) z30Var.c;
                if (fibVar == null) {
                    ((xhb) nb8Var.K1).g(false);
                    nb8Var.setActive(true);
                    nb8Var.N3 = false;
                    nb8Var.c1 = new zu2(runnable, (byte) 5);
                    if (bool.booleanValue()) {
                        nb8Var.e1(false);
                    }
                    ol.e3(runnable, 400L);
                    return;
                }
                fibVar.firstFrameRendered = false;
                z30Var.a = false;
                fibVar.setOnReadyListener(new y98(runnable, currentTimeMillis, (byte) 1));
                ((xhb) nb8Var.K1).g(false);
                n79 n79Var = nb8Var.t0;
                if (n79Var != null) {
                    n79Var.setAnimation(lb8Var.u);
                }
                if (nb8Var.L2 > 0 && l.longValue() > nb8Var.L2 - 1400) {
                    l = 0L;
                }
                nb8Var.Q0(l.longValue(), true);
                nb8Var.N3 = false;
                ol.e3(runnable, 400L);
                if (bool.booleanValue()) {
                    nb8Var.e1(false);
                    return;
                }
                return;
            default:
                Long l3 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Boolean bool2 = (Boolean) obj3;
                Long l4 = (Long) obj4;
                long currentTimeMillis2 = System.currentTimeMillis();
                nb8 nb8Var2 = hb8Var.x;
                z30 z30Var2 = nb8Var2.G2;
                fib fibVar2 = (fib) z30Var2.c;
                if (fibVar2 == null) {
                    ((xhb) nb8Var2.K1).g(false);
                    nb8Var2.setActive(true);
                    nb8Var2.N3 = false;
                    nb8Var2.c1 = new zu2(runnable2, (byte) 6);
                    if (bool2.booleanValue()) {
                        nb8Var2.e1(false);
                    }
                    ol.e3(runnable2, 400L);
                    return;
                }
                fibVar2.firstFrameRendered = false;
                z30Var2.a = false;
                fibVar2.setOnReadyListener(new y98(runnable2, currentTimeMillis2, (byte) 2));
                ((xhb) nb8Var2.K1).g(false);
                n79 n79Var2 = nb8Var2.t0;
                if (n79Var2 != null) {
                    n79Var2.setAnimation(lb8Var.u);
                }
                if (nb8Var2.L2 > 0 && l3.longValue() > nb8Var2.L2 - 1400) {
                    l3 = 0L;
                }
                nb8Var2.Q0(l3.longValue(), true);
                nb8Var2.N3 = false;
                ol.e3(runnable2, 400L);
                if (bool2.booleanValue()) {
                    nb8Var2.e1(false);
                    return;
                }
                return;
        }
    }
}
