package defpackage;

import android.content.Context;
import android.opengl.GLES20;
import java.io.IOException;
import java.util.ArrayDeque;
public final class yk9 extends ei0 {
    public final fg0 h;
    public final ype[] i;
    public int j;

    public yk9(Context context, boolean z) {
        super(2, z);
        try {
            fg0 fg0Var = new fg0(context, 2131624343, 2131624038);
            this.h = fg0Var;
            float[] g = agg.g();
            fg0Var.h("uTexTransformationMatrix", g);
            fg0Var.h("uTransformationMatrix", g);
            fg0Var.h("uRgbMatrix", g);
            fg0Var.f("aFramePosition", agg.r());
            this.i = new ype[2];
        } catch (IOException | p55 e) {
            throw hef.a(e, -9223372036854775807L);
        }
    }

    @Override
    public final void c(g55 g55Var, n55 n55Var, long j) {
        boolean z;
        n55 n55Var2;
        if (this.j < 2) {
            z = true;
        } else {
            z = false;
        }
        wyh.q(z);
        super.c(g55Var, n55Var, j);
        int i = this.j;
        this.j = i + 1;
        ArrayDeque arrayDeque = this.a.b;
        if (arrayDeque.isEmpty()) {
            n55Var2 = null;
        } else {
            n55Var2 = (n55) arrayDeque.getLast();
        }
        n55Var2.getClass();
        this.i[i] = new ype(n55Var2, j);
    }

    @Override
    public final void flush() {
        this.j = 0;
        super.flush();
    }

    @Override
    public final void h(int i, long j) {
        fg0 fg0Var = this.h;
        try {
            GLES20.glUseProgram(fg0Var.a);
            agg.d();
            fg0Var.j(i, 0, "uTexSampler");
            fg0Var.b();
            GLES20.glDrawArrays(5, 0, 4);
        } catch (p55 e) {
            throw hef.a(e, -9223372036854775807L);
        }
    }

    public final void j(long j) {
        int i = this.j;
        if (i >= 2) {
            ype[] ypeVarArr = this.i;
            ype ypeVar = ypeVarArr[1];
            if (j >= ypeVar.b) {
                ype ypeVar2 = ypeVarArr[0];
                ypeVarArr[0] = ypeVar;
                this.j = i - 1;
                super.d(ypeVar2.a);
            }
        }
    }

    public final void k() {
        for (int i = 0; i < this.j; i++) {
            super.d(this.i[i].a);
        }
        this.j = 0;
    }

    @Override
    public final void release() {
        try {
            this.a.b();
            try {
                this.h.c();
            } catch (p55 e) {
                throw new hef(e);
            }
        } catch (p55 e2) {
            throw new hef(e2);
        }
    }

    @Override
    public final void d(n55 n55Var) {
    }
}
