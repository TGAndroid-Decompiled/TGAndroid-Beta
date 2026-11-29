package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.Iterator;
public final class xp3 implements Handler.Callback {
    public final byte a;
    public final Object b;

    public xp3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean handleMessage(Message message) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((bq3) obj).handleMessage(message);
                return true;
            case 1:
                ca6 ca6Var = (ca6) obj;
                aa6 aa6Var = ca6Var.c;
                aa6Var.getClass();
                Iterator it = ca6Var.d.iterator();
                while (it.hasNext()) {
                    ba6 ba6Var = (ba6) it.next();
                    if (!ba6Var.d && ba6Var.c) {
                        pl4 g = ba6Var.b.g();
                        ba6Var.b = new n41();
                        ba6Var.c = false;
                        aa6Var.e(ba6Var.a, g);
                    }
                    xjb xjbVar = ca6Var.b;
                    xjbVar.getClass();
                    if (xjbVar.a.hasMessages(1)) {
                        return true;
                    }
                }
                return true;
            default:
                qa0 qa0Var = (qa0) obj;
                int i = message.what;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                return false;
                            }
                            ((ygb) qa0Var.j).a();
                        } else {
                            ((xgb) qa0Var.i).a();
                        }
                    } else {
                        ((wgb) qa0Var.h).a();
                    }
                } else {
                    ((vgb) qa0Var.g).a();
                }
                return true;
        }
    }
}
