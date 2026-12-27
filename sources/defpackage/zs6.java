package defpackage;
public final class zs6 implements Runnable {
    public final byte a;
    public final bt6 b;

    public zs6(bt6 bt6Var, byte b) {
        this.a = b;
        this.b = bt6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        bt6 bt6Var = this.b;
        switch (b) {
            case 0:
                tj9 tj9Var = bt6Var.e;
                tj9Var.getAnimatedDrawable().J(0, false, false);
                tj9Var.d();
                gs6 gs6Var = bt6Var.a;
                if (gs6Var != null) {
                    gs6Var.f[0].requestFocus();
                    return;
                }
                return;
            case 1:
                bt6Var.x = false;
                while (true) {
                    wo2[] wo2VarArr = bt6Var.a.f;
                    if (i < wo2VarArr.length) {
                        wo2VarArr[i].B(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
            case 2:
                bt6Var.postDelayed(new zs6(bt6Var, (byte) 3), 150L);
                zs6 zs6Var = bt6Var.y;
                bt6Var.removeCallbacks(zs6Var);
                bt6Var.postDelayed(zs6Var, 3000L);
                bt6Var.x = true;
                return;
            default:
                gs6 gs6Var2 = bt6Var.a;
                gs6Var2.e = false;
                gs6Var2.f[0].requestFocus();
                while (true) {
                    wo2[] wo2VarArr2 = gs6Var2.f;
                    if (i < wo2VarArr2.length) {
                        wo2VarArr2[i].B(0.0f);
                        i++;
                    } else {
                        return;
                    }
                }
        }
    }
}
