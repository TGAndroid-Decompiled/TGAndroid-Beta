package defpackage;

import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class zoc implements Runnable {
    public final byte a;
    public final Object b;

    public zoc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        z4d.s((w4d) this.b);
    }

    private final void b() {
        w4d w4dVar;
        TLRPC.TL_messages_getWidgetPublicData tL_messages_getWidgetPublicData;
        y4d y4dVar = (y4d) this.b;
        int i = y4dVar.a;
        long j = y4dVar.c;
        Iterator it = z4d.a.values().iterator();
        while (true) {
            if (it.hasNext()) {
                w4dVar = (w4d) it.next();
                if (w4dVar.b == i && !w4dVar.k && w4dVar.z != 0) {
                    if (j != 0) {
                        if (w4dVar.o && w4dVar.n == j) {
                            break;
                        }
                    } else if (w4dVar.l == y4dVar.b && w4dVar.d > 0) {
                        break;
                    }
                }
            } else {
                w4dVar = null;
                break;
            }
        }
        if (w4dVar == null) {
            z4d.F();
            return;
        }
        int i2 = w4dVar.b;
        if (j != 0) {
            TL_bots.getProfileWidgetPublicData getprofilewidgetpublicdata = new TL_bots.getProfileWidgetPublicData();
            getprofilewidgetpublicdata.bot = ef7.s1(i2).o1(j);
            getprofilewidgetpublicdata.hash = y4dVar.d;
            tL_messages_getWidgetPublicData = getprofilewidgetpublicdata;
        } else {
            TLRPC.TL_messages_getWidgetPublicData tL_messages_getWidgetPublicData2 = new TLRPC.TL_messages_getWidgetPublicData();
            tL_messages_getWidgetPublicData2.peer = ef7.s1(i2).j1(w4dVar.c);
            tL_messages_getWidgetPublicData2.msg_id = w4dVar.d;
            tL_messages_getWidgetPublicData2.hash = y4dVar.d;
            tL_messages_getWidgetPublicData = tL_messages_getWidgetPublicData2;
        }
        y4dVar.f = ConnectionsManager.getInstance(i).sendRequest(tL_messages_getWidgetPublicData, new pt9(y4dVar, (byte) 28));
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zoc.run():void");
    }
}
