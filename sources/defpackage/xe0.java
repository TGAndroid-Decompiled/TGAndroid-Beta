package defpackage;

import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.RadialProgress2;
public abstract class xe0 extends FrameLayout implements r28 {
    public static final int J = 0;
    public ue0 H;
    public boolean I;
    public final OvershootInterpolator a;
    public final me b;
    public final pe0 c;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout d;
    public final qe0 e;
    public final z6c f;
    public final eb5 h;
    public AnimatorSet n;
    public boolean r;
    public ye0[] s;
    public final View w;
    public boolean x;
    public String y;

    public xe0(Context context, z6c z6cVar, qe0 qe0Var) {
        super(context);
        this.a = new OvershootInterpolator(1.02f);
        eb5 eb5Var = new eb5();
        this.h = eb5Var;
        jo0 jo0Var = new jo0(eb5Var, eb5Var, eb5Var);
        this.e = qe0Var;
        this.f = z6cVar;
        jo0Var.h = new r4d(this);
        jo0Var.i = this;
        View view = new View(context);
        this.w = view;
        view.setOnClickListener(new j1(this, (byte) 17));
        addView(view, eff.c(-1.0f, -1));
        me meVar = new me((byte) 2, context, this);
        this.b = meVar;
        addView(meVar, eff.c(-1.0f, -1));
        pe0 pe0Var = new pe0(context, z6cVar);
        this.c = pe0Var;
        tk tkVar = s3d.a;
        pe0Var.setOutlineProvider(new q3d(0, cn.M(12.0f)));
        pe0Var.setElevation(cn.M(4.0f));
        pe0Var.setClipToOutline(true);
        meVar.addView(pe0Var, eff.e(0, 0, 1));
        if (Build.VERSION.SDK_INT >= 28) {
            pe0Var.setOutlineSpotShadowColor(Integer.MIN_VALUE);
            pe0Var.setOutlineAmbientShadowColor(Integer.MIN_VALUE);
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232595, 0, z6cVar, context);
        this.d = actionBarPopupWindow$ActionBarPopupWindowLayout;
        ho0 c = jo0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout, null, false);
        c.q(che.k(z6cVar));
        c.r(cn.M(8.0f));
        c.V.e = true;
        c.s(cn.M(12.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(c);
        meVar.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, eff.h(-2.0f, -2.0f, 8388611));
    }

