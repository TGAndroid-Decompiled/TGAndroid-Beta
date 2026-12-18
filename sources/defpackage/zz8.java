package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class zz8 extends FrameLayout implements y98 {
    public final f6c a;
    public final ArrayList b;
    public final yz8 c;
    public final yz8 d;
    public final yz8 e;
    public final boolean f;

    public zz8(Context context, f6c f6cVar) {
        super(context);
        ce6[] values;
        this.b = new ArrayList();
        this.a = f6cVar;
        for (ce6 ce6Var : ce6.values()) {
            if (ce6Var.e) {
                this.b.add(ce6Var);
            }
            if (this.b.size() == 3) {
                break;
            }
        }
        if (this.b.size() < 3) {
            pj4.g(new IllegalArgumentException("There should be at least 3 premium icons!"), true);
            this.f = true;
            return;
        }
        this.c = a(context, 0);
        this.d = a(context, 1);
        this.e = a(context, 2);
        setClipChildren(false);
    }

    public final yz8 a(Context context, int i) {
        ce6 ce6Var = (ce6) this.b.get(i);
        ?? nsVar = new ns(context);
        vcb vcbVar = new vcb(20);
        nsVar.e = vcbVar;
        Paint paint = new Paint(1);
        nsVar.f = paint;
        vcbVar.r = (byte) 12;
        vcbVar.s = (byte) 8;
        vcbVar.t = (byte) 6;
        if (i == 1) {
            vcbVar.N = 1001;
        }
        if (i == 0) {
            vcbVar.N = 1002;
        }
        vcbVar.O = this.a;
        vcbVar.P = j6c.Ik;
        vcbVar.c();
        paint.setColor(-1);
        nsVar.setLayoutParams(zdf.d(-2, -2.0f, 17, 0.0f, 52.0f, 0.0f, 0.0f));
        nsVar.setForeground(ce6Var.c);
        nsVar.setBackgroundResource(ce6Var.b);
        nsVar.setPadding(cm.M(8.0f));
        nsVar.setBackgroundOuterPadding(cm.M(32.0f));
        addView(nsVar);
        return nsVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f) {
            return;
        }
        int min = Math.min(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        int M = cm.M(76.0f);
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
        float interpolation = i83.i.getInterpolation(abs);
        int right = getRight();
        yz8 yz8Var = this.e;
        yz8Var.setTranslationX(((yz8Var.getWidth() * 1.5f) + (right - yz8Var.getRight()) + cm.M(32.0f)) * interpolation);
        yz8Var.setTranslationY(cm.M(16.0f) * interpolation);
        float f2 = 1.0f;
        float i = Utilities.i(cm.U1(1.0f, 1.5f, interpolation), 1.0f, 0.0f);
        yz8Var.setScaleX(i);
        yz8Var.setScaleY(i);
        int top = getTop();
        yz8 yz8Var2 = this.c;
        yz8Var2.setTranslationY((((top - yz8Var2.getTop()) - (yz8Var2.getHeight() * 1.8f)) - cm.M(32.0f)) * abs);
        yz8Var2.setTranslationX(cm.M(16.0f) * abs);
        float i2 = Utilities.i(cm.U1(1.0f, 1.8f, abs), 1.0f, 0.0f);
        yz8Var2.setScaleX(i2);
        yz8Var2.setScaleY(i2);
        float interpolation2 = i83.g.getInterpolation(abs);
        int left = getLeft();
        yz8 yz8Var3 = this.d;
        yz8Var3.setTranslationX((((left - yz8Var3.getLeft()) - (yz8Var3.getWidth() * 2.5f)) + cm.M(32.0f)) * interpolation2);
        yz8Var3.setTranslationY(((yz8Var3.getHeight() * 2.5f) + (getBottom() - yz8Var3.getBottom()) + cm.M(32.0f)) * interpolation2);
        float i3 = Utilities.i(cm.U1(1.0f, 2.5f, abs), 1.0f, 0.0f);
        yz8Var3.setScaleX(i3);
        yz8Var3.setScaleY(i3);
        if (abs < 0.4f) {
            f2 = abs / 0.4f;
        }
        yz8Var.h = f2;
        yz8Var2.h = f2;
        yz8Var3.h = f2;
    }
}
