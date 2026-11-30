package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ImageView;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;
public final class wh8 {
    public final th8 a;
    public final rc3 b;
    public byte c = 0;
    public byte d = 0;
    public zm4 e;
    public boolean f;
    public boolean g;
    public boolean h;

    public wh8(rc3 rc3Var, th8 th8Var) {
        this.b = rc3Var;
        this.a = th8Var;
    }

    public final void a(ngc ngcVar) {
        zm4 zm4Var;
        if (this.c == 1 && (zm4Var = this.e) != null) {
            this.e = null;
            this.c = (byte) 0;
            zm4Var.N = true;
            zm4Var.d();
            hl.e3(new vf4(zm4Var, ngcVar, (byte) 8), 100L);
            this.b.d();
        }
    }

    public final void b() {
        c(true, false);
    }

    public final void c(boolean z, boolean z2) {
        boolean z3;
        byte b = this.c;
        if (b == 3) {
            return;
        }
        this.c = (byte) 3;
        this.f = z2;
        zm4 zm4Var = this.e;
        rc3 rc3Var = this.b;
        th8 th8Var = this.a;
        if (zm4Var != null) {
            this.e = null;
            if (z && b == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            Objects.requireNonNull(th8Var);
            a68 a68Var = new a68(th8Var, (byte) 26);
            if (!zm4Var.N) {
                zm4Var.N = true;
                zm4Var.d();
                pta ptaVar = zm4Var.G;
                if (ptaVar != null) {
                    ptaVar.d();
                    zm4Var.H.d();
                }
                if (z3 && zm4Var.h) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.setDuration(250L);
                    animatorSet.setInterpolator(v43.f);
                    animatorSet.playTogether(ObjectAnimator.ofFloat(zm4Var.j, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(zm4Var.j, View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(zm4Var.j, View.SCALE_Y, 0.1f));
                    animatorSet.addListener(new v5(zm4Var, a68Var, (byte) 21));
                    animatorSet.start();
                } else {
                    zm4Var.f(a68Var);
                }
            }
            rc3Var.j(this, b);
            return;
        }
        th8Var.e0();
        rc3Var.j(this, b);
    }

    public final Bitmap d() {
        Bitmap bitmap;
        Bitmap.Config config;
        zm4 zm4Var = this.e;
        if (zm4Var != null) {
            try {
                ImageView imageView = zm4Var.n;
                if (imageView != null && imageView.getVisibility() == 0 && (zm4Var.n.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) zm4Var.n.getDrawable()).getBitmap()) != null && !bitmap.isRecycled()) {
                    if (bitmap.getConfig() != null) {
                        config = bitmap.getConfig();
                    } else {
                        config = Bitmap.Config.ARGB_8888;
                    }
                    return bitmap.copy(config, false);
                }
                xh8 xh8Var = zm4Var.l;
                if (xh8Var != null && xh8Var.isAvailable()) {
                    return zm4Var.l.getBitmap();
                }
                return null;
            } catch (Throwable th) {
                ed4.g(th, true);
                return null;
            }
        }
        return null;
    }

    public final void e() {
        zm4 zm4Var = this.e;
        if (zm4Var != null) {
            zm4Var.l();
        }
        this.b.d();
    }

    public final boolean f() {
        if (this.c != 3) {
            return true;
        }
        return false;
    }