    public final void a(se0 se0Var) {
        boolean z;
        boolean z2;
        boolean z3;
        this.s = se0Var.i;
        if (se0Var.c != null) {
            z = true;
        } else {
            z = false;
        }
        pe0 pe0Var = this.c;
        pe0Var.c = z;
        pe0Var.invalidate();
        this.y = se0Var.f;
        ue0 ue0Var = this.H;
        if (ue0Var != null) {
            if (ue0Var.g) {
                ue0Var.g = false;
                ue0Var.b.n(ue0Var.a, ue0Var.e);
            }
            this.H = null;
        }
        ue0 ue0Var2 = se0Var.j;
        if (ue0Var2 != null) {
            this.H = ue0Var2;
            we0 we0Var = new we0(this, se0Var, (byte) 0);
            if (!ue0Var2.g) {
                ue0Var2.g = true;
                ue0Var2.f = we0Var;
                ue0Var2.b.a(ue0Var2.a, ue0Var2.e);
                ue0Var2.a();
            }
        }
        int i = yuc.w0;
        tz5 tz5Var = se0Var.c;
        String str = se0Var.e;
        tz5 tz5Var2 = se0Var.a;
        tz5 tz5Var3 = se0Var.b;
        String str2 = se0Var.d;
        BitmapDrawable bitmapDrawable = se0Var.g;
        Object obj = se0Var.h;
        yg0 yg0Var = pe0Var.a;
        yg0Var.getImageReceiver().d = i;
        yg0Var.getImageReceiver().X(tz5Var, str, tz5Var2, null, tz5Var3, str2, bitmapDrawable, 0L, null, obj, 1);
        yg0Var.f();
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.d;
        actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        int i2 = 0;
        while (true) {
            ye0[] ye0VarArr = this.s;
            if (i2 < ye0VarArr.length) {
                ye0 ye0Var = ye0VarArr[i2];
                String M0 = uo6.M0(ye0Var.b, ye0Var.a);
                if (i2 == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i2 == this.s.length - 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                c8 c = t7.c(z2, z3, actionBarPopupWindow$ActionBarPopupWindowLayout2, ye0Var.c, M0, false, this.f);
                c.setTag(Integer.valueOf(i2));
                c.setOnClickListener(new s(this, ye0Var, (byte) 23));
                i2++;
                actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
            } else {
                b(true);
                return;
            }
        }
    }

    public final void b(final boolean z) {
        TimeInterpolator timeInterpolator;
        long j;
        if (this.r == z) {
            return;
        }
        this.r = z;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        if (z) {
            timeInterpolator = this.a;
        } else {
            timeInterpolator = k93.h;
        }
        ofFloat.setInterpolator(timeInterpolator);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final xe0 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b = r3;
                boolean z2 = z;
                xe0 xe0Var = this.b;
                switch (b) {
                    case 0:
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = xe0Var.d;
                        me meVar = xe0Var.b;
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue = 1.0f - floatValue;
                        }
                        float a = igf.a(floatValue, 0.0f, 1.0f);
                        float f = (0.3f * floatValue) + 0.7f;
                        meVar.setScaleX(f);
                        meVar.setScaleY(f);
                        meVar.setAlpha(a);
                        float f2 = 1.0f - floatValue;
                        xe0Var.c.setTranslationY(cn.M(40.0f) * f2);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((-cn.M(70.0f)) * f2);
                        float f3 = (floatValue * 0.05f) + 0.95f;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleX(f3);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleY(f3);
                        return;
                    default:
                        float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue2 = 1.0f - floatValue2;
                        }
                        xe0Var.w.setAlpha(floatValue2);
                        xe0Var.invalidate();
                        return;
                }
            }
        });
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final xe0 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b = r3;
                boolean z2 = z;
                xe0 xe0Var = this.b;
                switch (b) {
                    case 0:
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = xe0Var.d;
                        me meVar = xe0Var.b;
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue = 1.0f - floatValue;
                        }
                        float a = igf.a(floatValue, 0.0f, 1.0f);
                        float f = (0.3f * floatValue) + 0.7f;
                        meVar.setScaleX(f);
                        meVar.setScaleY(f);
                        meVar.setAlpha(a);
                        float f2 = 1.0f - floatValue;
                        xe0Var.c.setTranslationY(cn.M(40.0f) * f2);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((-cn.M(70.0f)) * f2);
                        float f3 = (floatValue * 0.05f) + 0.95f;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleX(f3);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleY(f3);
                        return;
                    default:
                        float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue2 = 1.0f - floatValue2;
                        }
                        xe0Var.w.setAlpha(floatValue2);
                        xe0Var.invalidate();
                        return;
                }
            }
        });
        AnimatorSet animatorSet = this.n;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.n = animatorSet2;
        if (z) {
            j = 190;
        } else {
            j = 150;
        }
        animatorSet2.setDuration(j);
        this.n.playTogether(ofFloat, ofFloat2);
        this.n.addListener(new a8((byte) 4, this, z));
        this.n.start();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        pe0 pe0Var = this.c;
        boolean z = pe0Var.c;
        RadialProgress2 radialProgress2 = pe0Var.b;
        if (z && !TextUtils.isEmpty(this.y)) {
            if (i == v28.a2) {
                if (TextUtils.equals((String) objArr[0], this.y)) {
                    radialProgress2.n(true, 1.0f);
                }
            } else if (i == v28.Z1 && TextUtils.equals((String) objArr[0], this.y)) {
                radialProgress2.n(true, Math.min(1.0f, ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue())));
            }
        }
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        KeyEvent.DispatcherState keyDispatcherState;
        if (keyEvent.getKeyCode() != 4 && keyEvent.getKeyCode() != 111) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (getKeyDispatcherState() == null) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
            KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
            if (keyDispatcherState2 != null) {
                keyDispatcherState2.startTracking(keyEvent, this);
            }
            return true;
        } else if (keyEvent.getAction() == 1 && (keyDispatcherState = getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent) && !keyEvent.isCanceled()) {
            b(false);
            return true;
        } else {
            return super.dispatchKeyEvent(keyEvent);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v28.f(yuc.w0).b(this, v28.a2);
        v28.f(yuc.w0).b(this, v28.Z1);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v28.f(yuc.w0).n(this, v28.a2);
        v28.f(yuc.w0).n(this, v28.Z1);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        if (i != 0 && i2 != 0 && this.r) {
            this.w.setBackground(null);
            cn.g3(new h00(this, (byte) 10));
        }
        un0.d(this.h, this);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.d;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.invalidate();
        }
    }
}
