package defpackage;

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.WallpapersListActivity;
import org.telegram.ui.m;
public final class x91 implements RequestDelegate {
    public final byte a;
    public final boolean b;
    public final Object c;

    public x91(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        soc socVar;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                la1 la1Var = (la1) obj;
                if (tLObject != null) {
                    vkd vkdVar = (vkd) tLObject;
                    k3d k3dVar = new k3d();
                    k3dVar.messages = vkdVar.messages;
                    k3dVar.pts = vkdVar.pts;
                    k3dVar.pts_count = vkdVar.pts_count;
                    g8d g8dVar = new g8d();
                    g8dVar.updates.add(k3dVar);
                    la1Var.getMessagesController().d4(g8dVar, false);
                    if (vkdVar.offset != 0) {
                        ?? tLMethod = new TLMethod();
                        tLMethod.revoke = z;
                        la1Var.getConnectionsManager().sendRequest(tLMethod, new x91(la1Var, z, (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            case 1:
                pm.h3(new kd7((iu1) obj, tLObject, z, (byte) 10));
                return;
            case 2:
                u92 u92Var = (u92) obj;
                if (tLObject instanceof g8d) {
                    u92Var.getMessagesController().d4((g8d) tLObject, false);
                    pm.h3(new yhf(u92Var, z, (byte) 11));
                    return;
                }
                pm.h3(new n92(u92Var, (byte) 4));
                return;
            case 3:
                pm.h3(new gi((ga2) obj, jxbVar, tLObject, this.b, (byte) 9));
                return;
            case 4:
                pm.h3(new kd7((mw4) obj, tLObject, z, (byte) 22));
                return;
            case 5:
                pm.h3(new gi((ug5) obj, jxbVar, tLObject, this.b, (byte) 21));
                return;
            case 6:
                gg7 gg7Var = (gg7) obj;
                if (jxbVar == null) {
                    g8d g8dVar2 = (g8d) tLObject;
                    if (z) {
                        for (int i = 0; i < g8dVar2.updates.size(); i++) {
                            a2d a2dVar = g8dVar2.updates.get(i);
                            if ((a2dVar instanceof w4d) && (socVar = ((w4d) a2dVar).poll) != null && !socVar.closed) {
                                gg7Var.I0 = System.currentTimeMillis() - 4000;
                            }
                        }
                    }
                    gg7Var.d4(g8dVar2, false);
                    return;
                }
                return;
            case 7:
                pm.h3(new jf7((Object) ((o68) obj), (Object) jxbVar, (Object) tLObject, this.b, (byte) 8));
                return;
            case 8:
                m mVar = (m) obj;
                mVar.getClass();
                pm.h3(new jf7((Object) mVar, (Object) jxbVar, (Object) tLObject, this.b, (byte) 10));
                return;
            case 9:
                pm.h3(new ky7((fc8) obj, jxbVar, tLObject, z));
                return;
            case 10:
                pe8 pe8Var = (pe8) obj;
                if (tLObject != null) {
                    pm.h3(new pv6(pe8Var, tLObject, z, (byte) 12));
                    return;
                }
                return;
            case 11:
                nef nefVar = (nef) obj;
                nefVar.getClass();
                pm.h3(new jf7((Object) nefVar, (Object) jxbVar, (Object) tLObject, this.b, (byte) 19));
                return;
            case 12:
                ((VoIPService) obj).lambda$acknowledgeCall$13(z, tLObject, jxbVar);
                return;
            default:
                pm.h3(new aef((WallpapersListActivity) obj, tLObject, z, (byte) 6));
                return;
        }
    }
}
