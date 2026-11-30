package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class y49 extends FrameLayout {
    public final m49 a;
    public final m49 b;
    public final hf0 c;
    public ka8 d;
    public x49 e;
    public int f;

    public y49(Activity activity) {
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
        addView((View) imageView, que.c(37.0f, 37));
        addView((View) imageView2, que.c(37.0f, 37));
        hf0 h0 = pqb.h0(gl.M(37.0f), 0, en2.o(-1, 76));
        this.c = h0;
        h0.setCallback(this);
        setClickable(true);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        x49 x49Var;
        int action = motionEvent.getAction();
        int i2 = 0;
        if (action != 0) {
            if (action != 1) {
                if (action == 3 && (x49Var = this.e) != null) {
                    y49[] y49VarArr = (y49[]) ((jo0) ((t08) x49Var).b).d;
                    int length = y49VarArr.length;
                    while (i2 < length) {
                        y49 y49Var = y49VarArr[i2];
                        m49 m49Var = y49Var.a;
                        m49 m49Var2 = y49Var.b;
                        m49Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        m49Var2.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        i2++;
                    }
                }
            } else {
                x49 x49Var2 = this.e;
                if (x49Var2 != null) {
                    y49[] y49VarArr2 = (y49[]) ((jo0) ((t08) x49Var2).b).d;
                    for (int i3 = 0; i3 <= this.f; i3++) {
                        y49 y49Var2 = y49VarArr2[i3];
                        m49 m49Var3 = y49Var2.a;
                        m49 m49Var4 = y49Var2.b;
                        m49Var3.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        m49Var4.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    }
                }
                if (this.d != null) {
                    int[] iArr = new int[2];
                    getLocationOnScreen(iArr);
                    int i4 = iArr[0];
                    int i5 = iArr[1];
                    ka8 ka8Var = this.d;
                    float width = (getWidth() / 2.0f) + i4;
                    float height = (getHeight() / 2.0f) + i5;
                    int i6 = this.f + 1;
                    jo0 jo0Var = (jo0) ka8Var.b;
                    Activity activity = (Activity) ka8Var.c;
                    if (i6 >= 4) {
                        ?? imageView = new ImageView(activity);
                        int M = gl.M(133.0f);
                        imageView.f(2131624176, 133, 133, null);
                        int[] iArr2 = new int[2];
                        jo0Var.getLocationOnScreen(iArr2);
                        int i7 = iArr2[0];
                        int i8 = iArr2[1];
                        jo0Var.addView((View) imageView, que.c(133.0f, 133));
                        float f = M / 2.0f;
                        imageView.setTranslationX((width - i7) - f);
                        imageView.setTranslationY((height - i8) - f);
                        imageView.setOnAnimationEndListener(new w49(jo0Var, imageView, (byte) 0));
                        imageView.d();
                    }
                    omc omcVar = (omc) jo0Var.e;
                    if (omcVar != null) {
                        omcVar.b.M = i6;
                    }
                }
            }
        } else {
            x49 x49Var3 = this.e;
            if (x49Var3 != null) {
                y49[] y49VarArr3 = (y49[]) ((jo0) ((t08) x49Var3).b).d;
                while (true) {
                    i = this.f;
                    if (i2 > i) {
                        break;
                    }
                    y49 y49Var3 = y49VarArr3[i2];
                    m49 m49Var5 = y49Var3.a;
                    m49 m49Var6 = y49Var3.b;
                    m49Var5.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    m49Var6.animate().alpha(1.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    i2++;
                }
                for (int i9 = i + 1; i9 < y49VarArr3.length; i9++) {
                    y49 y49Var4 = y49VarArr3[i9];
                    m49 m49Var7 = y49Var4.a;
                    m49 m49Var8 = y49Var4.b;
                    m49Var7.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    m49Var8.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        hf0 hf0Var = this.c;
        if (hf0Var != null) {
            hf0Var.setState(getDrawableState());
        }
    }

    @Override
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        hf0 hf0Var = this.c;
        if (hf0Var != null) {
            hf0Var.jumpToCurrentState();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        hf0 hf0Var = this.c;
        hf0Var.setBounds(0, 0, width, height);
        hf0Var.draw(canvas);
    }

    public void setAllStarsProvider(x49 x49Var) {
        this.e = x49Var;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.c != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