    public final boolean g() {
        if (this.e != null) {
            byte b = this.c;
            if (b == 1 || (b == 2 && this.d == 1)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void h() {
        byte b = this.c;
        if (b == 3) {
            return;
        }
        if (b != 0) {
            b();
            return;
        }
        this.c = (byte) 3;
        this.b.j(this, 0);
    }

    public final xh8 i(Activity activity, Bitmap bitmap, boolean z) {
        float f;
        float f2;
        rc3 rc3Var;
        int i;
        int i2;
        float f3;
        int i3;
        byte b;
        float n;
        float e;
        if (this.c == 0) {
            rc3 rc3Var2 = this.b;
            ArrayList arrayList = (ArrayList) rc3Var2.c;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                wh8 wh8Var = (wh8) arrayList.get(size);
                if (wh8Var != this && wh8Var.g() && wh8Var.a.R() == this.a.R()) {
                    wh8Var.b();
                }
            }
            final zm4 zm4Var = new zm4(this, activity);
            this.e = zm4Var;
            RectF rectF = new RectF();
            th8 th8Var = zm4Var.b;
            boolean z2 = zm4Var.d;
            if (z2) {
                float M = hl.M(126.0f);
                SharedPreferences sharedPreferences = (SharedPreferences) zh4.K(true).b;
                float f4 = sharedPreferences.getFloat("x", -1.0f);
                float f5 = sharedPreferences.getFloat("y", -1.0f);
                if (f4 != -1.0f) {
                    n = zm4.p(f4, M);
                } else {
                    n = (hl.q.x - M) - zm4.n();
                }
                if (f5 != -1.0f) {
                    e = zm4.e(f5, M);
                } else {
                    e = zm4.e(zm4.n() + a.getCurrentActionBarHeight(), M);
                }
                float f6 = e + hl.m;
                rectF.set(n, f6, n + M, M + f6);
                zm4Var.D = 1.0f;
                zm4Var.C = 1.0f;
            } else {
                zm4.k(rectF, th8Var.T(), th8Var.o0());
                zm4Var.C = ((SharedPreferences) zh4.K(z2).b).getFloat("scale_factor", 1.0f);
                Point point = hl.q;
                zm4Var.D = (Math.min(point.x, point.y) - (zm4.n() * 2.0f)) / zm4Var.i();
            }
            zm4Var.A = (int) rectF.width();
            zm4Var.B = (int) rectF.height();
            zm4Var.E = rectF.left;
            zm4Var.F = rectF.top - hl.m;
            int T = th8Var.T();
            int o0 = th8Var.o0();
            if (T > 0 && o0 > 0) {
                f = o0 / T;
            } else {
                f = 0.5625f;
            }
            if (f < 1.0f) {
                f2 = 0.6f;
            } else {
                f2 = 0.45f;
            }
            qic qicVar = zm4Var.I;
            qicVar.q = f2;
            qicVar.a();
            pta ptaVar = new pta(zm4Var, zm4.W);
            qta qtaVar = new qta();
            qtaVar.a(0.75f);
            qtaVar.b(650.0f);
            ptaVar.m = qtaVar;
            ptaVar.a(new dt3() {
                @Override
                public final void a(pta ptaVar2, boolean z3, float f7, float f8) {
                    byte b2 = r2;
                    zm4 zm4Var2 = zm4Var;
                    switch (b2) {
                        case 0:
                            ((SharedPreferences) zh4.K(zm4Var2.d).b).edit().putFloat("x", f7).apply();
                            zm4Var2.a.b.d();
                            return;
                        default:
                            ((SharedPreferences) zh4.K(zm4Var2.d).b).edit().putFloat("y", f7).apply();
                            zm4Var2.a.b.d();
                            return;
                    }
                }
            });
            zm4Var.G = ptaVar;
            pta ptaVar2 = new pta(zm4Var, zm4.X);
            qta qtaVar2 = new qta();
            qtaVar2.a(0.75f);
            qtaVar2.b(650.0f);
            ptaVar2.m = qtaVar2;
            ptaVar2.a(new dt3() {
                @Override
                public final void a(pta ptaVar22, boolean z3, float f7, float f8) {
                    byte b2 = r2;
                    zm4 zm4Var2 = zm4Var;
                    switch (b2) {
                        case 0:
                            ((SharedPreferences) zh4.K(zm4Var2.d).b).edit().putFloat("x", f7).apply();
                            zm4Var2.a.b.d();
                            return;
                        default:
                            ((SharedPreferences) zh4.K(zm4Var2.d).b).edit().putFloat("y", f7).apply();
                            zm4Var2.a.b.d();
                            return;
                    }
                }
            });
            zm4Var.H = ptaVar2;
            Activity activity2 = zm4Var.c;
            int scaledTouchSlop = ViewConfiguration.get(activity2).getScaledTouchSlop();
            ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(activity2, new x33(zm4Var, (byte) 1));
            zm4Var.s = scaleGestureDetector;
            scaleGestureDetector.setQuickScaleEnabled(false);
            zm4Var.s.setStylusScaleEnabled(false);
            zm4Var.t = new yj3(activity2, new vm4(zm4Var, scaledTouchSlop));
            zm4Var.k = new rm4(zm4Var, activity2, (byte) 1);
            ym4 ym4Var = new ym4(zm4Var, activity2);
            zm4Var.j = ym4Var;
            ym4Var.addView(zm4Var.k, rwe.c(-1.0f, -1));
            rm4 rm4Var = zm4Var.k;
            if (z2) {
                rm4Var.setOutlineProvider(xlc.a);
            } else {
                yi yiVar = xlc.a;
                rm4Var.setOutlineProvider(new vlc(0, hl.M(10.0f)));
                vsb.h(xrb.Xg, null, zm4Var.k);
            }
            zm4Var.k.setClipToOutline(true);
            ImageView imageView = new ImageView(activity2);
            zm4Var.n = imageView;
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            zm4Var.n.setVisibility(8);
            zm4Var.k.addView(zm4Var.n, rwe.c(-1.0f, -1));
            if (z2) {
                wm4 wm4Var = new wm4(zm4Var, activity2);
                zm4Var.r = wm4Var;
                zm4Var.k.addView(wm4Var, rwe.c(-1.0f, -1));
                rc3Var = rc3Var2;
                f3 = -1.0f;
                i3 = -1;
            } else {
                qicVar.n = new h44(zm4Var, (byte) 3);
                zm4Var.o = new rm4(zm4Var, activity2, (byte) 0);
                rm4 rm4Var2 = zm4Var.o;
                Objects.requireNonNull(rm4Var2);
                zm4Var.J = new u2a(new qm4(rm4Var2, (byte) 0), true);
                zm4Var.o.setWillNotDraw(false);
                zm4Var.o.setAlpha(0.0f);
                View view = new View(activity2);
                view.setBackgroundColor(1275068416);
                zm4Var.o.addView(view, rwe.c(-1.0f, -1));
                int M2 = hl.M(8.0f);
                ImageView imageView2 = new ImageView(activity2);
                imageView2.setImageResource(2131232566);
                int i4 = xrb.Yg;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                vsb.s(imageView2, i4, null, mode);
                int i5 = xrb.i6;
                rc3Var = rc3Var2;
                hf0 f0 = xrb.f0(xrb.w0(null, i5, false), 1, -1);
                rsb M3 = vsb.M(i5);
                imageView2.setBackground(f0);
                vsb.j(imageView2, f0, null, M3, null);
                imageView2.setPadding(M2, M2, M2, M2);
                imageView2.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        zm4 zm4Var2 = zm4Var;
                        switch (b2) {
                            case 0:
                                zm4Var2.a.c(true, true);
                                return;
                            case 1:
                                wh8 wh8Var2 = zm4Var2.a;
                                if (wh8Var2.c == 1) {
                                    rc3 rc3Var3 = wh8Var2.b;
                                    a68 a68Var = new a68(wh8Var2, (byte) 27);
                                    if (rc3Var3.b && (launchActivity = (LaunchActivity) rc3Var3.f) != null && !hl.G1(launchActivity)) {
                                        a68Var.run();
                                        return;
                                    }
                                    ((ArrayList) rc3Var3.d).add(a68Var);
                                    if (((LaunchActivity) rc3Var3.f) != null && !rc3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) rc3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            ed4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                zm4Var2.r();
                                return;
                        }
                    }
                });
                zm4Var.o.addView(imageView2, rwe.d(38, 38.0f, 5, 0.0f, 4.0f, 4.0f, 0.0f));
                ImageView imageView3 = new ImageView(activity2);
                imageView3.setImageResource(2131232567);
                vsb.s(imageView3, i4, null, mode);
                hf0 f02 = xrb.f0(xrb.w0(null, i5, false), 1, -1);
                rsb M4 = vsb.M(i5);
                imageView3.setBackground(f02);
                vsb.j(imageView3, f02, null, M4, null);
                imageView3.setPadding(M2, M2, M2, M2);
                imageView3.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        zm4 zm4Var2 = zm4Var;
                        switch (b2) {
                            case 0:
                                zm4Var2.a.c(true, true);
                                return;
                            case 1:
                                wh8 wh8Var2 = zm4Var2.a;
                                if (wh8Var2.c == 1) {
                                    rc3 rc3Var3 = wh8Var2.b;
                                    a68 a68Var = new a68(wh8Var2, (byte) 27);
                                    if (rc3Var3.b && (launchActivity = (LaunchActivity) rc3Var3.f) != null && !hl.G1(launchActivity)) {
                                        a68Var.run();
                                        return;
                                    }
                                    ((ArrayList) rc3Var3.d).add(a68Var);
                                    if (((LaunchActivity) rc3Var3.f) != null && !rc3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) rc3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            ed4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                zm4Var2.r();
                                return;
                        }
                    }
                });
                zm4Var.o.addView(imageView3, rwe.d(38, 38.0f, 5, 0.0f, 4.0f, 48.0f, 0.0f));
                ImageView imageView4 = new ImageView(activity2);
                zm4Var.p = imageView4;
                vsb.s(imageView4, i4, null, mode);
                vsb.R(zm4Var.p, xrb.f0(xrb.w0(null, i5, false), 1, -1), null, vsb.M(i5), null);
                zm4Var.p.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        zm4 zm4Var2 = zm4Var;
                        switch (b2) {
                            case 0:
                                zm4Var2.a.c(true, true);
                                return;
                            case 1:
                                wh8 wh8Var2 = zm4Var2.a;
                                if (wh8Var2.c == 1) {
                                    rc3 rc3Var3 = wh8Var2.b;
                                    a68 a68Var = new a68(wh8Var2, (byte) 27);
                                    if (rc3Var3.b && (launchActivity = (LaunchActivity) rc3Var3.f) != null && !hl.G1(launchActivity)) {
                                        a68Var.run();
                                        return;
                                    }
                                    ((ArrayList) rc3Var3.d).add(a68Var);
                                    if (((LaunchActivity) rc3Var3.f) != null && !rc3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) rc3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            ed4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                zm4Var2.r();
                                return;
                        }
                    }
                });
                ImageView imageView5 = zm4Var.p;
                if (th8Var.z0()) {
                    i = 0;
                } else {
                    i = 8;
                }
                imageView5.setVisibility(i);
                zm4Var.o.addView(zm4Var.p, rwe.e(38, 38, 17));
                xm4 xm4Var = new xm4(zm4Var, activity2);
                zm4Var.q = xm4Var;
                if (th8Var.z0()) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                xm4Var.setVisibility(i2);
                f3 = -1.0f;
                i3 = -1;
                zm4Var.o.addView(zm4Var.q, rwe.c(-1.0f, -1));
                zm4Var.k.addView(zm4Var.o, rwe.c(-1.0f, -1));
            }
            View O = th8Var.O();
            zm4Var.m = O;
            if (O != null) {
                hl.C2(O);
                zm4Var.k.addView(zm4Var.m, 0, rwe.c(f3, i3));
            } else {
                xh8 xh8Var = new xh8(activity2);
                zm4Var.l = xh8Var;
                if (z2) {
                    xh8Var.setScaleX(1.0166667f);
                    zm4Var.l.setScaleY(1.0166667f);
                }
                zm4Var.k.addView(zm4Var.l, 0, rwe.c(-1.0f, -1));
            }
            if (bitmap != null && zm4Var.l != null) {
                zm4Var.n.setImageBitmap(bitmap);
                zm4Var.n.setVisibility(0);
                zm4Var.l.setFirstFrameCallback(new om4(zm4Var, (byte) 3));
            }
            zm4Var.a();
            if (z) {
                zm4Var.j.setAlpha(0.0f);
                zm4Var.j.setScaleX(0.1f);
                zm4Var.j.setScaleY(0.1f);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(250L);
                animatorSet.setInterpolator(v43.f);
                b = 1;
                animatorSet.playTogether(ObjectAnimator.ofFloat(zm4Var.j, View.ALPHA, 1.0f), ObjectAnimator.ofFloat(zm4Var.j, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(zm4Var.j, View.SCALE_Y, 1.0f));
                animatorSet.start();
            } else {
                b = 1;
            }
            zm4Var.l();
            xh8 xh8Var2 = zm4Var.l;
            this.c = b;
            rc3Var.d();
            return xh8Var2;
        }
        p4d.g(this.c, "startFloating in state ");
        return null;
    }
}
