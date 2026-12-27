package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.os.SystemClock;
import android.os.Vibrator;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
public final class wm5 implements a38 {
    public static wm5 i0 = null;
    public static boolean j0 = true;
    public boolean H;
    public boolean I;
    public boolean K;
    public int N;
    public int O;
    public int R;
    public int S;
    public float T;
    public float U;
    public float V;
    public float W;
    public final bn5 Z;
    public final um5 a;
    public final tj9 a0;
    public final me b;
    public boolean b0;
    public final ya1 c;
    public boolean c0;
    public final FrameLayout d;
    public boolean d0;
    public final xa1 e;
    public AnimatorSet e0;
    public final zm5 f;
    public final int h;
    public ValueAnimator h0;
    public WindowManager n;
    public boolean r;
    public WindowManager.LayoutParams s;
    public final bf0 w;
    public final qj9 x;
    public boolean y;
    public float J = 0.0f;
    public final int[] L = new int[2];
    public final float[] M = new float[2];
    public float P = -1.0f;
    public float Q = -1.0f;
    public final sm5 X = new sm5(this, (byte) 0);
    public final sm5 Y = new sm5(this, (byte) 1);
    public boolean f0 = false;
    public float g0 = 0.0f;

    public wm5(final Context context, int i) {
        this.h = i;
        um5 um5Var = new um5(this, context, ViewConfiguration.get(context).getScaledTouchSlop());
        this.a = um5Var;
        um5Var.setAlpha(0.7f);
        bn5 bn5Var = new bn5(context, i);
        this.Z = bn5Var;
        um5Var.addView(bn5Var, tzg.e(-1, -1, 17));
        bf0 bf0Var = new bf0(context, true);
        this.w = bf0Var;
        bf0Var.setStyle(5);
        bf0Var.setCentered(true);
        bf0Var.setVisibility(8);
        bf0Var.setDelegate(new lb5(this, (byte) 14));
        h(false);
        um5Var.addView(bf0Var, tzg.e(108, 36, 49));
        me meVar = new me((byte) 25, context, this);
        this.b = meVar;
        ya1 ya1Var = new ya1(this, context);
        this.c = ya1Var;
        meVar.addView(ya1Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        ?? imageView = new ImageView(context);
        this.a0 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        qj9 qj9Var = new qj9(2131624059, an.M(40.0f), an.M(40.0f), true, null);
        this.x = qj9Var;
        qj9Var.h = true;
        imageView.setAnimation(qj9Var);
        imageView.setColorFilter(-1);
        frameLayout.addView((View) imageView, tzg.d(40, 40.0f, 17, 0.0f, 0.0f, 0.0f, 25.0f));
        xa1 xa1Var = new xa1(this, context, (byte) 2);
        this.e = xa1Var;
        xa1Var.setOnClickListener(new t75(this, (byte) 4));
        xa1Var.setClipChildren(false);
        final ?? linearLayout = new LinearLayout(context);
        linearLayout.f = new RectF();
        Paint paint = new Paint(1);
        linearLayout.h = paint;
        linearLayout.x = true;
        linearLayout.setOrientation(1);
        linearLayout.y = i;
        paint.setAlpha(234);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
        vg0 vg0Var = new vg0(context);
        linearLayout.e = vg0Var;
        vg0Var.setRoundRadius(an.M(22.0f));
        frameLayout2.addView(vg0Var, tzg.c(44.0f, 44));
        int M = an.M(6.0f);
        int p = gr2.p(-1, 76);
        frameLayout2.setBackground(ord.h0(M, M, M, M, 0, p, p));
        frameLayout2.setOnClickListener(new t75(linearLayout, (byte) 5));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        TextView textView = new TextView(context);
        linearLayout.a = textView;
        textView.setTextColor(-1);
        textView.setTextSize(15.0f);
        textView.setMaxLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(an.o());
        TextView l = de9.l(linearLayout2, textView, tzg.o(-1, -2), context);
        linearLayout.b = l;
        l.setTextSize(12.0f);
        l.setTextColor(gr2.p(-1, 153));
        linearLayout2.addView(l, tzg.o(-1, -2));
        frameLayout2.addView(linearLayout2, tzg.d(-1, -2.0f, 16, 55.0f, 0.0f, 0.0f, 0.0f));
        linearLayout.addView(frameLayout2, tzg.t(-1, -2, 0, 10, 10, 10, 10));
        ate ateVar = new ate(context, 44.0f);
        linearLayout.c = ateVar;
        ateVar.setTextSize(12);
        ateVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                Context context2 = context;
                zm5 zm5Var = linearLayout;
                switch (b) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(zm5Var.getContext(), Settings.canDrawOverlays(context2));
                            return;
                        }
                        return;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().mutedByAdmin()) {
                                TextView[] textViewArr = zm5Var.d.h;
                                an.E3(textViewArr[0]);
                                an.E3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        return;
                                    }
                                    return;
                                } catch (Exception e) {
                                    mk4.g(e, true);
                                    return;
                                }
                            }
                            VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                            return;
                        }
                        return;
                    default:
                        pl5.h1(zm5Var.getContext(), new cj1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        return;
                }
            }
        });
        ateVar.setCheckable(true);
        ateVar.a(gr2.p(-1, 38), gr2.p(-1, 76));
        ate ateVar2 = new ate(context, 44.0f);
        linearLayout.d = ateVar2;
        ateVar2.setTextSize(12);
        ateVar2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                Context context2 = context;
                zm5 zm5Var = linearLayout;
                switch (b) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(zm5Var.getContext(), Settings.canDrawOverlays(context2));
                            return;
                        }
                        return;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().mutedByAdmin()) {
                                TextView[] textViewArr = zm5Var.d.h;
                                an.E3(textViewArr[0]);
                                an.E3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        return;
                                    }
                                    return;
                                } catch (Exception e) {
                                    mk4.g(e, true);
                                    return;
                                }
                            }
                            VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                            return;
                        }
                        return;
                    default:
                        pl5.h1(zm5Var.getContext(), new cj1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        return;
                }
            }
        });
        ate ateVar3 = new ate(context, 44.0f);
        ateVar3.setTextSize(12);
        ateVar3.c(2131230922, -1, -3257782, 0.3f, false, qo6.M0(2131742809, null), false, false);
        ateVar3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                Context context2 = context;
                zm5 zm5Var = linearLayout;
                switch (b) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(zm5Var.getContext(), Settings.canDrawOverlays(context2));
                            return;
                        }
                        return;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().mutedByAdmin()) {
                                TextView[] textViewArr = zm5Var.d.h;
                                an.E3(textViewArr[0]);
                                an.E3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        return;
                                    }
                                    return;
                                } catch (Exception e) {
                                    mk4.g(e, true);
                                    return;
                                }
                            }
                            VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                            return;
                        }
                        return;
                    default:
                        pl5.h1(zm5Var.getContext(), new cj1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        return;
                }
            }
        });
        vpe vpeVar = new vpe(context);
        vpeVar.setChildSize(68);
        vpeVar.setUseStartPadding(false);
        vpeVar.addView(ateVar, tzg.c(63.0f, 68));
        vpeVar.addView(ateVar2, tzg.c(63.0f, 68));
        vpeVar.addView(ateVar3, tzg.c(63.0f, 68));
        linearLayout.setWillNotDraw(false);
        linearLayout.addView(vpeVar, tzg.t(-1, -2, 0, 6, 0, 6, 0));
        this.f = linearLayout;
        xa1Var.addView((View) linearLayout, tzg.c(-2.0f, -2));
    }

    public static WindowManager.LayoutParams b(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.height = an.M(105.0f);
        layoutParams.width = an.M(105.0f);
        layoutParams.gravity = 51;
        layoutParams.format = -3;
        if (Settings.canDrawOverlays(context)) {
            if (Build.VERSION.SDK_INT >= 26) {
                layoutParams.type = 2038;
            } else {
                layoutParams.type = 2003;
            }
        } else {
            layoutParams.type = 99;
        }
        layoutParams.flags = 520;
        return layoutParams;
    }

    public static void c() {
        wm5 wm5Var = i0;
        if (wm5Var != null) {
            wm5Var.f(false);
            wm5 wm5Var2 = i0;
            WindowManager windowManager = wm5Var2.n;
            um5 um5Var = wm5Var2.a;
            um5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new qm5(um5Var, wm5Var2.b, wm5Var2.d, windowManager, wm5Var2.e)).start();
            i0.e();
            i0 = null;
            gn5.e();
            e38.e().k(e38.G2, new Object[0]);
        }
    }

    public static boolean d() {
        VoIPService sharedInstance;
        if (!c9a.e() && i0 == null) {
            if (a.J && (sharedInstance = VoIPService.getSharedInstance()) != null && sharedInstance.groupCall != null && !sharedInstance.isHangingUp() && !j0) {
                if (a.y || !pl5.s5) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public static void k(Context context) {
        boolean z;
        boolean z2;
        WindowManager windowManager;
        wm5 wm5Var;
        gn5 gn5Var;
        gn5.f();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.groupCall != null && !sharedInstance.isHangingUp()) {
            z = true;
        } else {
            z = false;
        }
        Context context2 = a.b;
        Typeface typeface = an.a;
        boolean canDrawOverlays = Settings.canDrawOverlays(context2);
        Activity X = an.X(context);
        if (!c9a.e() && (!canDrawOverlays ? !(!z || j0 || X == null || a.y || pl5.s5 || an.J1(X) || ((gn5Var = gn5.e) != null && gn5Var.b != null)) : !(!z || j0 || (!a.y && pl5.s5)))) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && (wm5Var = i0) != null && wm5Var.r != canDrawOverlays) {
            c();
        }
        if (z2) {
            int account = sharedInstance.getAccount();
            if (i0 == null) {
                boolean canDrawOverlays2 = Settings.canDrawOverlays(a.b);
                Activity X2 = an.X(context);
                if (canDrawOverlays2 || X2 != null) {
                    wm5 wm5Var2 = new wm5(context, account);
                    i0 = wm5Var2;
                    wm5Var2.r = canDrawOverlays2;
                    if (canDrawOverlays2) {
                        windowManager = (WindowManager) a.b.getSystemService("window");
                    } else {
                        windowManager = X2.getWindowManager();
                    }
                    i0.n = windowManager;
                    WindowManager.LayoutParams b = b(context);
                    b.width = -1;
                    b.height = -1;
                    b.dimAmount = 0.25f;
                    b.flags = 522;
                    windowManager.addView(i0.e, b);
                    i0.e.setVisibility(8);
                    WindowManager.LayoutParams b2 = b(context);
                    b2.gravity = 81;
                    b2.width = an.M(100.0f);
                    b2.height = an.M(150.0f);
                    windowManager.addView(i0.b, b2);
                    WindowManager.LayoutParams b3 = b(context);
                    wm5 wm5Var3 = i0;
                    wm5Var3.s = b3;
                    windowManager.addView(wm5Var3.a, b3);
                    WindowManager.LayoutParams b4 = b(context);
                    b4.gravity = 81;
                    b4.width = an.M(100.0f);
                    b4.height = an.M(150.0f);
                    windowManager.addView(i0.d, b4);
                    i0.b.setVisibility(8);
                    i0.a.setScaleX(0.5f);
                    i0.a.setScaleY(0.5f);
                    i0.a.setAlpha(0.0f);
                    i0.a.animate().alpha(0.7f).scaleY(1.0f).scaleX(1.0f).setDuration(350L).setInterpolator(new OvershootInterpolator()).start();
                    e38.f(i0.h).a(i0, e38.x2);
                    e38.e().a(i0, e38.X4);
                    e38.e().a(i0, e38.E2);
                    gn5.e();
                }
            }
            wm5 wm5Var4 = i0;
            if (wm5Var4 != null) {
                bf0 bf0Var = wm5Var4.w;
                if (bf0Var.getTag() == null) {
                    bf0Var.animate().setListener(null).cancel();
                    if (bf0Var.getVisibility() != 0) {
                        bf0Var.setVisibility(0);
                        bf0Var.setAlpha(0.0f);
                        bf0Var.setScaleX(0.5f);
                        bf0Var.setScaleY(0.5f);
                    }
                    bf0Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    bf0Var.setTag(1);
                    return;
                }
                return;
            }
            return;
        }
        wm5 wm5Var5 = i0;
        if (wm5Var5 != null && !wm5Var5.r) {
            wm5Var5.a.setVisibility(8);
        }
        c();
    }

    public final void a() {
        boolean z;
        if (!this.c0 && !this.y) {
            z = false;
        } else {
            z = true;
        }
        if (this.d0 != z) {
            this.d0 = z;
            um5 um5Var = this.a;
            if (z) {
                um5Var.animate().alpha(1.0f).start();
            } else {
                um5Var.animate().alpha(0.7f).start();
            }
            this.Z.setPressedState(z);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != e38.x2 && i != e38.X4) {
            if (i == e38.E2) {
                k(a.b);
                return;
            }
            return;
        }
        h(true);
    }

    public final void e() {
        e38.f(this.h).n(this, e38.x2);
        e38.e().n(this, e38.X4);
        e38.e().n(this, e38.G2);
        e38.e().n(this, e38.E2);
    }

    public final void f(boolean z) {
        if (z != this.y) {
            this.y = z;
            xa1 xa1Var = this.e;
            xa1Var.animate().setListener(null).cancel();
            boolean z2 = this.y;
            zm5 zm5Var = this.f;
            if (z2) {
                if (xa1Var.getVisibility() != 0) {
                    xa1Var.setVisibility(0);
                    xa1Var.setAlpha(0.0f);
                    zm5Var.setScaleX(0.7f);
                    zm5Var.setScaleY(0.7f);
                }
                xa1Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 4));
                xa1Var.animate().alpha(1.0f).setDuration(150L).start();
                zm5Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
            } else {
                zm5Var.animate().scaleX(0.7f).scaleY(0.7f).setDuration(150L).start();
                xa1Var.animate().alpha(0.0f).setDuration(150L).setListener(new rm5(this, (byte) 1)).start();
            }
        }
        a();
    }

    public final void g(boolean z) {
        if (this.H != z) {
            this.H = z;
            AnimatorSet animatorSet = this.e0;
            if (animatorSet != null) {
                animatorSet.removeAllListeners();
                this.e0.cancel();
            }
            ya1 ya1Var = this.c;
            if (z) {
                me meVar = this.b;
                if (meVar.getVisibility() != 0) {
                    meVar.setVisibility(0);
                    ya1Var.setAlpha(0.0f);
                    ya1Var.setScaleX(0.5f);
                    ya1Var.setScaleY(0.5f);
                    this.x.I(0);
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.e0 = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(ya1Var, View.ALPHA, ya1Var.getAlpha(), 1.0f), ObjectAnimator.ofFloat(ya1Var, View.SCALE_X, ya1Var.getScaleX(), 1.0f), ObjectAnimator.ofFloat(ya1Var, View.SCALE_Y, ya1Var.getScaleY(), 1.0f));
                this.e0.setDuration(150L).start();
                return;
            }
            AnimatorSet animatorSet3 = new AnimatorSet();
            this.e0 = animatorSet3;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(ya1Var, View.ALPHA, ya1Var.getAlpha(), 0.0f), ObjectAnimator.ofFloat(ya1Var, View.SCALE_X, ya1Var.getScaleX(), 0.5f), ObjectAnimator.ofFloat(ya1Var, View.SCALE_Y, ya1Var.getScaleY(), 0.5f));
            this.e0.addListener(new rm5(this, (byte) 0));
            this.e0.setDuration(150L);
            this.e0.start();
        }
    }

    public final void h(boolean z) {
        wg2 wg2Var;
        bf0 bf0Var = this.w;
        af0 af0Var = bf0Var.a;
        if (af0Var.f == null) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                wg2Var = sharedInstance.groupCall;
            } else {
                wg2Var = null;
            }
            int i = 0;
            int i2 = this.h;
            if (wg2Var != null) {
                ArrayList arrayList = wg2Var.e;
                long selfId = sharedInstance.getSelfId();
                int size = arrayList.size();
                int i3 = 0;
                while (i < 2) {
                    if (i3 < size) {
                        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList.get(i3);
                        if (vh7.F1(groupCallParticipant.peer) != selfId && SystemClock.uptimeMillis() - groupCallParticipant.lastSpeakTime <= 500) {
                            bf0Var.b(i, i2, groupCallParticipant);
                        }
                        i3++;
                    } else {
                        bf0Var.b(i, i2, null);
                    }
                    i++;
                    i3++;
                }
                bf0Var.b(2, i2, null);
                bf0Var.a(z);
                return;
            }
            while (i < 3) {
                bf0Var.b(i, i2, null);
                i++;
            }
            bf0Var.a(z);
            return;
        }
        af0Var.g = true;
    }

    public final void i() {
        int i = an.q.x;
        um5 um5Var = this.a;
        float min = Math.min(Math.max(this.s.x, -an.M(36.0f)), an.M(36.0f) + (i - um5Var.getMeasuredWidth()));
        int i2 = (min > 0.0f ? 1 : (min == 0.0f ? 0 : -1));
        bf0 bf0Var = this.w;
        if (i2 < 0) {
            bf0Var.setTranslationX(Math.abs(min) / 3.0f);
        } else if (min > i - um5Var.getMeasuredWidth()) {
            bf0Var.setTranslationX((-Math.abs(min - (i - um5Var.getMeasuredWidth()))) / 3.0f);
        } else {
            bf0Var.setTranslationX(0.0f);
        }
    }

    public final void j() {
        float f = this.S - this.V;
        me meVar = this.b;
        float measuredWidth = (meVar.getMeasuredWidth() / 2.0f) + f;
        um5 um5Var = this.a;
        float measuredWidth2 = measuredWidth - (um5Var.getMeasuredWidth() / 2.0f);
        float measuredHeight = (((meVar.getMeasuredHeight() / 2.0f) + (this.R - this.W)) - (um5Var.getMeasuredHeight() / 2.0f)) - an.M(25.0f);
        WindowManager.LayoutParams layoutParams = this.s;
        float f2 = this.T;
        float f3 = this.g0;
        float f4 = 1.0f - f3;
        layoutParams.x = (int) ((measuredWidth2 * f3) + (f2 * f4));
        layoutParams.y = (int) ((measuredHeight * f3) + (f4 * this.U));
        i();
        if (um5Var.getParent() != null) {
            this.n.updateViewLayout(um5Var, this.s);
        }
    }
}
