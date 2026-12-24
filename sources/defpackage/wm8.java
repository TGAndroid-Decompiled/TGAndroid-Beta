package defpackage;
public final class wm8 implements hyc {
    public final byte a;
    public final en8 b;
    public final hn8 c;

    public wm8(en8 en8Var, hn8 hn8Var, byte b) {
        this.a = b;
        this.b = en8Var;
        this.c = hn8Var;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        hn8 hn8Var = this.c;
        en8 en8Var = this.b;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                Long l2 = (Long) obj4;
                long currentTimeMillis = System.currentTimeMillis();
                jn8 jn8Var = en8Var.x;
                u50 u50Var = jn8Var.q2;
                kwb kwbVar = (kwb) u50Var.c;
                if (kwbVar == null) {
                    ((cwb) jn8Var.u1).g(false);
                    jn8Var.setActive(true);
                    jn8Var.x3 = false;
                    jn8Var.M0 = new fy2(runnable, (byte) 5);
                    if (bool.booleanValue()) {
                        jn8Var.W0(false);
                    }
                    cn.h3(runnable, 400L);
                    return;
                }
                kwbVar.firstFrameRendered = false;
                u50Var.a = false;
                kwbVar.setOnReadyListener(new wl8(runnable, currentTimeMillis, (byte) 1));
                ((cwb) jn8Var.u1).g(false);
                yj9 yj9Var = jn8Var.d0;
                if (yj9Var != null) {
                    yj9Var.setAnimation(hn8Var.u);
                }
                if (jn8Var.v2 > 0 && l.longValue() > jn8Var.v2 - 1400) {
                    l = 0L;
                }
                jn8Var.I0(l.longValue(), true);
                jn8Var.x3 = false;
                cn.h3(runnable, 400L);
                if (bool.booleanValue()) {
                    jn8Var.W0(false);
                    return;
                }
                return;
            default:
                Long l3 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Boolean bool2 = (Boolean) obj3;
                Long l4 = (Long) obj4;
                long currentTimeMillis2 = System.currentTimeMillis();
                jn8 jn8Var2 = en8Var.x;
                u50 u50Var2 = jn8Var2.q2;
                kwb kwbVar2 = (kwb) u50Var2.c;
                if (kwbVar2 == null) {
                    ((cwb) jn8Var2.u1).g(false);
                    jn8Var2.setActive(true);
                    jn8Var2.x3 = false;
                    jn8Var2.M0 = new fy2(runnable2, (byte) 6);
                    if (bool2.booleanValue()) {
                        jn8Var2.W0(false);
                    }
                    cn.h3(runnable2, 400L);
                    return;
                }
                kwbVar2.firstFrameRendered = false;
                u50Var2.a = false;
                kwbVar2.setOnReadyListener(new wl8(runnable2, currentTimeMillis2, (byte) 2));
                ((cwb) jn8Var2.u1).g(false);
                yj9 yj9Var2 = jn8Var2.d0;
                if (yj9Var2 != null) {
                    yj9Var2.setAnimation(hn8Var.u);
                }
                if (jn8Var2.v2 > 0 && l3.longValue() > jn8Var2.v2 - 1400) {
                    l3 = 0L;
                }
                jn8Var2.I0(l3.longValue(), true);
                jn8Var2.x3 = false;
                cn.h3(runnable2, 400L);
                if (bool2.booleanValue()) {
                    jn8Var2.W0(false);
                    return;
                }
                return;
        }
    }
}
