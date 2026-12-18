package defpackage;

import android.content.Context;
import android.opengl.GLES20;
import java.io.IOException;
import java.util.ArrayDeque;
public final class yq9 extends ai0 {
    public final ag0 h;
    public final pac[] i;
    public int j;

    public yq9(Context context, boolean z) {
        super(2, z);
        try {
            ag0 ag0Var = new ag0(context, 2131624342, 2131624038);
            this.h = ag0Var;
            float[] g = c0e.g();
            ag0Var.h("uTexTransformationMatrix", g);
            ag0Var.h("uTransformationMatrix", g);
            ag0Var.h("uRgbMatrix", g);
            ag0Var.f("aFramePosition", c0e.r());
            this.i = new pac[2];
        } catch (IOException | n85 e) {
            throw kyc.a(e, -9223372036854775807L);
        }
    }

    @Override
    public final void c(e85 e85Var, l85 l85Var, long j) {
        boolean z;
        l85 l85Var2;
        if (this.j < 2) {
            z = true;
        } else {
            z = false;
        }
        nif.q(z);
        super.c(e85Var, l85Var, j);
        int i = this.j;
        this.j = i + 1;
        ArrayDeque arrayDeque = this.a.b;
        if (arrayDeque.isEmpty()) {
            l85Var2 = null;
        } else {
            l85Var2 = (l85) arrayDeque.getLast();
        }
        l85Var2.getClass();
        this.i[i] = new pac(l85Var2, j);
    }

    @Override
    public final void flush() {
        this.j = 0;
        super.flush();
    }

    @Override
    public final void h(int i, long j) {
        ag0 ag0Var = this.h;
        try {
            GLES20.glUseProgram(ag0Var.a);
            c0e.d();
            ag0Var.j(i, 0, "uTexSampler");
            ag0Var.b();
            GLES20.glDrawArrays(5, 0, 4);
        } catch (n85 e) {
            throw kyc.a(e, -9223372036854775807L);
        }
    }

    public final void j(long j) {
        int i = this.j;
        if (i >= 2) {
            pac[] pacVarArr = this.i;
            pac pacVar = pacVarArr[1];
            if (j >= pacVar.b) {
                pac pacVar2 = pacVarArr[0];
                pacVarArr[0] = pacVar;
                this.j = i - 1;
                super.d(pacVar2.a);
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
            } catch (n85 e) {
                throw new kyc(e);
            }
        } catch (n85 e2) {
            throw new kyc(e2);
        }
    }

    @Override
    public final void d(l85 l85Var) {
    }
}
