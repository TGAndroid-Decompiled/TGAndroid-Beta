package defpackage;

import android.view.View;
public final class zm4 {
    public final ko4 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e = true;
    public boolean f;
    public long g;

    public zm4(ko4 ko4Var) {
        this.a = ko4Var;
    }

    public final void a() {
        if (this.f) {
            boolean z = this.b;
            ko4 ko4Var = this.a;
            if (!z && !this.c && !this.d && this.e) {
                View view = ko4Var.a;
                il0 il0Var = ko4Var.l;
                view.removeOnLayoutChangeListener(il0Var);
                ko4Var.a.addOnLayoutChangeListener(il0Var);
                ko4Var.c();
                this.g = System.currentTimeMillis();
                return;
            }
            io4 io4Var = ko4Var.b;
            if (!io4Var.e()) {
                return;
            }
            io4Var.G = true;
            io4Var.x.start();
            io4Var.D.setEmpty();
        }
    }
}
