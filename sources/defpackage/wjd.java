package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class wjd implements Runnable {
    public final byte a;
    public final zjd b;
    public final yjd c;

    public wjd(zjd zjdVar, yjd yjdVar, byte b) {
        this.a = b;
        this.b = zjdVar;
        this.c = yjdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yjd yjdVar = this.c;
        zjd zjdVar = this.b;
        switch (b) {
            case 0:
                if (((yjd) zjdVar.c) == yjdVar) {
                    zjdVar.d = null;
                    zjdVar.j(yjdVar);
                    return;
                }
                return;
            case 1:
                if (((yjd) zjdVar.c) == yjdVar) {
                    wjd wjdVar = (wjd) zjdVar.d;
                    if (wjdVar != null) {
                        cm.r(wjdVar);
                        zjdVar.d = null;
                    }
                    int i = yjdVar.d;
                    if (i == 0) {
                        zjdVar.j(yjdVar);
                        return;
                    }
                    wjd wjdVar2 = new wjd(zjdVar, yjdVar, (byte) 2);
                    zjdVar.e = wjdVar2;
                    cm.g3(wjdVar2, 20000L);
                    wf1 wf1Var = yjdVar.a;
                    ((ConnectionsManager) wf1Var.b).checkWebProxyInternal(yjdVar.b, i, new xjd(zjdVar, yjdVar));
                    return;
                }
                return;
            default:
                if (((yjd) zjdVar.c) == yjdVar) {
                    zjdVar.e = null;
                    zjdVar.j(yjdVar);
                    return;
                }
                return;
        }
    }
}
