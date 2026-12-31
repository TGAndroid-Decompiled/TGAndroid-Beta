package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
public final class zk3 implements Runnable {
    public final byte a = 1;
    public final uh2 b;
    public final mf7 c;
    public final boolean d;

    public zk3(uh2 uh2Var, mf7 mf7Var, boolean z) {
        this.b = uh2Var;
        this.c = mf7Var;
        this.d = z;
    }

    @Override
    public final void run() {
        e yh4Var;
        byte b = this.a;
        boolean z = this.d;
        mf7 mf7Var = this.c;
        uh2 uh2Var = this.b;
        switch (b) {
            case 0:
                jl3 jl3Var = (jl3) uh2Var.c;
                if (z) {
                    yh4Var = new FiltersSetupActivity();
                } else {
                    yh4Var = new yh4(mf7Var, null);
                }
                jl3Var.presentFragment(yh4Var);
                return;
            default:
                ((jl3) uh2Var.c).getMessagesController().b5(mf7Var, !z);
                return;
        }
    }

    public zk3(uh2 uh2Var, boolean z, mf7 mf7Var) {
        this.b = uh2Var;
        this.d = z;
        this.c = mf7Var;
    }
}
