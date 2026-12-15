package defpackage;

import java.util.List;
import org.telegram.ui.ActionBar.e;
public final class x48 implements Runnable {
    public final byte a;
    public final u58 b;

    public x48(u58 u58Var, byte b) {
        this.a = b;
        this.b = u58Var;
    }

    @Override
    public final void run() {
        int d;
        byte b = this.a;
        u58 u58Var = this.b;
        switch (b) {
            case 0:
                x58 x58Var = u58Var.E0;
                if (x58Var != null) {
                    x58Var.invalidate();
                    return;
                }
                return;
            case 1:
                new ut8((e) new zv0(u58Var, (byte) 8), 14, true).show();
                return;
            case 2:
                x58 x58Var2 = u58Var.E0;
                if (x58Var2 != null) {
                    x58Var2.invalidate();
                    return;
                }
                return;
            case 3:
                u58Var.s0(false);
                return;
            default:
                boolean z = tf8.e(u58Var.g1).k;
                int i = 0;
                while (true) {
                    List list = d21.c;
                    if (i < list.size()) {
                        d21 d21Var = (d21) list.get(i);
                        if (z) {
                            d = d21Var.l();
                        } else {
                            d = d21Var.d();
                        }
                        String m = d21Var.m();
                        yc5 yc5Var = new yc5(u58Var, d21Var, d, (byte) 24);
                        s58 s58Var = new s58(u58Var, u58Var.getContext());
                        s58Var.setIcon(d);
                        s58Var.setText(m);
                        s58Var.setSelected(false);
                        s58Var.setOnClickListener(new gc7(yc5Var, (byte) 6));
                        s58Var.setOnLongClickListener(new yt(u58Var, (byte) 6));
                        u58Var.j1.a(s58Var, l3f.o(-1, 48));
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
