package defpackage;

import android.widget.ImageView;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
public class w69 extends ImageView {
    public HashMap a;
    public t69 b;
    public u69 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Integer h;
    public boolean n;

    public final void a() {
        t69 t69Var = this.b;
        if (t69Var != null) {
            t69Var.stop();
        }
        u69 u69Var = this.c;
        if (u69Var != null) {
            u69Var.K();
            this.c = null;
        }
        this.b = null;
        setImageDrawable(null);
    }

    public final boolean b() {
        t69 t69Var = this.b;
        if (t69Var != null && t69Var.l0) {
            return true;
        }
        return false;
    }

    public final void d() {
        t69 t69Var = this.b;
        if (t69Var != null || this.c != null) {
            this.f = true;
            if (this.e) {
                if (t69Var != null) {
                    t69Var.start();
                }
                u69 u69Var = this.c;
                if (u69Var != null) {
                    u69Var.w0(false);
                }
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        f(i, i2, i3, null);
    }

    public final void f(int i, int i2, int i3, int[] iArr) {
        setAnimation(new t69(i, gl.M(i2), gl.M(i3), false, iArr));
    }

    public final void g(int r19, int r20, org.telegram.tgnet.TLRPC.Document r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w69.g(int, int, org.telegram.tgnet.TLRPC$Document):void");
    }

    public t69 getAnimatedDrawable() {
        return this.b;
    }

    public ImageReceiver getImageReceiver() {
        return this.c;
    }

    public final void h(int i, String str) {
        HashMap hashMap = this.a;
        if (hashMap == null) {
            hashMap = new HashMap();
            this.a = hashMap;
        }
        hashMap.put(str, Integer.valueOf(i));
        t69 t69Var = this.b;
        if (t69Var != null) {
            t69Var.L(i, str);
        }
    }

    public final void i() {
        t69 t69Var = this.b;
        if (t69Var != null || this.c != null) {
            this.f = false;
            if (this.e) {
                if (t69Var != null) {
                    t69Var.stop();
                }
                u69 u69Var = this.c;
                if (u69Var != null) {
                    u69Var.x0();
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
        u69 u69Var = this.c;
        if (u69Var != null) {
            u69Var.I();
            if (this.f) {
                this.c.w0(false);
            }
        }
        t69 t69Var = this.b;
        if (t69Var != null) {
            t69Var.setCallback(this);
            if (this.f) {
                this.b.start();
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
        t69 t69Var = this.b;
        if (t69Var != null) {
            t69Var.stop();
        }
        u69 u69Var = this.c;
        if (u69Var != null) {
            u69Var.K();
        }
    }

    public void setAnimation(t69 t69Var) {
        if (this.b == t69Var) {
            return;
        }
        u69 u69Var = this.c;
        if (u69Var != null) {
            u69Var.K();
            this.c = null;
        }
        this.b = t69Var;
        t69Var.M(this);
        if (this.d) {
            this.b.F(1);
        }
        HashMap hashMap = this.a;
        if (hashMap != null) {
            this.b.a0 = true;
            for (Map.Entry entry : hashMap.entrySet()) {
                t69 t69Var2 = this.b;
                Integer num = (Integer) entry.getValue();
                num.getClass();
                t69Var2.s.put((String) entry.getKey(), num);
                t69Var2.B();
            }
            this.b.j();
        }
        this.b.E(true);
        setImageDrawable(this.b);
    }

    public void setAutoRepeat(boolean z) {
        this.d = z;
    }

    @Override
    public void setImageResource(int i) {
        super.setImageResource(i);
        this.b = null;
    }

    public void setLayerNum(Integer num) {
        this.h = num;
        u69 u69Var = this.c;
        if (u69Var != null) {
            u69Var.m0(num.intValue());
        }
    }

    public void setOnAnimationEndListener(Runnable runnable) {
        t69 t69Var = this.b;
        if (t69Var != null) {
            t69Var.u0 = runnable;
        }
    }

    public void setOnlyLastFrame(boolean z) {
        this.n = z;
    }

    public void setProgress(float f) {
        t69 t69Var = this.b;
        if (t69Var != null) {
            t69Var.O(true, f);
        }
    }

    public void c() {
    }
}
