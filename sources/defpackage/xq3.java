package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.Iterator;
public final class xq3 implements Handler.Callback {
    public final byte a;
    public final Object b;

    public xq3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean handleMessage(Message message) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((br3) obj).handleMessage(message);
                return true;
            case 1:
                sc6 sc6Var = (sc6) obj;
                qc6 qc6Var = sc6Var.c;
                qc6Var.getClass();
                Iterator it = sc6Var.d.iterator();
                while (it.hasNext()) {
                    rc6 rc6Var = (rc6) it.next();
                    if (!rc6Var.d && rc6Var.c) {
                        on4 g = rc6Var.b.g();
                        rc6Var.b = new r41();
                        rc6Var.c = false;
                        qc6Var.f(rc6Var.a, g);
                    }
                    oob oobVar = sc6Var.b;
                    oobVar.getClass();
                    if (oobVar.a.hasMessages(1)) {
                        return true;
                    }
                }
                return true;
            default:
                ta0 ta0Var = (ta0) obj;
                int i = message.what;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                return false;
                            }
                            ((plb) ta0Var.j).a();
                        } else {
                            ((olb) ta0Var.i).a();
                        }
                    } else {
                        ((nlb) ta0Var.h).a();
                    }
                } else {
                    ((mlb) ta0Var.g).a();
                }
                return true;
        }
    }
}
