package defpackage;

import android.content.Context;
public final class xi4 extends zm4 {
    public final byte b0;
    public final Object c0;

    public xi4(byte b, Context context, Object obj) {
        super(context, null);
        this.b0 = b;
        this.c0 = obj;
    }

    @Override
    public final int getAdditionalHeight() {
        y67 y67Var;
        switch (this.b0) {
            case 2:
                k89 k89Var = (k89) this.c0;
                if (!k89Var.L.isEmpty() && (y67Var = k89Var.N) != null) {
                    return pm.M(8.0f) + y67Var.getMeasuredHeight();
                }
                return 0;
            default:
                return super.getAdditionalHeight();
        }
    }

    @Override
    public final int getColumnsCount() {
        byte b = this.b0;
        Object obj = this.c0;
        switch (b) {
            case 0:
                return ((hj4) obj).s;
            case 1:
                return ((hj4) ((st) obj).e).s;
            default:
                return super.getColumnsCount();
        }
    }

    public xi4(k89 k89Var, Context context, wue wueVar) {
        super(context, wueVar);
        this.b0 = (byte) 2;
        this.c0 = k89Var;
    }
}
