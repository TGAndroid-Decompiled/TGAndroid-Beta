package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class yc9 extends FrameLayout {
    public final lc9 a;
    public final lc9 b;
    public final qw9 c;
    public ve8 d;
    public xc9 e;
    public int f;

    public yc9(Activity activity) {
        super(activity);
        this.f = 0;
        setWillNotDraw(false);
        ?? imageView = new ImageView(activity);
        this.a = imageView;
        ?? imageView2 = new ImageView(activity);
        this.b = imageView2;
        imageView.f(2131624236, 37, 37, null);
        imageView2.f(2131624226, 37, 37, null);
        imageView2.setAlpha(0.0f);
        addView((View) imageView, euh.c(37.0f, 37));
        addView((View) imageView2, euh.c(37.0f, 37));
        qw9 g0 = yle.g0(nm.M(37.0f), 0, so2.p(-1, 76));
        this.c = g0;
        g0.setCallback(this);
        setClickable(true);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        xc9 xc9Var;
        int action = motionEvent.getAction();
        int i2 = 0;
        if (action != 0) {
            if (action != 1) {
                if (action == 3 && (xc9Var = this.e) != null) {
                    yc9[] yc9VarArr = (yc9[]) ((fq0) ((o79) xc9Var).b).d;
                    int length = yc9VarArr.length;
                    while (i2 < length) {
                        yc9 yc9Var = yc9VarArr[i2];
                        lc9 lc9Var = yc9Var.a;
                        lc9 lc9Var2 = yc9Var.b;
                        lc9Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        lc9Var2.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        i2++;
                    }
                }
            } else {
                xc9 xc9Var2 = this.e;
                if (xc9Var2 != null) {
                    yc9[] yc9VarArr2 = (yc9[]) ((fq0) ((o79) xc9Var2).b).d;
                    for (int i3 = 0; i3 <= this.f; i3++) {
                        yc9 yc9Var2 = yc9VarArr2[i3];
                        lc9 lc9Var3 = yc9Var2.a;
                        lc9 lc9Var4 = yc9Var2.b;
                        lc9Var3.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        lc9Var4.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    }
                }
                if (this.d != null) {
                    int[] iArr = new int[2];
                    getLocationOnScreen(iArr);
                    int i4 = iArr[0];
                    int i5 = iArr[1];
                    ve8 ve8Var = this.d;
                    float width = (getWidth() / 2.0f) + i4;
                    float height = (getHeight() / 2.0f) + i5;
                    int i6 = this.f + 1;
                    fq0 fq0Var = (fq0) ve8Var.b;
                    Activity activity = (Activity) ve8Var.c;
                    if (i6 >= 4) {
                        ?? imageView = new ImageView(activity);
                        int M = nm.M(133.0f);
                        imageView.f(2131624194, 133, 133, null);
                        int[] iArr2 = new int[2];
                        fq0Var.getLocationOnScreen(iArr2);
                        int i7 = iArr2[0];
                        int i8 = iArr2[1];
                        fq0Var.addView((View) imageView, euh.c(133.0f, 133));
                        float f = M / 2.0f;
                        imageView.setTranslationX((width - i7) - f);
                        imageView.setTranslationY((height - i8) - f);
                        imageView.setOnAnimationEndListener(new wc9(fq0Var, imageView, (byte) 0));
                        imageView.d();
                    }
                    ukf ukfVar = (ukf) fq0Var.e;
                    if (ukfVar != null) {
                        ukfVar.b.P = i6;
                    }
                }
            }
        } else {
            xc9 xc9Var3 = this.e;
            if (xc9Var3 != null) {
                yc9[] yc9VarArr3 = (yc9[]) ((fq0) ((o79) xc9Var3).b).d;
                while (true) {
                    i = this.f;
                    if (i2 > i) {
                        break;
                    }
                    yc9 yc9Var3 = yc9VarArr3[i2];
                    lc9 lc9Var5 = yc9Var3.a;
                    lc9 lc9Var6 = yc9Var3.b;
                    lc9Var5.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    lc9Var6.animate().alpha(1.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    i2++;
                }
                for (int i9 = i + 1; i9 < yc9VarArr3.length; i9++) {
                    yc9 yc9Var4 = yc9VarArr3[i9];
                    lc9 lc9Var7 = yc9Var4.a;
                    lc9 lc9Var8 = yc9Var4.b;
                    lc9Var7.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    lc9Var8.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        qw9 qw9Var = this.c;
        if (qw9Var != null) {
            qw9Var.setState(getDrawableState());
        }
    }

    @Override
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        qw9 qw9Var = this.c;
        if (qw9Var != null) {
            qw9Var.jumpToCurrentState();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        qw9 qw9Var = this.c;
        qw9Var.setBounds(0, 0, width, height);
        qw9Var.draw(canvas);
    }

    public void setAllStarsProvider(xc9 xc9Var) {
        this.e = xc9Var;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.c != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
