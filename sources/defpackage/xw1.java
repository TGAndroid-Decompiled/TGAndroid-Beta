package defpackage;

import android.view.View;
public final class xw1 implements hyc {
    public final byte a;
    public final svb b;
    public final View c;
    public final i01 d;

    public xw1(i01 i01Var, svb svbVar, View view, byte b) {
        this.a = b;
        this.d = i01Var;
        this.b = svbVar;
        this.c = view;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        mvb mvbVar = null;
        View view = this.c;
        svb svbVar = this.b;
        i01 i01Var = this.d;
        switch (b) {
            case 0:
                cx1 cx1Var = (cx1) i01Var;
                Long l = (Long) obj;
                Runnable runnable = (Runnable) obj2;
                Long l2 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    cn.g3(new dl1(cx1Var, l2, (byte) 24));
                    cx1Var.dismiss();
                    svbVar.Y(null);
                } else {
                    if ((view instanceof mxa) && view.isAttachedToWindow()) {
                        mvbVar = ovb.b((mxa) view);
                    }
                    svbVar.Y(mvbVar);
                }
                cn.g3(runnable);
                return;
            default:
                meb mebVar = (meb) i01Var;
                Long l3 = (Long) obj;
                Runnable runnable2 = (Runnable) obj2;
                Long l4 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    cn.g3(new abb(mebVar, l4, (byte) 1));
                    svbVar.Y(null);
                    lcb lcbVar = mebVar.a3;
                    if (lcbVar != null) {
                        lcbVar.dismiss();
                        mebVar.a3 = null;
                    }
                } else {
                    if ((view instanceof mxa) && view.isAttachedToWindow()) {
                        mvbVar = ovb.b((mxa) view);
                    }
                    svbVar.Y(mvbVar);
                }
                cn.g3(runnable2);
                return;
        }
    }
}
