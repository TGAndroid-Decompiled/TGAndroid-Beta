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
public final class yl5 implements r18 {
    public static yl5 i0 = null;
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
    public final dm5 Z;
    public final wl5 a;
    public final ei9 a0;
    public final ld b;
    public boolean b0;
    public final ea1 c;
    public boolean c0;
    public final FrameLayout d;
    public boolean d0;
    public final da1 e;
    public AnimatorSet e0;
    public final bm5 f;
    public final int h;
    public ValueAnimator h0;
    public WindowManager n;
    public boolean r;
    public WindowManager.LayoutParams s;
    public final de0 w;
    public final bi9 x;
    public boolean y;
    public float J = 0.0f;
    public final int[] L = new int[2];
    public final float[] M = new float[2];
    public float P = -1.0f;
    public float Q = -1.0f;
    public final ul5 X = new ul5(this, (byte) 0);
    public final ul5 Y = new ul5(this, (byte) 1);
    public boolean f0 = false;
    public float g0 = 0.0f;

    public yl5(final Context context, int i) {
        this.h = i;
        wl5 wl5Var = new wl5(this, context, ViewConfiguration.get(context).getScaledTouchSlop());
        this.a = wl5Var;
        wl5Var.setAlpha(0.7f);
        dm5 dm5Var = new dm5(context, i);
        this.Z = dm5Var;
        wl5Var.addView(dm5Var, zdf.e(-1, -1, 17));
        de0 de0Var = new de0(context, true);
        this.w = de0Var;
        de0Var.setStyle(5);
        de0Var.setCentered(true);
        de0Var.setVisibility(8);
        de0Var.setDelegate(new ff5(this, (byte) 8));
        h(false);
        wl5Var.addView(de0Var, zdf.e(108, 36, 49));
        ld ldVar = new ld((byte) 25, context, this);
        this.b = ldVar;
        ea1 ea1Var = new ea1(this, context);
        this.c = ea1Var;
        ldVar.addView(ea1Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        ?? imageView = new ImageView(context);
        this.a0 = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        bi9 bi9Var = new bi9(2131624058, cm.M(40.0f), cm.M(40.0f), true, null);
        this.x = bi9Var;
        bi9Var.h = true;
        imageView.setAnimation(bi9Var);
        imageView.setColorFilter(-1);
        frameLayout.addView((View) imageView, zdf.d(40, 40.0f, 17, 0.0f, 0.0f, 0.0f, 25.0f));
        da1 da1Var = new da1(this, context, (byte) 2);
        this.e = da1Var;
        da1Var.setOnClickListener(new ck5(this, (byte) 2));
        da1Var.setClipChildren(false);
        final ?? linearLayout = new LinearLayout(context);
        linearLayout.f = new RectF();
        Paint paint = new Paint(1);
        linearLayout.h = paint;
        linearLayout.x = true;
        linearLayout.setOrientation(1);
        linearLayout.y = i;
        paint.setAlpha(234);
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
        xf0 xf0Var = new xf0(context);
        linearLayout.e = xf0Var;
        xf0Var.setRoundRadius(cm.M(22.0f));
        frameLayout2.addView(xf0Var, zdf.c(44.0f, 44));
        int M = cm.M(6.0f);
        int o = lq2.o(-1, 76);
        frameLayout2.setBackground(j6c.g0(M, M, M, M, 0, o, o));
        frameLayout2.setOnClickListener(new ck5(linearLayout, (byte) 3));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        TextView textView = new TextView(context);
        linearLayout.a = textView;
        textView.setTextColor(-1);
        textView.setTextSize(15.0f);
        textView.setMaxLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(cm.o());
        TextView m = wz8.m(linearLayout2, textView, zdf.o(-1, -2), context);
        linearLayout.b = m;
        m.setTextSize(12.0f);
        m.setTextColor(lq2.o(-1, 153));
        linearLayout2.addView(m, zdf.o(-1, -2));
        frameLayout2.addView(linearLayout2, zdf.d(-1, -2.0f, 16, 55.0f, 0.0f, 0.0f, 0.0f));
        linearLayout.addView(frameLayout2, zdf.t(-1, -2, 0, 10, 10, 10, 10));
        h7d h7dVar = new h7d(context, 44.0f);
        linearLayout.c = h7dVar;
        h7dVar.setTextSize(12);
        h7dVar.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                Context context2 = context;
                bm5 bm5Var = linearLayout;
                switch (b) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(bm5Var.getContext(), Settings.canDrawOverlays(context2));
                            return;
                        }
                        return;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().mutedByAdmin()) {
                                TextView[] textViewArr = bm5Var.d.h;
                                cm.C3(textViewArr[0]);
                                cm.C3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        return;
                                    }
                                    return;
                                } catch (Exception e) {
                                    pj4.g(e, true);
                                    return;
                                }
                            }
                            VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                            return;
                        }
                        return;
                    default:
                        rk5.g1(bm5Var.getContext(), new di1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        return;
                }
            }
        });
        h7dVar.setCheckable(true);
        h7dVar.a(lq2.o(-1, 38), lq2.o(-1, 76));
        h7d h7dVar2 = new h7d(context, 44.0f);
        linearLayout.d = h7dVar2;
        h7dVar2.setTextSize(12);
        h7dVar2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                Context context2 = context;
                bm5 bm5Var = linearLayout;
                switch (b) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(bm5Var.getContext(), Settings.canDrawOverlays(context2));
                            return;
                        }
                        return;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().mutedByAdmin()) {
                                TextView[] textViewArr = bm5Var.d.h;
                                cm.C3(textViewArr[0]);
                                cm.C3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        return;
                                    }
                                    return;
                                } catch (Exception e) {
                                    pj4.g(e, true);
                                    return;
                                }
                            }
                            VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                            return;
                        }
                        return;
                    default:
                        rk5.g1(bm5Var.getContext(), new di1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        return;
                }
            }
        });
        h7d h7dVar3 = new h7d(context, 44.0f);
        h7dVar3.setTextSize(12);
        h7dVar3.c(2131230921, -1, -3257782, 0.3f, false, on6.M0(2131742882, null), false, false);
        h7dVar3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                byte b = r3;
                Context context2 = context;
                bm5 bm5Var = linearLayout;
                switch (b) {
                    case 0:
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().toggleSpeakerphoneOrShowRouteSheet(bm5Var.getContext(), Settings.canDrawOverlays(context2));
                            return;
                        }
                        return;
                    case 1:
                        if (VoIPService.getSharedInstance() != null) {
                            if (VoIPService.getSharedInstance().mutedByAdmin()) {
                                TextView[] textViewArr = bm5Var.d.h;
                                cm.C3(textViewArr[0]);
                                cm.C3(textViewArr[1]);
                                try {
                                    Vibrator vibrator = (Vibrator) context2.getSystemService("vibrator");
                                    if (vibrator != null) {
                                        vibrator.vibrate(200L);
                                        return;
                                    }
                                    return;
                                } catch (Exception e) {
                                    pj4.g(e, true);
                                    return;
                                }
                            }
                            VoIPService.getSharedInstance().setMicMute(!VoIPService.getSharedInstance().isMicMute(), false, true);
                            return;
                        }
                        return;
                    default:
                        rk5.g1(bm5Var.getContext(), new di1(context2, (byte) 3), Settings.canDrawOverlays(context2), false);
                        return;
                }
            }
        });
        f4d f4dVar = new f4d(context);
        f4dVar.setChildSize(68);
        f4dVar.setUseStartPadding(false);
        f4dVar.addView(h7dVar, zdf.c(63.0f, 68));
        f4dVar.addView(h7dVar2, zdf.c(63.0f, 68));
        f4dVar.addView(h7dVar3, zdf.c(63.0f, 68));
        linearLayout.setWillNotDraw(false);
        linearLayout.addView(f4dVar, zdf.t(-1, -2, 0, 6, 0, 6, 0));
        this.f = linearLayout;
        da1Var.addView((View) linearLayout, zdf.c(-2.0f, -2));
    }

    public static WindowManager.LayoutParams b(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.height = cm.M(105.0f);
        layoutParams.width = cm.M(105.0f);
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
        yl5 yl5Var = i0;
        if (yl5Var != null) {
            yl5Var.f(false);
            yl5 yl5Var2 = i0;
            WindowManager windowManager = yl5Var2.n;
            wl5 wl5Var = yl5Var2.a;
            wl5Var.animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setListener(new sl5(wl5Var, yl5Var2.b, yl5Var2.d, windowManager, yl5Var2.e)).start();
            i0.e();
            i0 = null;
            im5.e();
            v18.e().k(v18.G2, new Object[0]);
        }
    }

    public static boolean d() {
        VoIPService sharedInstance;
        if (!v7a.e() && i0 == null) {
            if (a.J && (sharedInstance = VoIPService.getSharedInstance()) != null && sharedInstance.groupCall != null && !sharedInstance.isHangingUp() && !j0) {
                if (a.y || !rk5.s5) {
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
        yl5 yl5Var;
        im5 im5Var;
        im5.f();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.groupCall != null && !sharedInstance.isHangingUp()) {
            z = true;
        } else {
            z = false;
        }
        Context context2 = a.b;
        Typeface typeface = cm.a;
        boolean canDrawOverlays = Settings.canDrawOverlays(context2);
        Activity X = cm.X(context);
        if (!v7a.e() && (!canDrawOverlays ? !(!z || j0 || X == null || a.y || rk5.s5 || cm.I1(X) || ((im5Var = im5.e) != null && im5Var.b != null)) : !(!z || j0 || (!a.y && rk5.s5)))) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && (yl5Var = i0) != null && yl5Var.r != canDrawOverlays) {
            c();
        }
        if (z2) {
            int account = sharedInstance.getAccount();
            if (i0 == null) {
                boolean canDrawOverlays2 = Settings.canDrawOverlays(a.b);
                Activity X2 = cm.X(context);
                if (canDrawOverlays2 || X2 != null) {
                    yl5 yl5Var2 = new yl5(context, account);
                    i0 = yl5Var2;
                    yl5Var2.r = canDrawOverlays2;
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
                    b2.width = cm.M(100.0f);
                    b2.height = cm.M(150.0f);
                    windowManager.addView(i0.b, b2);
                    WindowManager.LayoutParams b3 = b(context);
                    yl5 yl5Var3 = i0;
                    yl5Var3.s = b3;
                    windowManager.addView(yl5Var3.a, b3);
                    WindowManager.LayoutParams b4 = b(context);
                    b4.gravity = 81;
                    b4.width = cm.M(100.0f);
                    b4.height = cm.M(150.0f);
                    windowManager.addView(i0.d, b4);
                    i0.b.setVisibility(8);
                    i0.a.setScaleX(0.5f);
                    i0.a.setScaleY(0.5f);
                    i0.a.setAlpha(0.0f);
                    i0.a.animate().alpha(0.7f).scaleY(1.0f).scaleX(1.0f).setDuration(350L).setInterpolator(new OvershootInterpolator()).start();
                    v18.f(i0.h).a(i0, v18.x2);
                    v18.e().a(i0, v18.T4);
                    v18.e().a(i0, v18.E2);
                    im5.e();
                }
            }
            yl5 yl5Var4 = i0;
            if (yl5Var4 != null) {
                de0 de0Var = yl5Var4.w;
                if (de0Var.getTag() == null) {
                    de0Var.animate().setListener(null).cancel();
                    if (de0Var.getVisibility() != 0) {
                        de0Var.setVisibility(0);
                        de0Var.setAlpha(0.0f);
                        de0Var.setScaleX(0.5f);
                        de0Var.setScaleY(0.5f);
                    }
                    de0Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
                    de0Var.setTag(1);
                    return;
                }
                return;
            }
            return;
        }
        yl5 yl5Var5 = i0;
        if (yl5Var5 != null && !yl5Var5.r) {
            yl5Var5.a.setVisibility(8);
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
            wl5 wl5Var = this.a;
            if (z) {
                wl5Var.animate().alpha(1.0f).start();
            } else {
                wl5Var.animate().alpha(0.7f).start();
            }
            this.Z.setPressedState(z);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != v18.x2 && i != v18.T4) {
            if (i == v18.E2) {
                k(a.b);
                return;
            }
            return;
        }
        h(true);
    }

    public final void e() {
        v18.f(this.h).n(this, v18.x2);
        v18.e().n(this, v18.T4);
        v18.e().n(this, v18.G2);
        v18.e().n(this, v18.E2);
    }

    public final void f(boolean z) {
        if (z != this.y) {
            this.y = z;
            da1 da1Var = this.e;
            da1Var.animate().setListener(null).cancel();
            boolean z2 = this.y;
            bm5 bm5Var = this.f;
            if (z2) {
                if (da1Var.getVisibility() != 0) {
                    da1Var.setVisibility(0);
                    da1Var.setAlpha(0.0f);
                    bm5Var.setScaleX(0.7f);
                    bm5Var.setScaleY(0.7f);
                }
                da1Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 4));
                da1Var.animate().alpha(1.0f).setDuration(150L).start();
                bm5Var.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
            } else {
                bm5Var.animate().scaleX(0.7f).scaleY(0.7f).setDuration(150L).start();
                da1Var.animate().alpha(0.0f).setDuration(150L).setListener(new tl5(this, (byte) 1)).start();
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
            ea1 ea1Var = this.c;
            if (z) {
                ld ldVar = this.b;
                if (ldVar.getVisibility() != 0) {
                    ldVar.setVisibility(0);
                    ea1Var.setAlpha(0.0f);
                    ea1Var.setScaleX(0.5f);
                    ea1Var.setScaleY(0.5f);
                    this.x.I(0);
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                this.e0 = animatorSet2;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(ea1Var, View.ALPHA, ea1Var.getAlpha(), 1.0f), ObjectAnimator.ofFloat(ea1Var, View.SCALE_X, ea1Var.getScaleX(), 1.0f), ObjectAnimator.ofFloat(ea1Var, View.SCALE_Y, ea1Var.getScaleY(), 1.0f));
                this.e0.setDuration(150L).start();
                return;
            }
            AnimatorSet animatorSet3 = new AnimatorSet();
            this.e0 = animatorSet3;
            animatorSet3.playTogether(ObjectAnimator.ofFloat(ea1Var, View.ALPHA, ea1Var.getAlpha(), 0.0f), ObjectAnimator.ofFloat(ea1Var, View.SCALE_X, ea1Var.getScaleX(), 0.5f), ObjectAnimator.ofFloat(ea1Var, View.SCALE_Y, ea1Var.getScaleY(), 0.5f));
            this.e0.addListener(new tl5(this, (byte) 0));
            this.e0.setDuration(150L);
            this.e0.start();
        }
    }

    public final void h(boolean z) {
        bg2 bg2Var;
        de0 de0Var = this.w;
        ce0 ce0Var = de0Var.a;
        if (ce0Var.f == null) {
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance != null) {
                bg2Var = sharedInstance.groupCall;
            } else {
                bg2Var = null;
            }
            int i = 0;
            int i2 = this.h;
            if (bg2Var != null) {
                ArrayList arrayList = bg2Var.e;
                long selfId = sharedInstance.getSelfId();
                int size = arrayList.size();
                int i3 = 0;
                while (i < 2) {
                    if (i3 < size) {
                        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) arrayList.get(i3);
                        if (ug7.C1(groupCallParticipant.peer) != selfId && SystemClock.uptimeMillis() - groupCallParticipant.lastSpeakTime <= 500) {
                            de0Var.b(i, i2, groupCallParticipant);
                        }
                        i3++;
                    } else {
                        de0Var.b(i, i2, null);
                    }
                    i++;
                    i3++;
                }
                de0Var.b(2, i2, null);
                de0Var.a(z);
                return;
            }
            while (i < 3) {
                de0Var.b(i, i2, null);
                i++;
            }
            de0Var.a(z);
            return;
        }
        ce0Var.g = true;
    }

    public final void i() {
        int i = cm.q.x;
        wl5 wl5Var = this.a;
        float min = Math.min(Math.max(this.s.x, -cm.M(36.0f)), cm.M(36.0f) + (i - wl5Var.getMeasuredWidth()));
        int i2 = (min > 0.0f ? 1 : (min == 0.0f ? 0 : -1));
        de0 de0Var = this.w;
        if (i2 < 0) {
            de0Var.setTranslationX(Math.abs(min) / 3.0f);
        } else if (min > i - wl5Var.getMeasuredWidth()) {
            de0Var.setTranslationX((-Math.abs(min - (i - wl5Var.getMeasuredWidth()))) / 3.0f);
        } else {
            de0Var.setTranslationX(0.0f);
        }
    }

    public final void j() {
        float f = this.S - this.V;
        ld ldVar = this.b;
        float measuredWidth = (ldVar.getMeasuredWidth() / 2.0f) + f;
        wl5 wl5Var = this.a;
        float measuredWidth2 = measuredWidth - (wl5Var.getMeasuredWidth() / 2.0f);
        float measuredHeight = (((ldVar.getMeasuredHeight() / 2.0f) + (this.R - this.W)) - (wl5Var.getMeasuredHeight() / 2.0f)) - cm.M(25.0f);
        WindowManager.LayoutParams layoutParams = this.s;
        float f2 = this.T;
        float f3 = this.g0;
        float f4 = 1.0f - f3;
        layoutParams.x = (int) ((measuredWidth2 * f3) + (f2 * f4));
        layoutParams.y = (int) ((measuredHeight * f3) + (f4 * this.U));
        i();
        if (wl5Var.getParent() != null) {
            this.n.updateViewLayout(wl5Var, this.s);
        }
    }
}
