package defpackage;

import android.widget.ImageView;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
public class yi9 extends ImageView {
    public HashMap a;
    public vi9 b;
    public wi9 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Integer h;
    public boolean n;

    public final void a() {
        vi9 vi9Var = this.b;
        if (vi9Var != null) {
            vi9Var.stop();
        }
        wi9 wi9Var = this.c;
        if (wi9Var != null) {
            wi9Var.J();
            this.c = null;
        }
        this.b = null;
        setImageDrawable(null);
    }

    public final boolean b() {
        vi9 vi9Var = this.b;
        if (vi9Var != null && vi9Var.m0) {
            return true;
        }
        return false;
    }

    public final void d() {
        vi9 vi9Var = this.b;
        if (vi9Var != null || this.c != null) {
            this.f = true;
            if (this.e) {
                if (vi9Var != null) {
                    vi9Var.start();
                }
                wi9 wi9Var = this.c;
                if (wi9Var != null) {
                    wi9Var.v0(false);
                }
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        f(i, i2, i3, null);
    }

    public final void f(int i, int i2, int i3, int[] iArr) {
        setAnimation(new vi9(i, cn.M(i2), cn.M(i3), false, iArr));
    }

    public final void g(int r19, int r20, org.telegram.tgnet.TLRPC.Document r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yi9.g(int, int, org.telegram.tgnet.TLRPC$Document):void");
    }

    public vi9 getAnimatedDrawable() {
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
        vi9 vi9Var = this.b;
        if (vi9Var != null) {
            vi9Var.M(i, str);
        }
    }

    public final void i() {
        vi9 vi9Var = this.b;
        if (vi9Var != null || this.c != null) {
            this.f = false;
            if (this.e) {
                if (vi9Var != null) {
                    vi9Var.stop();
                }
                wi9 wi9Var = this.c;
                if (wi9Var != null) {
                    wi9Var.w0();
                }
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e = true;
        wi9 wi9Var = this.c;
        if (wi9Var != null) {
            wi9Var.H();
            if (this.f) {
                this.c.v0(false);
            }
        }
        vi9 vi9Var = this.b;
        if (vi9Var != null) {
            vi9Var.setCallback(this);
            if (this.f) {
                this.b.start();
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e = false;
        vi9 vi9Var = this.b;
        if (vi9Var != null) {
            vi9Var.stop();
        }
        wi9 wi9Var = this.c;
        if (wi9Var != null) {
            wi9Var.J();
        }
    }

    public void setAnimation(vi9 vi9Var) {
        if (this.b == vi9Var) {
            return;
        }
        wi9 wi9Var = this.c;
        if (wi9Var != null) {
            wi9Var.J();
            this.c = null;
        }
        this.b = vi9Var;
        vi9Var.N(this);
        if (this.d) {
            this.b.G(1);
        }
        HashMap hashMap = this.a;
        if (hashMap != null) {
            this.b.d0 = true;
            for (Map.Entry entry : hashMap.entrySet()) {
                vi9 vi9Var2 = this.b;
                Integer num = (Integer) entry.getValue();
                num.getClass();
                vi9Var2.s.put((String) entry.getKey(), num);
                vi9Var2.C();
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
        wi9 wi9Var = this.c;
        if (wi9Var != null) {
            wi9Var.l0(num.intValue());
        }
    }

    public void setOnAnimationEndListener(Runnable runnable) {
        vi9 vi9Var = this.b;
        if (vi9Var != null) {
            vi9Var.v0 = runnable;
        }
    }

    public void setOnlyLastFrame(boolean z) {
        this.n = z;
    }

    public void setProgress(float f) {
        vi9 vi9Var = this.b;
        if (vi9Var != null) {
            vi9Var.P(true, f);
        }
    }

    public void c() {
    }
}
