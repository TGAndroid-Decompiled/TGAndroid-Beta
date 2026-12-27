package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class yi1 implements qhe {
    public final byte a;
    public final Object b;
    public final Context c;
    public final int d;
    public final long e;
    public final krd f;

    public yi1(Object obj, Context context, int i, long j, krd krdVar, byte b) {
        this.a = b;
        this.b = obj;
        this.c = context;
        this.d = i;
        this.e = j;
        this.f = krdVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                final d01 d01Var = (d01) obj2;
                final TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                final Context context = this.c;
                final int i = this.d;
                final long j = this.e;
                final krd krdVar = this.f;
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r8;
                        d01 d01Var2 = d01Var;
                        TLRPC.UserFull userFull2 = userFull;
                        switch (b2) {
                            case 0:
                                if (userFull2 != null && userFull2.starref_program != null) {
                                    d01Var2.dismiss();
                                    lj1.R0(context, i, userFull2.starref_program, j, krdVar, true);
                                    return;
                                }
                                return;
                            default:
                                if (userFull2 != null && userFull2.starref_program != null) {
                                    d01Var2.dismiss();
                                    lj1.R0(context, i, userFull2.starref_program, j, krdVar, true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            case 1:
                final d01 d01Var2 = (d01) obj2;
                final TLRPC.UserFull userFull2 = (TLRPC.UserFull) obj;
                final Context context2 = this.c;
                final int i2 = this.d;
                final long j2 = this.e;
                final krd krdVar2 = this.f;
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r8;
                        d01 d01Var22 = d01Var2;
                        TLRPC.UserFull userFull22 = userFull2;
                        switch (b2) {
                            case 0:
                                if (userFull22 != null && userFull22.starref_program != null) {
                                    d01Var22.dismiss();
                                    lj1.R0(context2, i2, userFull22.starref_program, j2, krdVar2, true);
                                    return;
                                }
                                return;
                            default:
                                if (userFull22 != null && userFull22.starref_program != null) {
                                    d01Var22.dismiss();
                                    lj1.R0(context2, i2, userFull22.starref_program, j2, krdVar2, true);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                ((d01[]) obj2)[0].dismiss();
                lj1.S0(this.c, this.d, (j2c) obj, this.e, this.f);
                return;
        }
    }
}
