package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class xa9 extends FrameLayout {
    public final la9 a;
    public final la9 b;
    public final pg0 c;
    public gg8 d;
    public wa9 e;
    public int f;

    public xa9(Activity activity) {
        super(activity);
        this.f = 0;
        setWillNotDraw(false);
        ?? imageView = new ImageView(activity);
        this.a = imageView;
        ?? imageView2 = new ImageView(activity);
        this.b = imageView2;
        imageView.f(2131624222, 37, 37, null);
        imageView2.f(2131624212, 37, 37, null);
        imageView2.setAlpha(0.0f);
        addView((View) imageView, k1f.c(37.0f, 37));
        addView((View) imageView2, k1f.c(37.0f, 37));
        pg0 h0 = nwb.h0(bm.M(37.0f), 0, vo2.o(-1, 76));
        this.c = h0;
        h0.setCallback(this);
        setClickable(true);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        wa9 wa9Var;
        int action = motionEvent.getAction();
        int i2 = 0;
        if (action != 0) {
            if (action != 1) {
                if (action == 3 && (wa9Var = this.e) != null) {
                    xa9[] xa9VarArr = (xa9[]) ((rp0) ((p68) wa9Var).b).d;
                    int length = xa9VarArr.length;
                    while (i2 < length) {
                        xa9 xa9Var = xa9VarArr[i2];
                        la9 la9Var = xa9Var.a;
                        la9 la9Var2 = xa9Var.b;
                        la9Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        la9Var2.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        i2++;
                    }
                }
            } else {
                wa9 wa9Var2 = this.e;
                if (wa9Var2 != null) {
                    xa9[] xa9VarArr2 = (xa9[]) ((rp0) ((p68) wa9Var2).b).d;
                    for (int i3 = 0; i3 <= this.f; i3++) {
                        xa9 xa9Var2 = xa9VarArr2[i3];
                        la9 la9Var3 = xa9Var2.a;
                        la9 la9Var4 = xa9Var2.b;
                        la9Var3.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        la9Var4.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    }
                }
                if (this.d != null) {
                    int[] iArr = new int[2];
                    getLocationOnScreen(iArr);
                    int i4 = iArr[0];
                    int i5 = iArr[1];
                    gg8 gg8Var = this.d;
                    float width = (getWidth() / 2.0f) + i4;
                    float height = (getHeight() / 2.0f) + i5;
                    int i6 = this.f + 1;
                    rp0 rp0Var = (rp0) gg8Var.b;
                    Activity activity = (Activity) gg8Var.c;
                    if (i6 >= 4) {
                        ?? imageView = new ImageView(activity);
                        int M = bm.M(133.0f);
                        imageView.f(2131624177, 133, 133, null);
                        int[] iArr2 = new int[2];
                        rp0Var.getLocationOnScreen(iArr2);
                        int i7 = iArr2[0];
                        int i8 = iArr2[1];
                        rp0Var.addView((View) imageView, k1f.c(133.0f, 133));
                        float f = M / 2.0f;
                        imageView.setTranslationX((width - i7) - f);
                        imageView.setTranslationY((height - i8) - f);
                        imageView.setOnAnimationEndListener(new va9(rp0Var, imageView, (byte) 0));
                        imageView.d();
                    }
                    osc oscVar = (osc) rp0Var.e;
                    if (oscVar != null) {
                        oscVar.b.M = i6;
                    }
                }
            }
        } else {
            wa9 wa9Var3 = this.e;
            if (wa9Var3 != null) {
                xa9[] xa9VarArr3 = (xa9[]) ((rp0) ((p68) wa9Var3).b).d;
                while (true) {
                    i = this.f;
                    if (i2 > i) {
                        break;
                    }
                    xa9 xa9Var3 = xa9VarArr3[i2];
                    la9 la9Var5 = xa9Var3.a;
                    la9 la9Var6 = xa9Var3.b;
                    la9Var5.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    la9Var6.animate().alpha(1.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    i2++;
                }
                for (int i9 = i + 1; i9 < xa9VarArr3.length; i9++) {
                    xa9 xa9Var4 = xa9VarArr3[i9];
                    la9 la9Var7 = xa9Var4.a;
                    la9 la9Var8 = xa9Var4.b;
                    la9Var7.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    la9Var8.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        pg0 pg0Var = this.c;
        if (pg0Var != null) {
            pg0Var.setState(getDrawableState());
        }
    }

    @Override
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        pg0 pg0Var = this.c;
        if (pg0Var != null) {
            pg0Var.jumpToCurrentState();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        pg0 pg0Var = this.c;
        pg0Var.setBounds(0, 0, width, height);
        pg0Var.draw(canvas);
    }

    public void setAllStarsProvider(wa9 wa9Var) {
        this.e = wa9Var;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.c != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
