package defpackage;

import android.widget.ImageView;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
public class x89 extends ImageView {
    public HashMap a;
    public u89 b;
    public v89 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Integer h;
    public boolean n;

    public final void a() {
        u89 u89Var = this.b;
        if (u89Var != null) {
            u89Var.stop();
        }
        v89 v89Var = this.c;
        if (v89Var != null) {
            v89Var.K();
            this.c = null;
        }
        this.b = null;
        setImageDrawable(null);
    }

    public final boolean b() {
        u89 u89Var = this.b;
        if (u89Var != null && u89Var.l0) {
            return true;
        }
        return false;
    }

    public final void d() {
        u89 u89Var = this.b;
        if (u89Var != null || this.c != null) {
            this.f = true;
            if (this.e) {
                if (u89Var != null) {
                    u89Var.start();
                }
                v89 v89Var = this.c;
                if (v89Var != null) {
                    v89Var.w0(false);
                }
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        f(i, i2, i3, null);
    }

    public final void f(int i, int i2, int i3, int[] iArr) {
        setAnimation(new u89(i, pl.M(i2), pl.M(i3), false, iArr));
    }

    public final void g(int r19, int r20, org.telegram.tgnet.TLRPC.Document r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x89.g(int, int, org.telegram.tgnet.TLRPC$Document):void");
    }

    public u89 getAnimatedDrawable() {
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
        u89 u89Var = this.b;
        if (u89Var != null) {
            u89Var.M(i, str);
        }
    }

    public final void i() {
        u89 u89Var = this.b;
        if (u89Var != null || this.c != null) {
            this.f = false;
            if (this.e) {
                if (u89Var != null) {
                    u89Var.stop();
                }
                v89 v89Var = this.c;
                if (v89Var != null) {
                    v89Var.x0();
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
        v89 v89Var = this.c;
        if (v89Var != null) {
            v89Var.I();
            if (this.f) {
                this.c.w0(false);
            }
        }
        u89 u89Var = this.b;
        if (u89Var != null) {
            u89Var.setCallback(this);
            if (this.f) {
                this.b.start();
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
        u89 u89Var = this.b;
        if (u89Var != null) {
            u89Var.stop();
        }
        v89 v89Var = this.c;
        if (v89Var != null) {
            v89Var.K();
        }
    }

    public void setAnimation(u89 u89Var) {
        if (this.b == u89Var) {
            return;
        }
        v89 v89Var = this.c;
        if (v89Var != null) {
            v89Var.K();
            this.c = null;
        }
        this.b = u89Var;
        u89Var.N(this);
        if (this.d) {
            this.b.G(1);
        }
        HashMap hashMap = this.a;
        if (hashMap != null) {
            this.b.a0 = true;
            for (Map.Entry entry : hashMap.entrySet()) {
                u89 u89Var2 = this.b;
                Integer num = (Integer) entry.getValue();
                num.getClass();
                u89Var2.s.put((String) entry.getKey(), num);
                u89Var2.C();
            }
            this.b.j();
        }
        this.b.F(true);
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
        v89 v89Var = this.c;
        if (v89Var != null) {
            v89Var.m0(num.intValue());
        }
    }

    public void setOnAnimationEndListener(Runnable runnable) {
        u89 u89Var = this.b;
        if (u89Var != null) {
            u89Var.u0 = runnable;
        }
    }

    public void setOnlyLastFrame(boolean z) {
        this.n = z;
    }

    public void setProgress(float f) {
        u89 u89Var = this.b;
        if (u89Var != null) {
            u89Var.P(true, f);
        }
    }

    public void c() {
    }
}
