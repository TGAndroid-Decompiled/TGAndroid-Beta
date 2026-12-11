package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.Iterator;
public final class zq3 implements Handler.Callback {
    public final byte a;
    public final Object b;

    public zq3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean handleMessage(Message message) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((dr3) obj).handleMessage(message);
                return true;
            case 1:
                wd6 wd6Var = (wd6) obj;
                ud6 ud6Var = wd6Var.c;
                ud6Var.getClass();
                Iterator it = wd6Var.d.iterator();
                while (it.hasNext()) {
                    vd6 vd6Var = (vd6) it.next();
                    if (!vd6Var.d && vd6Var.c) {
                        sn4 f = vd6Var.b.f();
                        vd6Var.b = new w41();
                        vd6Var.c = false;
                        ud6Var.f(vd6Var.a, f);
                    }
                    gpb gpbVar = wd6Var.b;
                    gpbVar.getClass();
                    if (gpbVar.a.hasMessages(1)) {
                        return true;
                    }
                }
                return true;
            default:
                ya0 ya0Var = (ya0) obj;
                int i = message.what;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                return false;
                            }
                            ((gmb) ya0Var.j).a();
                        } else {
                            ((fmb) ya0Var.i).a();
                        }
                    } else {
                        ((emb) ya0Var.h).a();
                    }
                } else {
                    ((dmb) ya0Var.g).a();
                }
                return true;
        }
    }
}
