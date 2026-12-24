package defpackage;

import android.content.Context;
public final class yy8 implements v79 {
    public final byte a = 0;
    public final v79 b;
    public final kx5 c;

    public yy8(kx5 kx5Var, v79 v79Var) {
        this.c = kx5Var;
        this.b = v79Var;
    }

    @Override
    public final Object mo8get() {
        byte b = this.a;
        kx5 kx5Var = this.c;
        v79 v79Var = this.b;
        switch (b) {
            case 0:
                return new xy8((Context) kx5Var.a, (iqc) v79Var.mo8get());
            default:
                return new zk9((rs) v79Var.mo8get(), (a03) kx5Var.a);
        }
    }

    public yy8(v79 v79Var, kx5 kx5Var) {
        this.b = v79Var;
        this.c = kx5Var;
    }
}
