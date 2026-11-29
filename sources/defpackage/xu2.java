package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xu2 implements Runnable {
    public final byte a;
    public final hv2 b;
    public final TLRPC.User c;

    public xu2(hv2 hv2Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = hv2Var;
        this.c = user;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        TLRPC.User user = this.c;
        hv2 hv2Var = this.b;
        switch (b) {
            case 0:
                if (user != null && hv2Var.N == null && hv2Var.O == null) {
                    if (user.phone == null && (str = hv2Var.M) != null) {
                        user.phone = o98.h(str, false);
                    }
                    hv2Var.b.setText(user.first_name);
                    hv3 hv3Var = hv2Var.b.d;
                    hv3Var.setSelection(hv3Var.length());
                    hv2Var.c.setText(user.last_name);
                }
                TLRPC.UserFull Z1 = hv2Var.getMessagesController().Z1(hv2Var.I);
                if (Z1 != null) {
                    TLRPC.TL_textWithEntities tL_textWithEntities = Z1.note;
                    iv3 iv3Var = hv2Var.d;
                    if (tL_textWithEntities != null) {
                        iv3Var.setText(tL_textWithEntities);
                    } else {
                        iv3Var.setText("");
                    }
                }
                if (hv2Var.K) {
                    hv2Var.d.d.requestFocus();
                    hm.E3(hv2Var.d.d);
                    return;
                }
                return;
            default:
                hv2Var.d0(user);
                return;
        }
    }
}
