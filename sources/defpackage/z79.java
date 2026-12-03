package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class z79 extends FrameLayout {
    public final n79 a;
    public final n79 b;
    public final eg0 c;
    public ld8 d;
    public y79 e;
    public int f;

    public z79(Activity activity) {
        super(activity);
        this.f = 0;
        setWillNotDraw(false);
        ?? imageView = new ImageView(activity);
        this.a = imageView;
        ?? imageView2 = new ImageView(activity);
        this.b = imageView2;
        imageView.f(2131624221, 37, 37, null);
        imageView2.f(2131624211, 37, 37, null);
        imageView2.setAlpha(0.0f);
        addView((View) imageView, sye.c(37.0f, 37));
        addView((View) imageView2, sye.c(37.0f, 37));
        eg0 h0 = wtb.h0(ol.M(37.0f), 0, lo2.o(-1, 76));
        this.c = h0;
        h0.setCallback(this);
        setClickable(true);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        y79 y79Var;
        int action = motionEvent.getAction();
        int i2 = 0;
        if (action != 0) {
            if (action != 1) {
                if (action == 3 && (y79Var = this.e) != null) {
                    z79[] z79VarArr = (z79[]) ((gp0) ((h48) y79Var).b).d;
                    int length = z79VarArr.length;
                    while (i2 < length) {
                        z79 z79Var = z79VarArr[i2];
                        n79 n79Var = z79Var.a;
                        n79 n79Var2 = z79Var.b;
                        n79Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        n79Var2.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        i2++;
                    }
                }
            } else {
                y79 y79Var2 = this.e;
                if (y79Var2 != null) {
                    z79[] z79VarArr2 = (z79[]) ((gp0) ((h48) y79Var2).b).d;
                    for (int i3 = 0; i3 <= this.f; i3++) {
                        z79 z79Var2 = z79VarArr2[i3];
                        n79 n79Var3 = z79Var2.a;
                        n79 n79Var4 = z79Var2.b;
                        n79Var3.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        n79Var4.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    }
                }
                if (this.d != null) {
                    int[] iArr = new int[2];
                    getLocationOnScreen(iArr);
                    int i4 = iArr[0];
                    int i5 = iArr[1];
                    ld8 ld8Var = this.d;
                    float width = (getWidth() / 2.0f) + i4;
                    float height = (getHeight() / 2.0f) + i5;
                    int i6 = this.f + 1;
                    gp0 gp0Var = (gp0) ld8Var.b;
                    Activity activity = (Activity) ld8Var.c;
                    if (i6 >= 4) {
                        ?? imageView = new ImageView(activity);
                        int M = ol.M(133.0f);
                        imageView.f(2131624176, 133, 133, null);
                        int[] iArr2 = new int[2];
                        gp0Var.getLocationOnScreen(iArr2);
                        int i7 = iArr2[0];
                        int i8 = iArr2[1];
                        gp0Var.addView((View) imageView, sye.c(133.0f, 133));
                        float f = M / 2.0f;
                        imageView.setTranslationX((width - i7) - f);
                        imageView.setTranslationY((height - i8) - f);
                        imageView.setOnAnimationEndListener(new x79(gp0Var, imageView, (byte) 0));
                        imageView.d();
                    }
                    ypc ypcVar = (ypc) gp0Var.e;
                    if (ypcVar != null) {
                        ypcVar.b.M = i6;
                    }
                }
            }
        } else {
            y79 y79Var3 = this.e;
            if (y79Var3 != null) {
                z79[] z79VarArr3 = (z79[]) ((gp0) ((h48) y79Var3).b).d;
                while (true) {
                    i = this.f;
                    if (i2 > i) {
                        break;
                    }
                    z79 z79Var3 = z79VarArr3[i2];
                    n79 n79Var5 = z79Var3.a;
                    n79 n79Var6 = z79Var3.b;
                    n79Var5.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    n79Var6.animate().alpha(1.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    i2++;
                }
                for (int i9 = i + 1; i9 < z79VarArr3.length; i9++) {
                    z79 z79Var4 = z79VarArr3[i9];
                    n79 n79Var7 = z79Var4.a;
                    n79 n79Var8 = z79Var4.b;
                    n79Var7.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    n79Var8.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        eg0 eg0Var = this.c;
        if (eg0Var != null) {
            eg0Var.setState(getDrawableState());
        }
    }

    @Override
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        eg0 eg0Var = this.c;
        if (eg0Var != null) {
            eg0Var.jumpToCurrentState();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        eg0 eg0Var = this.c;
        eg0Var.setBounds(0, 0, width, height);
        eg0Var.draw(canvas);
    }

    public void setAllStarsProvider(y79 y79Var) {
        this.e = y79Var;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.c != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
