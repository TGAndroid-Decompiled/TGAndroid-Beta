package defpackage;

import android.text.style.CharacterStyle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ze7 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final ut7 d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public ze7(ut7 ut7Var, Object obj, Object obj2, Object obj3, Object obj4, boolean z, boolean z2, Object obj5, byte b) {
        this.a = b;
        this.d = ut7Var;
        this.e = obj;
        this.f = obj2;
        this.h = obj3;
        this.n = obj4;
        this.b = z;
        this.c = z2;
        this.r = obj5;
    }

    @Override
    public final void run() {
        boolean z;
        byte b = this.a;
        Object obj = this.r;
        boolean z2 = this.c;
        boolean z3 = this.b;
        Object obj2 = this.n;
        Object obj3 = this.h;
        Object obj4 = this.f;
        Object obj5 = this.e;
        ut7 ut7Var = this.d;
        switch (b) {
            case 0:
                qh7 qh7Var = (qh7) ut7Var;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                e eVar = (e) obj3;
                TLObject tLObject = (TLObject) obj2;
                TLRPC.InputUser inputUser = (TLRPC.InputUser) obj;
                if (((ch7) obj5) == null) {
                    int i = qh7Var.currentAccount;
                    if (z3 && !z2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    xj.c0(i, tL_error, eVar, tLObject, Boolean.valueOf(z));
                }
                if (z3 && (inputUser instanceof TLRPC.TL_inputUserSelf)) {
                    qh7Var.getNotificationCenter().k(2, 8192);
                    return;
                }
                return;
            default:
                gw1 gw1Var = (gw1) ut7Var;
                String str = (String) obj5;
                CharacterStyle characterStyle = (CharacterStyle) obj4;
                k97 k97Var = (k97) obj3;
                qd2 qd2Var = (qd2) obj2;
                xv0 xv0Var = (xv0) obj;
                if (str.startsWith("video?")) {
                    gw1Var.m6(characterStyle, false, k97Var, qd2Var);
                    return;
                } else if (z3 && !z2) {
                    xv0Var.run();
                    gw1Var.getParentActivity();
                    q11.p(str);
                    return;
                } else {
                    gw1Var.Y9(k97Var, false, false);
                    xv0Var.run();
                    gw1Var.oa(characterStyle, str, false, qd2Var, k97Var);
                    return;
                }
        }
    }
}
