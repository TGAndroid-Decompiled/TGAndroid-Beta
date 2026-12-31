package defpackage;

import android.content.Context;
public final class xg1 implements yjf {
    public final byte a;
    public final Object b;
    public final Context c;
    public final int d;
    public final long e;
    public final wue f;

    public xg1(Object obj, Context context, int i, long j, wue wueVar, byte b) {
        this.a = b;
        this.b = obj;
        this.c = context;
        this.d = i;
        this.e = j;
        this.f = wueVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                final sy0 sy0Var = (sy0) obj2;
                final t8d t8dVar = (t8d) obj;
                final Context context = this.c;
                final int i = this.d;
                final long j = this.e;
                final wue wueVar = this.f;
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r8;
                        sy0 sy0Var2 = sy0Var;
                        t8d t8dVar2 = t8dVar;
                        switch (b2) {
                            case 0:
                                if (t8dVar2 != null && t8dVar2.starref_program != null) {
                                    sy0Var2.dismiss();
                                    mh1.R0(context, i, t8dVar2.starref_program, j, wueVar, true);
                                    return;
                                }
                                return;
                            default:
                                if (t8dVar2 != null && t8dVar2.starref_program != null) {
                                    sy0Var2.dismiss();
                                    mh1.R0(context, i, t8dVar2.starref_program, j, wueVar, true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 1:
                final sy0 sy0Var2 = (sy0) obj2;
                final t8d t8dVar2 = (t8d) obj;
                final Context context2 = this.c;
                final int i2 = this.d;
                final long j2 = this.e;
                final wue wueVar2 = this.f;
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r8;
                        sy0 sy0Var22 = sy0Var2;
                        t8d t8dVar22 = t8dVar2;
                        switch (b2) {
                            case 0:
                                if (t8dVar22 != null && t8dVar22.starref_program != null) {
                                    sy0Var22.dismiss();
                                    mh1.R0(context2, i2, t8dVar22.starref_program, j2, wueVar2, true);
                                    return;
                                }
                                return;
                            default:
                                if (t8dVar22 != null && t8dVar22.starref_program != null) {
                                    sy0Var22.dismiss();
                                    mh1.R0(context2, i2, t8dVar22.starref_program, j2, wueVar2, true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                ((sy0[]) obj2)[0].dismiss();
                mh1.S0(this.c, this.d, (iub) obj, this.e, this.f);
                return;
        }
    }
}
