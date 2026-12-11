package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.util.ArrayList;
public final class zf2 implements ixb {
    public boolean a = false;
    public final mg2 b;

    public zf2(mg2 mg2Var) {
        this.b = mg2Var;
    }

    @Override
    public final void a(float f) {
        ArrayList arrayList;
        mg2 mg2Var = this.b;
        kg2 kg2Var = mg2Var.m1;
        if (f == 0.0f && !this.a) {
            if (kg2Var != null && (arrayList = kg2Var.d) != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((lg2) obj).c = mg2Var.C1 ? 1 : 0;
                }
            }
            if (!mg2Var.E1) {
                for (int i2 = 0; i2 < kg2Var.b(); i2++) {
                    ((lg2) kg2Var.d.get(i2)).getClass();
                }
            }
            this.a = true;
        }
        z99 z99Var = mg2Var.u1;
        int i3 = jwb.Di;
        int w0 = jwb.w0(i3, mg2Var.H0);
        mg2Var.Z1 = w0;
        z99Var.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
        mg2Var.t0(jwb.w0(jwb.a7, mg2Var.H0));
        if (mg2Var.E1) {
            for (int i4 = 0; i4 < kg2Var.b(); i4++) {
                ((lg2) kg2Var.d.get(i4)).getClass();
            }
        }
        if (f == 1.0f && this.a) {
            mg2Var.E1 = false;
            this.a = false;
        }
        mg2Var.O0();
        f6a f6aVar = mg2Var.O1;
        if (f6aVar != null) {
            int M = am.M(0.0f);
            int w02 = jwb.w0(jwb.d6, mg2Var.H0);
            int o = vo2.o(jwb.w0(i3, mg2Var.H0), 76);
            f6aVar.setBackground(jwb.i0(M, M, M, M, w02, o, o));
        }
        io ioVar = mg2Var.P1;
        if (ioVar != null) {
            ioVar.setTextColor(jwb.w0(i3, mg2Var.H0));
        }
        int w03 = jwb.w0(jwb.h5, mg2Var.H0);
        mg2Var.a2 = w03;
        mg2Var.o0(w03);
    }

    @Override
    public final void b() {
        this.b.C0();
    }
}
