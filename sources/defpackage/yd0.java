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
public abstract class yd0 extends FrameLayout implements ss7 {
    public static final int J = 0;
    public td0 H;
    public boolean I;
    public final OvershootInterpolator a;
    public final ke b;
    public final rd0 c;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout d;
    public final sd0 e;
    public final wue f;
    public final f45 h;
    public AnimatorSet n;
    public boolean r;
    public zd0[] s;
    public final View w;
    public boolean x;
    public String y;

    public yd0(Context context, wue wueVar, sd0 sd0Var) {
        super(context);
        this.a = new OvershootInterpolator(1.02f);
        f45 f45Var = new f45();
        this.h = f45Var;
        en0 en0Var = new en0(f45Var, f45Var, f45Var);
        this.e = sd0Var;
        this.f = wueVar;
        en0Var.h = new xrf(this);
        en0Var.i = this;
        View view = new View(context);
        this.w = view;
        view.setOnClickListener(new j1(this, (byte) 17));
        addView(view, g2i.c(-1.0f, -1));
        ke keVar = new ke((byte) 2, context, this);
        this.b = keVar;
        addView(keVar, g2i.c(-1.0f, -1));
        rd0 rd0Var = new rd0(context, wueVar);
        this.c = rd0Var;
        jk jkVar = yqf.a;
        rd0Var.setOutlineProvider(new wqf(0, pm.M(12.0f)));
        rd0Var.setElevation(pm.M(4.0f));
        rd0Var.setClipToOutline(true);
        keVar.addView(rd0Var, g2i.e(0, 0, 1));
        if (Build.VERSION.SDK_INT >= 28) {
            rd0Var.setOutlineSpotShadowColor(Integer.MIN_VALUE);
            rd0Var.setOutlineAmbientShadowColor(Integer.MIN_VALUE);
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232595, 0, wueVar, context);
        this.d = actionBarPopupWindow$ActionBarPopupWindowLayout;
        cn0 c = en0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout, null, false);
        c.q(u3h.k(wueVar));
        c.r(pm.M(8.0f));
        c.V.e = true;
        c.s(pm.M(12.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(c);
        keVar.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, g2i.h(-2.0f, -2.0f, 8388611));
    }

