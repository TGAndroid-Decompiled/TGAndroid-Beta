package defpackage;

import android.content.Context;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class xy0 extends tb9 {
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
    public final void B(ec9 ec9Var) {
        switch (this.c) {
            case 0:
                ((tb9) this.e).B(new wy0(this, ec9Var));
                return;
            default:
                super.B(ec9Var);
                return;
        }
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        switch (this.c) {
            case 0:
                return ((tb9) this.e).D(zc9Var);
            default:
                if (zc9Var.f == 0) {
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
                return ((tb9) obj).b() + 1;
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
                return ((tb9) this.e).d(i - (!zy0Var.F1 ? 1 : 0));
            default:
                return 0;
        }
    }

    @Override
    public final void t(zc9 zc9Var, int i) {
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
                    ((tb9) obj).t(zc9Var, i - (!zy0Var.F1 ? 1 : 0));
                    return;
                }
                return;
            default:
                v0d v0dVar = (v0d) zc9Var.a;
                v0dVar.d(1, false, false);
                v0dVar.setSize(((h32) callback).K);
                v0dVar.e(((ArrayList) obj).get(i), 1, 0, null);
                return;
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                if (i == -1000) {
                    return new zc9(new sb((zy0) this.f, context));
                }
                return ((tb9) this.e).x(viewGroup, i);
            default:
                g32 g32Var = new g32(this, context);
                g32Var.b = false;
                return new zc9(g32Var);
        }
    }

    public xy0(zy0 zy0Var, tb9 tb9Var, Context context) {
        this.c = (byte) 0;
        this.f = zy0Var;
        this.e = tb9Var;
        this.d = context;
    }
}
