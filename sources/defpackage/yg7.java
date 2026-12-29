package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class yg7 implements RequestDelegate {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;
    public final Object e;

    public yg7(Object obj, int i, int i2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
        this.e = obj2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                mk7 mk7Var = (mk7) obj2;
                lf7 lf7Var = (lf7) obj;
                if (tL_error == null) {
                    ydd yddVar = (ydd) tLObject;
                    mk7Var.Y3(yddVar, null, null, this.b, 0, this.c, 0, false, false, false);
                    if (lf7Var != null && yddVar.dialogs.isEmpty()) {
                        nm.h3(lf7Var);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                mra mraVar = (mra) obj2;
                String str = (String) obj;
                ArrayList arrayList = new ArrayList();
                if (tL_error == null) {
                    ifd ifdVar = (ifd) tLObject;
                    for (int i = 0; i < ifdVar.messages.size(); i++) {
                        TLRPC.Message message = ifdVar.messages.get(i);
                        int i2 = this.b;
                        if (i2 == 0 || message.id <= i2) {
                            arrayList.add(new dc7(mraVar.w.k1.getCurrentAccount(), message, false, true));
                        }
                    }
                }
                nm.h3(new xma((bh9) mraVar, this.c, arrayList, (Serializable) str, (byte) 5));
                return;
            default:
                nm.h3(new z01(tLObject, (yn9) obj2, this.b, this.c, (String) obj));
                return;
        }
    }
}
