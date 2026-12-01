package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class yo8 extends FrameLayout implements az7 {
    public final vsb a;
    public final ArrayList b;
    public final xo8 c;
    public final xo8 d;
    public final xo8 e;
    public final boolean f;

    public yo8(Context context, vsb vsbVar) {
        super(context);
        i56[] values;
        this.b = new ArrayList();
        this.a = vsbVar;
        for (i56 i56Var : i56.values()) {
            if (i56Var.e) {
                this.b.add(i56Var);
            }
            if (this.b.size() == 3) {
                break;
            }
        }
        if (this.b.size() < 3) {
            zd4.g(new IllegalArgumentException("There should be at least 3 premium icons!"), true);
            this.f = true;
            return;
        }
        this.c = a(context, 0);
        this.d = a(context, 1);
        this.e = a(context, 2);
        setClipChildren(false);
    }

    public final xo8 a(Context context, int i) {
        i56 i56Var = (i56) this.b.get(i);
        ?? lrVar = new lr(context);
        zza zzaVar = new zza(20);
        lrVar.e = zzaVar;
        Paint paint = new Paint(1);
        lrVar.f = paint;
        zzaVar.r = (byte) 12;
        zzaVar.s = (byte) 8;
        zzaVar.t = (byte) 6;
        if (i == 1) {
            zzaVar.N = 1001;
        }
        if (i == 0) {
            zzaVar.N = 1002;
        }
        zzaVar.O = this.a;
        zzaVar.P = zsb.Qk;
        zzaVar.c();
        paint.setColor(-1);
        lrVar.setLayoutParams(rxe.d(-2, -2.0f, 17, 0.0f, 52.0f, 0.0f, 0.0f));
        lrVar.setForeground(i56Var.c);
        lrVar.setBackgroundResource(i56Var.b);
        lrVar.setPadding(gl.M(8.0f));
        lrVar.setBackgroundOuterPadding(gl.M(32.0f));
        addView(lrVar);
        return lrVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f) {
            return;
        }
        int min = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        int M = gl.M(76.0f);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        layoutParams.height = M;
        layoutParams.width = M;
        float f = M;
        layoutParams.bottomMargin = (int) ((min * 0.1f) + f);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.d.getLayoutParams();
        layoutParams2.height = M;
        layoutParams2.width = M;
        int i3 = (int) (f * 0.95f);
        layoutParams2.rightMargin = i3;
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.e.getLayoutParams();
        layoutParams3.height = M;
        layoutParams3.width = M;
        layoutParams3.leftMargin = i3;
    }

    @Override
    public void setOffset(float f) {
        if (this.f) {
            return;
        }
        float abs = Math.abs(f / getMeasuredWidth());
        float interpolation = q53.i.getInterpolation(abs);
        int right = getRight();
        xo8 xo8Var = this.e;
        xo8Var.setTranslationX(((xo8Var.getWidth() * 1.5f) + (right - xo8Var.getRight()) + gl.M(32.0f)) * interpolation);
        xo8Var.setTranslationY(gl.M(16.0f) * interpolation);
        float f2 = 1.0f;
        float i = Utilities.i(gl.S1(1.0f, 1.5f, interpolation), 1.0f, 0.0f);
        xo8Var.setScaleX(i);
        xo8Var.setScaleY(i);
        int top = getTop();
        xo8 xo8Var2 = this.c;
        xo8Var2.setTranslationY((((top - xo8Var2.getTop()) - (xo8Var2.getHeight() * 1.8f)) - gl.M(32.0f)) * abs);
        xo8Var2.setTranslationX(gl.M(16.0f) * abs);
        float i2 = Utilities.i(gl.S1(1.0f, 1.8f, abs), 1.0f, 0.0f);
        xo8Var2.setScaleX(i2);
        xo8Var2.setScaleY(i2);
        float interpolation2 = q53.g.getInterpolation(abs);
        int left = getLeft();
        xo8 xo8Var3 = this.d;
        xo8Var3.setTranslationX((((left - xo8Var3.getLeft()) - (xo8Var3.getWidth() * 2.5f)) + gl.M(32.0f)) * interpolation2);
        xo8Var3.setTranslationY(((xo8Var3.getHeight() * 2.5f) + (getBottom() - xo8Var3.getBottom()) + gl.M(32.0f)) * interpolation2);
        float i3 = Utilities.i(gl.S1(1.0f, 2.5f, abs), 1.0f, 0.0f);
        xo8Var3.setScaleX(i3);
        xo8Var3.setScaleY(i3);
        if (abs < 0.4f) {
            f2 = abs / 0.4f;
        }
        xo8Var.h = f2;
        xo8Var2.h = f2;
        xo8Var3.h = f2;
    }
}