    public final void a(ud0 ud0Var) {
        boolean z;
        boolean z2;
        boolean z3;
        this.s = ud0Var.i;
        if (ud0Var.c != null) {
            z = true;
        } else {
            z = false;
        }
        rd0 rd0Var = this.c;
        rd0Var.c = z;
        rd0Var.invalidate();
        this.y = ud0Var.f;
        td0 td0Var = this.H;
        if (td0Var != null) {
            if (td0Var.g) {
                td0Var.g = false;
                td0Var.b.n(td0Var.a, td0Var.e);
            }
            this.H = null;
        }
        td0 td0Var2 = ud0Var.j;
        if (td0Var2 != null) {
            this.H = td0Var2;
            xd0 xd0Var = new xd0(this, ud0Var, (byte) 0);
            if (!td0Var2.g) {
                td0Var2.g = true;
                td0Var2.f = xd0Var;
                td0Var2.b.a(td0Var2.a, td0Var2.e);
                switch (td0Var2.h) {
                    case 0:
                        gg7.w1(zhf.w0).h3(td0Var2.d, ((iqb) td0Var2.c).id, false);
                        break;
                    default:
                        gg7.w1(zhf.w0).r3(td0Var2.d, (s8d) td0Var2.c, false);
                        break;
                }
            }
        }
        int i = zhf.w0;
        tq5 tq5Var = ud0Var.c;
        String str = ud0Var.e;
        tq5 tq5Var2 = ud0Var.a;
        tq5 tq5Var3 = ud0Var.b;
        String str2 = ud0Var.d;
        BitmapDrawable bitmapDrawable = ud0Var.g;
        Object obj = ud0Var.h;
        wf0 wf0Var = rd0Var.a;
        wf0Var.getImageReceiver().d = i;
        wf0Var.getImageReceiver().W(tq5Var, str, tq5Var2, null, tq5Var3, str2, bitmapDrawable, 0L, null, obj, 1);
        wf0Var.f();
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.d;
        actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        int i2 = 0;
        while (true) {
            zd0[] zd0VarArr = this.s;
            if (i2 < zd0VarArr.length) {
                zd0 zd0Var = zd0VarArr[i2];
                String M0 = rf6.M0(zd0Var.b, zd0Var.a);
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
                c8 c = t7.c(z2, z3, actionBarPopupWindow$ActionBarPopupWindowLayout2, zd0Var.c, M0, false, this.f);
                c.setTag(Integer.valueOf(i2));
                c.setOnClickListener(new s(this, zd0Var, (byte) 23));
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
            timeInterpolator = t43.h;
        }
        ofFloat.setInterpolator(timeInterpolator);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final yd0 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b = r3;
                boolean z2 = z;
                yd0 yd0Var = this.b;
                switch (b) {
                    case 0:
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = yd0Var.d;
                        ke keVar = yd0Var.b;
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue = 1.0f - floatValue;
                        }
                        float a = o3i.a(floatValue, 0.0f, 1.0f);
                        float f = (0.3f * floatValue) + 0.7f;
                        keVar.setScaleX(f);
                        keVar.setScaleY(f);
                        keVar.setAlpha(a);
                        float f2 = 1.0f - floatValue;
                        yd0Var.c.setTranslationY(pm.M(40.0f) * f2);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((-pm.M(70.0f)) * f2);
                        float f3 = (floatValue * 0.05f) + 0.95f;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleX(f3);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleY(f3);
                        return;
                    default:
                        float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue2 = 1.0f - floatValue2;
                        }
                        yd0Var.w.setAlpha(floatValue2);
                        yd0Var.invalidate();
                        return;
                }
            }
        });
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            public final yd0 b;

            {
                this.b = this;
            }

            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b = r3;
                boolean z2 = z;
                yd0 yd0Var = this.b;
                switch (b) {
                    case 0:
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = yd0Var.d;
                        ke keVar = yd0Var.b;
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue = 1.0f - floatValue;
                        }
                        float a = o3i.a(floatValue, 0.0f, 1.0f);
                        float f = (0.3f * floatValue) + 0.7f;
                        keVar.setScaleX(f);
                        keVar.setScaleY(f);
                        keVar.setAlpha(a);
                        float f2 = 1.0f - floatValue;
                        yd0Var.c.setTranslationY(pm.M(40.0f) * f2);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((-pm.M(70.0f)) * f2);
                        float f3 = (floatValue * 0.05f) + 0.95f;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleX(f3);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleY(f3);
                        return;
                    default:
                        float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue2 = 1.0f - floatValue2;
                        }
                        yd0Var.w.setAlpha(floatValue2);
                        yd0Var.invalidate();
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
        this.n.addListener(new a8(this, z, (byte) 4));
        this.n.start();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        rd0 rd0Var = this.c;
        boolean z = rd0Var.c;
        RadialProgress2 radialProgress2 = rd0Var.b;
        if (z && !TextUtils.isEmpty(this.y)) {
            if (i == ws7.a2) {
                if (TextUtils.equals((String) objArr[0], this.y)) {
                    radialProgress2.n(true, 1.0f);
                }
            } else if (i == ws7.Z1 && TextUtils.equals((String) objArr[0], this.y)) {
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
        ws7.f(zhf.w0).b(this, ws7.a2);
        ws7.f(zhf.w0).b(this, ws7.Z1);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.f(zhf.w0).n(this, ws7.a2);
        ws7.f(zhf.w0).n(this, ws7.Z1);
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        if (i != 0 && i2 != 0 && this.r) {
            this.w.setBackground(null);
            pm.h3(new mz(this, (byte) 10));
        }
        pm0.d(this.h, this);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.d;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.invalidate();
        }
    }
}
