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
public final class xg8 {
    public final ug8 a;
    public final nd3 b;
    public byte c = 0;
    public byte d = 0;
    public an4 e;
    public boolean f;
    public boolean g;
    public boolean h;

    public xg8(nd3 nd3Var, ug8 ug8Var) {
        this.b = nd3Var;
        this.a = ug8Var;
    }

    public final void a(rfc rfcVar) {
        an4 an4Var;
        if (this.c == 1 && (an4Var = this.e) != null) {
            this.e = null;
            this.c = (byte) 0;
            an4Var.N = true;
            an4Var.d();
            hm.d3(new vf4(an4Var, rfcVar, (byte) 9), 100L);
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
        an4 an4Var = this.e;
        nd3 nd3Var = this.b;
        ug8 ug8Var = this.a;
        if (an4Var != null) {
            this.e = null;
            if (z && b == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            Objects.requireNonNull(ug8Var);
            z48 z48Var = new z48(ug8Var, (byte) 27);
            if (!an4Var.N) {
                an4Var.N = true;
                an4Var.d();
                qsa qsaVar = an4Var.G;
                if (qsaVar != null) {
                    qsaVar.d();
                    an4Var.H.d();
                }
                if (z3 && an4Var.h) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.setDuration(250L);
                    animatorSet.setInterpolator(r53.f);
                    animatorSet.playTogether(ObjectAnimator.ofFloat(an4Var.j, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(an4Var.j, View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(an4Var.j, View.SCALE_Y, 0.1f));
                    animatorSet.addListener(new v5(an4Var, z48Var, (byte) 21));
                    animatorSet.start();
                } else {
                    an4Var.f(z48Var);
                }
            }
            nd3Var.j(this, b);
            return;
        }
        ug8Var.e0();
        nd3Var.j(this, b);
    }

    public final Bitmap d() {
        Bitmap bitmap;
        Bitmap.Config config;
        an4 an4Var = this.e;
        if (an4Var != null) {
            try {
                ImageView imageView = an4Var.n;
                if (imageView != null && imageView.getVisibility() == 0 && (an4Var.n.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) an4Var.n.getDrawable()).getBitmap()) != null && !bitmap.isRecycled()) {
                    if (bitmap.getConfig() != null) {
                        config = bitmap.getConfig();
                    } else {
                        config = Bitmap.Config.ARGB_8888;
                    }
                    return bitmap.copy(config, false);
                }
                yg8 yg8Var = an4Var.l;
                if (yg8Var != null && yg8Var.isAvailable()) {
                    return an4Var.l.getBitmap();
                }
                return null;
            } catch (Throwable th) {
                fd4.g(th, true);
                return null;
            }
        }
        return null;
    }

    public final void e() {
        an4 an4Var = this.e;
        if (an4Var != null) {
            an4Var.l();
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

    public final yg8 i(Activity activity, Bitmap bitmap, boolean z) {
        float f;
        float f2;
        nd3 nd3Var;
        int i;
        int i2;
        float f3;
        int i3;
        byte b;
        float n;
        float e;
        if (this.c == 0) {
            nd3 nd3Var2 = this.b;
            ArrayList arrayList = (ArrayList) nd3Var2.c;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                xg8 xg8Var = (xg8) arrayList.get(size);
                if (xg8Var != this && xg8Var.g() && xg8Var.a.R() == this.a.R()) {
                    xg8Var.b();
                }
            }
            final an4 an4Var = new an4(this, activity);
            this.e = an4Var;
            RectF rectF = new RectF();
            ug8 ug8Var = an4Var.b;
            boolean z2 = an4Var.d;
            if (z2) {
                float L = hm.L(126.0f);
                SharedPreferences sharedPreferences = (SharedPreferences) ci4.K(true).b;
                float f4 = sharedPreferences.getFloat("x", -1.0f);
                float f5 = sharedPreferences.getFloat("y", -1.0f);
                if (f4 != -1.0f) {
                    n = an4.p(f4, L);
                } else {
                    n = (hm.q.x - L) - an4.n();
                }
                if (f5 != -1.0f) {
                    e = an4.e(f5, L);
                } else {
                    e = an4.e(an4.n() + a.getCurrentActionBarHeight(), L);
                }
                float f6 = e + hm.m;
                rectF.set(n, f6, n + L, L + f6);
                an4Var.D = 1.0f;
                an4Var.C = 1.0f;
            } else {
                an4.k(rectF, ug8Var.T(), ug8Var.o0());
                an4Var.C = ((SharedPreferences) ci4.K(z2).b).getFloat("scale_factor", 1.0f);
                Point point = hm.q;
                an4Var.D = (Math.min(point.x, point.y) - (an4.n() * 2.0f)) / an4Var.i();
            }
            an4Var.A = (int) rectF.width();
            an4Var.B = (int) rectF.height();
            an4Var.E = rectF.left;
            an4Var.F = rectF.top - hm.m;
            int T = ug8Var.T();
            int o0 = ug8Var.o0();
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
            thc thcVar = an4Var.I;
            thcVar.q = f2;
            thcVar.a();
            qsa qsaVar = new qsa(an4Var, an4.W);
            rsa rsaVar = new rsa();
            rsaVar.a(0.75f);
            rsaVar.b(650.0f);
            qsaVar.m = rsaVar;
            qsaVar.a(new yt3() {
                @Override
                public final void a(qsa qsaVar2, boolean z3, float f7, float f8) {
                    byte b2 = r2;
                    an4 an4Var2 = an4Var;
                    switch (b2) {
                        case 0:
                            ((SharedPreferences) ci4.K(an4Var2.d).b).edit().putFloat("x", f7).apply();
                            an4Var2.a.b.d();
                            return;
                        default:
                            ((SharedPreferences) ci4.K(an4Var2.d).b).edit().putFloat("y", f7).apply();
                            an4Var2.a.b.d();
                            return;
                    }
                }
            });
            an4Var.G = qsaVar;
            qsa qsaVar2 = new qsa(an4Var, an4.X);
            rsa rsaVar2 = new rsa();
            rsaVar2.a(0.75f);
            rsaVar2.b(650.0f);
            qsaVar2.m = rsaVar2;
            qsaVar2.a(new yt3() {
                @Override
                public final void a(qsa qsaVar22, boolean z3, float f7, float f8) {
                    byte b2 = r2;
                    an4 an4Var2 = an4Var;
                    switch (b2) {
                        case 0:
                            ((SharedPreferences) ci4.K(an4Var2.d).b).edit().putFloat("x", f7).apply();
                            an4Var2.a.b.d();
                            return;
                        default:
                            ((SharedPreferences) ci4.K(an4Var2.d).b).edit().putFloat("y", f7).apply();
                            an4Var2.a.b.d();
                            return;
                    }
                }
            });
            an4Var.H = qsaVar2;
            Activity activity2 = an4Var.c;
            int scaledTouchSlop = ViewConfiguration.get(activity2).getScaledTouchSlop();
            ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(activity2, new t43(an4Var, (byte) 1));
            an4Var.s = scaleGestureDetector;
            scaleGestureDetector.setQuickScaleEnabled(false);
            an4Var.s.setStylusScaleEnabled(false);
            an4Var.t = new tk3(activity2, new xm4(an4Var, scaledTouchSlop));
            an4Var.k = new tm4(an4Var, activity2, (byte) 1);
            zm4 zm4Var = new zm4(an4Var, activity2);
            an4Var.j = zm4Var;
            zm4Var.addView(an4Var.k, dve.c(-1.0f, -1));
            tm4 tm4Var = an4Var.k;
            if (z2) {
                tm4Var.setOutlineProvider(blc.a);
            } else {
                yj yjVar = blc.a;
                tm4Var.setOutlineProvider(new zkc(0, hm.L(10.0f)));
                asb.h(brb.Xg, null, an4Var.k);
            }
            an4Var.k.setClipToOutline(true);
            ImageView imageView = new ImageView(activity2);
            an4Var.n = imageView;
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            an4Var.n.setVisibility(8);
            an4Var.k.addView(an4Var.n, dve.c(-1.0f, -1));
            if (z2) {
                ym4 ym4Var = new ym4(an4Var, activity2);
                an4Var.r = ym4Var;
                an4Var.k.addView(ym4Var, dve.c(-1.0f, -1));
                nd3Var = nd3Var2;
                f3 = -1.0f;
                i3 = -1;
            } else {
                thcVar.n = new a54(an4Var, (byte) 3);
                an4Var.o = new tm4(an4Var, activity2, (byte) 0);
                tm4 tm4Var2 = an4Var.o;
                Objects.requireNonNull(tm4Var2);
                an4Var.J = new v1a(new qi4(tm4Var2, (byte) 3), true);
                an4Var.o.setWillNotDraw(false);
                an4Var.o.setAlpha(0.0f);
                View view = new View(activity2);
                view.setBackgroundColor(1275068416);
                an4Var.o.addView(view, dve.c(-1.0f, -1));
                int L2 = hm.L(8.0f);
                ImageView imageView2 = new ImageView(activity2);
                imageView2.setImageResource(2131232564);
                int i4 = brb.Yg;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                asb.s(imageView2, i4, null, mode);
                int i5 = brb.i6;
                nd3Var = nd3Var2;
                hg0 f0 = brb.f0(brb.w0(null, i5, false), 1, -1);
                wrb M = asb.M(i5);
                imageView2.setBackground(f0);
                asb.j(imageView2, f0, null, M, null);
                imageView2.setPadding(L2, L2, L2, L2);
                imageView2.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        an4 an4Var2 = an4Var;
                        switch (b2) {
                            case 0:
                                an4Var2.a.c(true, true);
                                return;
                            case 1:
                                xg8 xg8Var2 = an4Var2.a;
                                if (xg8Var2.c == 1) {
                                    nd3 nd3Var3 = xg8Var2.b;
                                    z48 z48Var = new z48(xg8Var2, (byte) 28);
                                    if (nd3Var3.b && (launchActivity = (LaunchActivity) nd3Var3.f) != null && !hm.F1(launchActivity)) {
                                        z48Var.run();
                                        return;
                                    }
                                    ((ArrayList) nd3Var3.d).add(z48Var);
                                    if (((LaunchActivity) nd3Var3.f) != null && !nd3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) nd3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            fd4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                an4Var2.r();
                                return;
                        }
                    }
                });
                an4Var.o.addView(imageView2, dve.d(38, 38.0f, 5, 0.0f, 4.0f, 4.0f, 0.0f));
                ImageView imageView3 = new ImageView(activity2);
                imageView3.setImageResource(2131232565);
                asb.s(imageView3, i4, null, mode);
                hg0 f02 = brb.f0(brb.w0(null, i5, false), 1, -1);
                wrb M2 = asb.M(i5);
                imageView3.setBackground(f02);
                asb.j(imageView3, f02, null, M2, null);
                imageView3.setPadding(L2, L2, L2, L2);
                imageView3.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        an4 an4Var2 = an4Var;
                        switch (b2) {
                            case 0:
                                an4Var2.a.c(true, true);
                                return;
                            case 1:
                                xg8 xg8Var2 = an4Var2.a;
                                if (xg8Var2.c == 1) {
                                    nd3 nd3Var3 = xg8Var2.b;
                                    z48 z48Var = new z48(xg8Var2, (byte) 28);
                                    if (nd3Var3.b && (launchActivity = (LaunchActivity) nd3Var3.f) != null && !hm.F1(launchActivity)) {
                                        z48Var.run();
                                        return;
                                    }
                                    ((ArrayList) nd3Var3.d).add(z48Var);
                                    if (((LaunchActivity) nd3Var3.f) != null && !nd3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) nd3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            fd4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                an4Var2.r();
                                return;
                        }
                    }
                });
                an4Var.o.addView(imageView3, dve.d(38, 38.0f, 5, 0.0f, 4.0f, 48.0f, 0.0f));
                ImageView imageView4 = new ImageView(activity2);
                an4Var.p = imageView4;
                asb.s(imageView4, i4, null, mode);
                asb.R(an4Var.p, brb.f0(brb.w0(null, i5, false), 1, -1), null, asb.M(i5), null);
                an4Var.p.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        an4 an4Var2 = an4Var;
                        switch (b2) {
                            case 0:
                                an4Var2.a.c(true, true);
                                return;
                            case 1:
                                xg8 xg8Var2 = an4Var2.a;
                                if (xg8Var2.c == 1) {
                                    nd3 nd3Var3 = xg8Var2.b;
                                    z48 z48Var = new z48(xg8Var2, (byte) 28);
                                    if (nd3Var3.b && (launchActivity = (LaunchActivity) nd3Var3.f) != null && !hm.F1(launchActivity)) {
                                        z48Var.run();
                                        return;
                                    }
                                    ((ArrayList) nd3Var3.d).add(z48Var);
                                    if (((LaunchActivity) nd3Var3.f) != null && !nd3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) nd3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            fd4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                an4Var2.r();
                                return;
                        }
                    }
                });
                ImageView imageView5 = an4Var.p;
                if (ug8Var.z0()) {
                    i = 0;
                } else {
                    i = 8;
                }
                imageView5.setVisibility(i);
                an4Var.o.addView(an4Var.p, dve.e(38, 38, 17));
                zc zcVar = new zc(an4Var, activity2);
                an4Var.q = zcVar;
                if (ug8Var.z0()) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                zcVar.setVisibility(i2);
                f3 = -1.0f;
                i3 = -1;
                an4Var.o.addView(an4Var.q, dve.c(-1.0f, -1));
                an4Var.k.addView(an4Var.o, dve.c(-1.0f, -1));
            }
            View O = ug8Var.O();
            an4Var.m = O;
            if (O != null) {
                hm.B2(O);
                an4Var.k.addView(an4Var.m, 0, dve.c(f3, i3));
            } else {
                yg8 yg8Var = new yg8(activity2);
                an4Var.l = yg8Var;
                if (z2) {
                    yg8Var.setScaleX(1.0166667f);
                    an4Var.l.setScaleY(1.0166667f);
                }
                an4Var.k.addView(an4Var.l, 0, dve.c(-1.0f, -1));
            }
            if (bitmap != null && an4Var.l != null) {
                an4Var.n.setImageBitmap(bitmap);
                an4Var.n.setVisibility(0);
                an4Var.l.setFirstFrameCallback(new rm4(an4Var, (byte) 3));
            }
            an4Var.a();
            if (z) {
                an4Var.j.setAlpha(0.0f);
                an4Var.j.setScaleX(0.1f);
                an4Var.j.setScaleY(0.1f);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(250L);
                animatorSet.setInterpolator(r53.f);
                b = 1;
                animatorSet.playTogether(ObjectAnimator.ofFloat(an4Var.j, View.ALPHA, 1.0f), ObjectAnimator.ofFloat(an4Var.j, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(an4Var.j, View.SCALE_Y, 1.0f));
                animatorSet.start();
            } else {
                b = 1;
            }
            an4Var.l();
            yg8 yg8Var2 = an4Var.l;
            this.c = b;
            nd3Var.d();
            return yg8Var2;
        }
        w3d.g(this.c, "startFloating in state ");
        return null;
    }
}
