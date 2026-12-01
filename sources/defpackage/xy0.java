package defpackage;

import android.content.Context;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class xy0 extends pb9 {
    public final byte c;
    public final Context d;
    public final Object e;
    public final KeyEvent.Callback f;

    public xy0(h32 h32Var, Context context) {
        this.c = (byte) 1;
        this.f = h32Var;
        this.e = new ArrayList();
        this.d = context;
    }

    @Override
    public final void B(ac9 ac9Var) {
        switch (this.c) {
            case 0:
                ((pb9) this.e).B(new wy0(this, ac9Var));
                return;
            default:
                super.B(ac9Var);
                return;
        }
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        switch (this.c) {
            case 0:
                return ((pb9) this.e).D(vc9Var);
            default:
                if (vc9Var.f == 0) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int b() {
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((pb9) obj).b() + 1;
            default:
                return ((ArrayList) obj).size();
        }
    }

    @Override
    public final int d(int i) {
        int i2 = 0;
        switch (this.c) {
            case 0:
                zy0 zy0Var = (zy0) this.f;
                if (zy0Var.F1) {
                    i2 = b() - 1;
                }
                if (i == i2) {
                    return -1000;
                }
                return ((pb9) this.e).d(i - (!zy0Var.F1 ? 1 : 0));
            default:
                return 0;
        }
    }

    @Override
    public final void t(vc9 vc9Var, int i) {
        byte b = this.c;
        Object obj = this.e;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                zy0 zy0Var = (zy0) callback;
                if (zy0Var.F1) {
                    i2 = b() - 1;
                }
                if (i != i2) {
                    ((pb9) obj).t(vc9Var, i - (!zy0Var.F1 ? 1 : 0));
                    return;
                }
                return;
            default:
                r0d r0dVar = (r0d) vc9Var.a;
                r0dVar.d(1, false, false);
                r0dVar.setSize(((h32) callback).K);
                r0dVar.e(((ArrayList) obj).get(i), 1, 0, null);
                return;
        }
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                if (i == -1000) {
                    return new vc9(new sb((zy0) this.f, context));
                }
                return ((pb9) this.e).x(viewGroup, i);
            default:
                g32 g32Var = new g32(this, context);
                g32Var.b = false;
                return new vc9(g32Var);
        }
    }

    public xy0(zy0 zy0Var, pb9 pb9Var, Context context) {
        this.c = (byte) 0;
        this.f = zy0Var;
        this.e = pb9Var;
        this.d = context;
    }
}
