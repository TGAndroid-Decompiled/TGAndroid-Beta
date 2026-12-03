package defpackage;

import android.app.Activity;
import android.content.Context;
public final class wa extends qfc {
    public final byte n3 = 3;
    public final Object o3;

    public wa(Context context, int i, rn8 rn8Var, ez8 ez8Var, ez8 ez8Var2, stb stbVar, sla slaVar) {
        super(context, i, 0, false, rn8Var, ez8Var, ez8Var2, stbVar, 3, 1);
        this.o3 = slaVar;
    }

    @Override
    public final boolean I0(float f) {
        int i;
        switch (this.n3) {
            case 1:
                x22 x22Var = ((h32) this.o3).d;
                int M = pl.M(30.0f) + x22Var.f3.b[0];
                if (!x22Var.l1) {
                    i = x22Var.T.c;
                } else {
                    i = 0;
                }
                if (f < M + i) {
                    return false;
                }
                return true;
            default:
                return super.I0(f);
        }
    }

    @Override
    public final void M1() {
        switch (this.n3) {
            case 1:
                h32 h32Var = (h32) this.o3;
                h32Var.d.q1(h32Var, 0);
                return;
            default:
                return;
        }
    }

    @Override
    public final void R1() {
        switch (this.n3) {
            case 2:
                pl.e0(((kgb) this.o3).b, new lm7(this, (byte) 2));
                return;
            default:
                return;
        }
    }

    @Override
    public final Integer a1(int i) {
        switch (this.n3) {
            case 2:
                return 0;
            default:
                return super.a1(i);
        }
    }

    @Override
    public final void o0(int i) {
        db dbVar;
        switch (this.n3) {
            case 0:
                if (!canScrollVertically(1) && (dbVar = ((fb) this.o3).E) != null && dbVar.h) {
                    dbVar.d();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        byte b = this.n3;
        Object obj = this.o3;
        switch (b) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                h32 h32Var = (h32) obj;
                h32Var.d.q1(h32Var, 0);
                return;
            case 2:
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
            case 3:
                super.onLayout(z, i, i2, i3, i4);
                ((sla) obj).r();
                return;
            case 4:
                super.onLayout(z, i, i2, i3, i4);
                ((nfc) obj).c = -1;
                return;
        }
    }

    public wa(kgb kgbVar, Activity activity, int i, jn7 jn7Var, bq6 bq6Var, x73 x73Var) {
        super(activity, i, 0, false, jn7Var, bq6Var, null, x73Var, -1, 0);
        this.o3 = kgbVar;
    }

    public wa(fb fbVar, Activity activity, int i, c cVar, ua uaVar, qo5 qo5Var) {
        super(activity, i, 0, false, cVar, uaVar, null, qo5Var);
        this.o3 = fbVar;
    }

    public wa(h32 h32Var, Context context, int i, c cVar, b32 b32Var, b32 b32Var2, stb stbVar) {
        super(context, i, 0, false, cVar, b32Var, b32Var2, stbVar);
        this.o3 = h32Var;
    }

    public wa(nfc nfcVar, nfc nfcVar2, aab aabVar, mfc mfcVar, mfc mfcVar2) {
        super(nfcVar2, aabVar, mfcVar, mfcVar2);
        this.o3 = nfcVar;
    }
}
