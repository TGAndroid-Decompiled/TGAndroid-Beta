package defpackage;

import android.os.Bundle;
import org.telegram.ui.ActionBar.e;
public final class zh3 implements Runnable {
    public final byte a;
    public final bk3 b;

    public zh3(bk3 bk3Var, byte b) {
        this.a = b;
        this.b = bk3Var;
    }

    @Override
    public final void run() {
        int i;
        int i2;
        byte b = this.a;
        bk3 bk3Var = this.b;
        switch (b) {
            case 0:
                jl3 jl3Var = bk3Var.S0;
                if (jl3Var.P && jl3Var.C3().H()) {
                    jl3Var.I0.h();
                    return;
                } else {
                    jl3Var.Z4(true, true);
                    return;
                }
            case 1:
                bk3Var.S0.I0.j(0L);
                return;
            case 2:
                Bundle bundle = new Bundle();
                jl3 jl3Var2 = bk3Var.S0;
                i = ((e) jl3Var2).currentAccount;
                bundle.putLong("dialog_id", zhf.h(i).e());
                bundle.putInt("type", 1);
                bundle.putInt("start_from", 9);
                jl3Var2.presentFragment(new jq6(bundle, null));
                return;
            default:
                Bundle bundle2 = new Bundle();
                jl3 jl3Var3 = bk3Var.S0;
                i2 = ((e) jl3Var3).currentAccount;
                bundle2.putLong("dialog_id", zhf.h(i2).e());
                bundle2.putInt("type", 1);
                jl3Var3.presentFragment(new jq6(bundle2, null));
                return;
        }
    }
}
