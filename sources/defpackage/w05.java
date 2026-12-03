package defpackage;

import android.content.Context;
import android.view.View;
public final class w05 extends q0b {
    public final byte u3 = 0;
    public final mz0 v3;

    public w05(i15 i15Var, Context context, int i, long j, stb stbVar) {
        super(context, i, j, stbVar, null);
        this.v3 = i15Var;
    }

    @Override
    public final int K() {
        switch (this.u3) {
            case 1:
                return ((q0b) this.v3).K();
            default:
                return super.K();
        }
    }

    @Override
    public final c41 j() {
        switch (this.u3) {
            case 0:
                i15 i15Var = (i15) this.v3;
                return new c41(i15Var.c, i15Var.H0);
            default:
                return super.j();
        }
    }

    public w05(q0b q0bVar, Context context, int i, long j, stb stbVar, View view) {
        super(context, i, j, stbVar, view);
        this.v3 = q0bVar;
    }
}
