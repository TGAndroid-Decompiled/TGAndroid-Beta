package defpackage;
public final class y78 implements dfc {
    public final byte a;
    public final h88 b;
    public final k88 c;

    public y78(h88 h88Var, k88 k88Var, byte b) {
        this.a = b;
        this.b = h88Var;
        this.c = k88Var;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        k88 k88Var = this.c;
        h88 h88Var = this.b;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Boolean bool = (Boolean) obj3;
                Long l2 = (Long) obj4;
                long currentTimeMillis = System.currentTimeMillis();
                m88 m88Var = h88Var.x;
                c30 c30Var = m88Var.w2;
                bfb bfbVar = (bfb) c30Var.c;
                if (bfbVar == null) {
                    ((teb) m88Var.A1).g(false);
                    m88Var.setActive(true);
                    m88Var.D3 = false;
                    m88Var.S0 = new mt2(runnable, (byte) 6);
                    if (bool.booleanValue()) {
                        m88Var.c1(false);
                    }
                    gl.e3(runnable, 400L);
                    return;
                }
                bfbVar.firstFrameRendered = false;
                c30Var.a = false;
                bfbVar.setOnReadyListener(new y68(runnable, currentTimeMillis, (byte) 1));
                ((teb) m88Var.A1).g(false);
                m49 m49Var = m88Var.j0;
                if (m49Var != null) {
                    m49Var.setAnimation(k88Var.u);
                }
                if (m88Var.B2 > 0 && l.longValue() > m88Var.B2 - 1400) {
                    l = 0L;
                }
                m88Var.O0(l.longValue(), true);
                m88Var.D3 = false;
                gl.e3(runnable, 400L);
                if (bool.booleanValue()) {
                    m88Var.c1(false);
                    return;
                }
                return;
            default:
                Long l3 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Boolean bool2 = (Boolean) obj3;
                Long l4 = (Long) obj4;
                long currentTimeMillis2 = System.currentTimeMillis();
                m88 m88Var2 = h88Var.x;
                c30 c30Var2 = m88Var2.w2;
                bfb bfbVar2 = (bfb) c30Var2.c;
                if (bfbVar2 == null) {
                    ((teb) m88Var2.A1).g(false);
                    m88Var2.setActive(true);
                    m88Var2.D3 = false;
                    m88Var2.S0 = new mt2(runnable2, (byte) 7);
                    if (bool2.booleanValue()) {
                        m88Var2.c1(false);
                    }
                    gl.e3(runnable2, 400L);
                    return;
                }
                bfbVar2.firstFrameRendered = false;
                c30Var2.a = false;
                bfbVar2.setOnReadyListener(new y68(runnable2, currentTimeMillis2, (byte) 2));
                ((teb) m88Var2.A1).g(false);
                m49 m49Var2 = m88Var2.j0;
                if (m49Var2 != null) {
                    m49Var2.setAnimation(k88Var.u);
                }
                if (m88Var2.B2 > 0 && l3.longValue() > m88Var2.B2 - 1400) {
                    l3 = 0L;
                }
                m88Var2.O0(l3.longValue(), true);
                m88Var2.D3 = false;
                gl.e3(runnable2, 400L);
                if (bool2.booleanValue()) {
                    m88Var2.c1(false);
                    return;
                }
                return;
        }
    }
}
