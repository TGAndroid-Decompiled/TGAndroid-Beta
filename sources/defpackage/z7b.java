package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
public final class z7b implements View.OnClickListener {
    public final byte a = 1;
    public final int b;
    public final boolean c;
    public final ule d;
    public final long e;
    public final KeyEvent.Callback f;
    public final Object h;
    public final Object n;
    public final Context r;
    public final Object s;

    public z7b(w61 w61Var, int i, itc itcVar, dz0[] dz0VarArr, long j, Activity activity, ule uleVar, boolean z, String str) {
        this.f = w61Var;
        this.b = i;
        this.h = itcVar;
        this.n = dz0VarArr;
        this.e = j;
        this.r = activity;
        this.d = uleVar;
        this.c = z;
        this.s = str;
    }

    @Override
    public final void onClick(View view) {
        int i;
        String str;
        byte b = this.a;
        Object obj = this.s;
        boolean z = this.c;
        Object obj2 = this.n;
        Object obj3 = this.h;
        KeyEvent.Callback callback = this.f;
        switch (b) {
            case 0:
                w61 w61Var = (w61) callback;
                itc itcVar = (itc) obj3;
                dz0[] dz0VarArr = (dz0[]) obj2;
                Activity activity = (Activity) this.r;
                String str2 = (String) obj;
                if (!w61Var.U) {
                    int i2 = this.b;
                    h7b v = h7b.v(i2, false);
                    long j = this.e;
                    v00 v00Var = new v00(w61Var, itcVar, i2, dz0VarArr, j, (byte) 12);
                    if (v.f.amount < itcVar.pricing.amount) {
                        long j2 = itcVar.pricing.amount;
                        if (z) {
                            i = 8;
                        } else if (j < 0) {
                            i = 2;
                        } else {
                            i = 7;
                        }
                        new a9b(activity, this.d, j2, i, str2, v00Var, j).show();
                        return;
                    }
                    v00Var.run();
                    return;
                }
                return;
            default:
                cab cabVar = (cab) callback;
                dc7 dc7Var = (dc7) obj3;
                yv1 yv1Var = (yv1) obj2;
                bxb bxbVar = (bxb) obj;
                if (!cabVar.M1) {
                    long value = cabVar.r1.getValue();
                    if ((cabVar.K1 != null || (dc7Var != null && yv1Var != null)) && cabVar.Q1 == null) {
                        int i3 = this.b;
                        if (mk7.w1(i3).B2()) {
                            csg.b(i3);
                            return;
                        }
                        h7b v2 = h7b.v(i3, false);
                        sh7 sh7Var = new sh7(cabVar, value, v2, dc7Var, yv1Var, (byte) 21);
                        if (v2.e && v2.m().amount < value) {
                            Context context = this.r;
                            ule uleVar = this.d;
                            long j3 = this.e;
                            if (z) {
                                new a9b(context, uleVar, value, 17, gj3.r(i3, j3), sh7Var, j3).show();
                                return;
                            }
                            if (bxbVar == null) {
                                str = "";
                            } else {
                                str = bxbVar.title;
                            }
                            new a9b(context, uleVar, value, 5, str, sh7Var, j3).show();
                            return;
                        }
                        sh7Var.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public z7b(cab cabVar, dc7 dc7Var, yv1 yv1Var, int i, boolean z, Context context, ule uleVar, long j, bxb bxbVar) {
        this.f = cabVar;
        this.h = dc7Var;
        this.n = yv1Var;
        this.b = i;
        this.c = z;
        this.r = context;
        this.d = uleVar;
        this.e = j;
        this.s = bxbVar;
    }
}
