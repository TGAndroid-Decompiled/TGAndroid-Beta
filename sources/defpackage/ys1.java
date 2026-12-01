package defpackage;

import android.content.Context;
import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class ys1 extends b97 {
    public final ov1 I;

    public ys1(ov1 ov1Var, Context context, ov1 ov1Var2, wl0 wl0Var, d87 d87Var, TLRPC.User user, TLRPC.Chat chat, int i, x87 x87Var, int i2, boolean z) {
        super(context, ov1Var2, wl0Var, d87Var, user, chat, i, x87Var, i2, z);
        this.I = ov1Var;
    }

    @Override
    public final void b() {
        z77 z77Var;
        dv1 dv1Var;
        ov1 ov1Var = this.I;
        dv1 dv1Var2 = ov1Var.D5;
        if (dv1Var2 != null && (z77Var = dv1Var2.a) != null && ((dv1Var = ov1Var.x5.d) == null || dv1Var.a == null || z77Var.e1() == ov1Var.x5.d.a.e1())) {
            return;
        }
        ov1Var.D5 = ov1Var.x5.d;
    }

    @Override
    public final void c(boolean z) {
        int i;
        boolean z2;
        boolean z3;
        b87 b87Var;
        int i2 = 0;
        a(false);
        ov1 ov1Var = this.I;
        d87 d87Var = ov1Var.x5;
        if (d87Var != null) {
            if (!z) {
                ov1Var.E5 = true;
            }
            b87 b87Var2 = d87Var.b;
            if (b87Var2 != null) {
                int size = b87Var2.e.size();
                i = 0;
                z2 = false;
                for (int i3 = 0; i3 < size; i3++) {
                    z77 z77Var = (z77) ov1Var.x5.b.e.get(i3);
                    if (z77Var.C4()) {
                        i = 3;
                    } else if (z77Var.S3()) {
                        if (i != 2) {
                            if (z77Var.Y3()) {
                                i = 2;
                            } else {
                                i = 1;
                            }
                        }
                    } else if (z77Var.z3()) {
                        z2 = true;
                    }
                    ov1Var.o6[0].put(z77Var.e1(), z77Var);
                }
            } else {
                i = 0;
                z2 = false;
            }
            Bundle j = nf4.j(3, "onlySelect", "dialogsType", true);
            j.putBoolean("quote", !z);
            if (!z && (b87Var = ov1Var.x5.a) != null && !b87Var.e.isEmpty() && ov1Var.x5.d == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            j.putBoolean("reply_to", z3);
            if (z3) {
                ov1Var.Wa(j, (z77) ov1Var.x5.a.e.get(0));
            }
            j.putInt("hasPoll", i);
            j.putBoolean("hasInvoice", z2);
            b87 b87Var3 = ov1Var.x5.b;
            if (b87Var3 != null) {
                i2 = b87Var3.e.size();
            }
            j.putInt("messagesCount", i2);
            j.putBoolean("canSelectTopics", true);
            yk3 yk3Var = new yk3(j);
            yk3Var.E2 = ov1Var;
            ov1Var.presentFragment(yk3Var);
        }
    }
}
