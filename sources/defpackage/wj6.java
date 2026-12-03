package defpackage;
public final class wj6 implements Runnable {
    public final byte a;
    public final yj6 b;

    public wj6(yj6 yj6Var, byte b) {
        this.a = b;
        this.b = yj6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        yj6 yj6Var = this.b;
        switch (b) {
            case 0:
                o79 o79Var = yj6Var.e;
                o79Var.getAnimatedDrawable().J(0, false, false);
                o79Var.d();
                ej6 ej6Var = yj6Var.a;
                if (ej6Var != null) {
                    ej6Var.f[0].requestFocus();
                    return;
                }
                return;
            case 1:
                yj6Var.x = false;
                while (true) {
                    fm2[] fm2VarArr = yj6Var.a.f;
                    if (i < fm2VarArr.length) {
                        fm2VarArr[i].B(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
            case 2:
                yj6Var.postDelayed(new wj6(yj6Var, (byte) 3), 150L);
                wj6 wj6Var = yj6Var.y;
                yj6Var.removeCallbacks(wj6Var);
                yj6Var.postDelayed(wj6Var, 3000L);
                yj6Var.x = true;
                return;
            default:
                ej6 ej6Var2 = yj6Var.a;
                ej6Var2.e = false;
                ej6Var2.f[0].requestFocus();
                while (true) {
                    fm2[] fm2VarArr2 = ej6Var2.f;
                    if (i < fm2VarArr2.length) {
                        fm2VarArr2[i].B(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
