package defpackage;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;
public final class y55 implements p55, rm0, y45 {
    public final p55 a;
    public dl9 c;
    public wt3 d;
    public int e;
    public p55 f;
    public l45 h;
    public boolean n;
    public boolean r;
    public RecordingCanvas s;
    public final oj9 w = new oj9(0, false);
    public final RenderNode b = bw1.k();

    public y55(p55 p55Var) {
        this.a = p55Var;
    }

    @Override
    public final int a() {
        l45 l45Var = this.h;
        if (l45Var == null) {
            l45Var = null;
        }
        if (l45Var != null) {
            return l45Var.a();
        }
        return 0;
    }

    @Override
    public final qm0 b() {
        qm0 qm0Var = new qm0(this, this, this);
        c(qm0Var);
        return qm0Var;
    }

    @Override
    public final void c(qm0 qm0Var) {
        this.w.add(qm0Var);
    }

    @Override
    public final void e(float f, float f2, int i, Canvas canvas, RectF rectF) {
        wt3 wt3Var;
        l45 l45Var = this.h;
        if (l45Var == null) {
            l45Var = null;
        }
        if (this.f != null || l45Var == null) {
            canvas.save();
            float f3 = 1.0f / i;
            canvas.scale(f3, f3);
            canvas.translate(-f, -f2);
            p55 p55Var = this.f;
            if (p55Var != null) {
                float f4 = i << 1;
                p55Var.f(rectF.left - f4, rectF.top - f4, rectF.right + f4, rectF.bottom + f4, canvas);
            }
            if (l45Var == null && Build.VERSION.SDK_INT >= 31 && (wt3Var = this.d) != null) {
                wt3Var.c(canvas, this.e);
            }
            canvas.restore();
        }
        if (l45Var != null) {
            l45Var.e(f, f2, i, canvas, rectF);
        }
    }

    @Override
    public final void f(float f, float f2, float f3, float f4, Canvas canvas) {
        if (!canvas.isHardwareAccelerated()) {
            p55 p55Var = this.a;
            if (p55Var != null) {
                p55Var.f(f, f2, f3, f4, canvas);
            }
        } else if (!this.r) {
            p55 p55Var2 = this.f;
            if (p55Var2 != null) {
                p55Var2.f(f, f2, f3, f4, canvas);
            }
            canvas.save();
            if (!this.n) {
                canvas.clipRect(f, f2, f3, f4);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                l45 l45Var = this.h;
                if (l45Var != null) {
                    l45Var.f(f, f2, f3, f4, canvas);
                } else {
                    wt3 wt3Var = this.d;
                    if (wt3Var != null) {
                        wt3Var.c(canvas, this.e);
                    }
                }
                canvas.restore();
            }
            canvas.drawRenderNode(this.b);
            canvas.restore();
        } else {
            cub.a();
        }
    }

    @Override
    public final int g() {
        wt3 wt3Var;
        ut3 ut3Var;
        l45 l45Var = this.h;
        if (l45Var == null) {
            l45Var = null;
        }
        if (l45Var != null) {
            return l45Var.g();
        }
        if (Build.VERSION.SDK_INT >= 31 && (wt3Var = this.d) != null) {
            int i = this.e;
            if (wt3Var.a && wt3Var.k != 0) {
                vt3 vt3Var = (vt3) wt3Var.j.get(0);
                if ((i == -2 || i == -4) && (ut3Var = vt3Var.c) != null) {
                    return ut3Var.e;
                }
                return vt3Var.b.e;
            }
            return 1;
        }
        return 1;
    }

    @Override
    public final int h() {
        l45 l45Var = this.h;
        if (l45Var == null) {
            l45Var = null;
        }
        if (l45Var != null) {
            return l45Var.h();
        }
        return 0;
    }

    @Override
    public final boolean i() {
        if (g() > 1) {
            return true;
        }
        return false;
    }

    public final RecordingCanvas j(int i, int i2) {
        if (!this.r) {
            this.r = true;
            this.b.setPosition(0, 0, i, i2);
            RecordingCanvas beginRecording = this.b.beginRecording(i, i2);
            this.s = beginRecording;
            return beginRecording;
        }
        cub.a();
        return null;
    }

    public final void k() {
        if (this.r) {
            this.b.endRecording();
            this.r = false;
            this.s = null;
            return;
        }
        cub.a();
    }

    public final boolean l(int i, int i2) {
        if (this.b.hasDisplayList() && this.b.getWidth() == i && this.b.getHeight() == i2) {
            return false;
        }
        return true;
    }

    public final void m(float f) {
        RenderEffect renderEffect;
        RenderNode renderNode = this.b;
        if (f > 0.0f) {
            renderEffect = RenderEffect.createBlurEffect(f, f, Shader.TileMode.CLAMP);
        } else {
            renderEffect = null;
        }
        renderNode.setRenderEffect(renderEffect);
    }

    public final void n(float f, RenderEffect renderEffect) {
        this.b.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(f, f, Shader.TileMode.CLAMP), renderEffect));
    }

    public final void o(int i, int i2) {
        this.b.setPosition(0, 0, i, i2);
    }
}
