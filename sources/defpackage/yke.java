package defpackage;

import android.opengl.GLES20;
import java.util.ArrayDeque;
import java.util.Iterator;
public final class yke {
    public final ArrayDeque a;
    public final ArrayDeque b;
    public final byte c;
    public final boolean d;

    public yke(int i, boolean z) {
        this.d = z;
        this.c = i;
        this.a = new ArrayDeque(i);
        this.b = new ArrayDeque(i);
    }

    public final void a(g55 g55Var, int i, int i2) {
        int i3;
        g55 g55Var2;
        int i4;
        int i5;
        ArrayDeque arrayDeque = this.a;
        wyh.q(arrayDeque.isEmpty());
        wyh.q(this.b.isEmpty());
        for (int i6 = 0; i6 < this.c; i6++) {
            if (this.d) {
                agg.a(i, i2);
                int[] iArr = new int[1];
                GLES20.glGenTextures(1, iArr, 0);
                agg.d();
                i3 = iArr[0];
                agg.b(3553, i3, 9729);
                i4 = i;
                i5 = i2;
                GLES20.glTexImage2D(3553, 0, 34842, i4, i5, 0, 6408, 5131, null);
                agg.d();
                g55Var2 = g55Var;
            } else {
                agg.a(i, i2);
                int[] iArr2 = new int[1];
                GLES20.glGenTextures(1, iArr2, 0);
                agg.d();
                i3 = iArr2[0];
                agg.b(3553, i3, 9729);
                GLES20.glTexImage2D(3553, 0, 6408, i, i2, 0, 6408, 5121, null);
                agg.d();
                g55Var2 = g55Var;
                i4 = i;
                i5 = i2;
            }
            arrayDeque.add(g55Var2.j(i3, i4, i5));
        }
    }

    public final void b() {
        Iterator e = e();
        while (true) {
            s16 s16Var = (s16) e;
            if (s16Var.hasNext()) {
                ((n55) s16Var.next()).a();
            } else {
                this.a.clear();
                this.b.clear();
                return;
            }
        }
    }

    public final void c(g55 g55Var, int i, int i2) {
        if (!((s16) e()).hasNext()) {
            a(g55Var, i, i2);
            return;
        }
        n55 n55Var = (n55) ((s16) e()).next();
        if (n55Var.c == i && n55Var.d == i2) {
            return;
        }
        b();
        a(g55Var, i, i2);
    }

    public final int d() {
        if (!((s16) e()).hasNext()) {
            return this.c;
        }
        return this.a.size();
    }

    public final Iterator e() {
        Iterable[] iterableArr = {this.a, this.b};
        for (int i = 0; i < 2; i++) {
            iterableArr[i].getClass();
        }
        return new zr4(iterableArr).iterator();
    }

    public final n55 f() {
        ArrayDeque arrayDeque = this.a;
        if (!arrayDeque.isEmpty()) {
            n55 n55Var = (n55) arrayDeque.remove();
            this.b.add(n55Var);
            return n55Var;
        }
        rfe.b("Textures are all in use. Please release in-use textures before calling useTexture.");
        return null;
    }
}
