package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.Iterator;
public final class wp3 implements Handler.Callback {
    public final byte a;
    public final Object b;

    public wp3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean handleMessage(Message message) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((aq3) obj).handleMessage(message);
                return true;
            case 1:
                ib6 ib6Var = (ib6) obj;
                gb6 gb6Var = ib6Var.c;
                gb6Var.getClass();
                Iterator it = ib6Var.d.iterator();
                while (it.hasNext()) {
                    hb6 hb6Var = (hb6) it.next();
                    if (!hb6Var.d && hb6Var.c) {
                        jm4 f = hb6Var.b.f();
                        hb6Var.b = new z31();
                        hb6Var.c = false;
                        gb6Var.e(hb6Var.a, f);
                    }
                    wlb wlbVar = ib6Var.b;
                    wlbVar.getClass();
                    if (wlbVar.a.hasMessages(1)) {
                        return true;
                    }
                }
                return true;
            default:
                aa0 aa0Var = (aa0) obj;
                int i = message.what;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                return false;
                            }
                            ((xib) aa0Var.j).a();
                        } else {
                            ((wib) aa0Var.i).a();
                        }
                    } else {
                        ((vib) aa0Var.h).a();
                    }
                } else {
                    ((uib) aa0Var.g).a();
                }
                return true;
        }
    }
}
