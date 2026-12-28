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
import android.widget.FrameLayout;
import android.widget.ImageView;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;
public final class xm8 {
    public final um8 a;
    public final we3 b;
    public byte c = 0;
    public byte d = 0;
    public oq4 e;
    public boolean f;
    public boolean g;
    public boolean h;

    public xm8(we3 we3Var, um8 um8Var) {
        this.b = we3Var;
        this.a = um8Var;
    }

    public final void a(d8f d8fVar) {
        oq4 oq4Var;
        if (this.c == 1 && (oq4Var = this.e) != null) {
            this.e = null;
            this.c = (byte) 0;
            oq4Var.O = true;
            oq4Var.d();
            nm.i3(new mj4(oq4Var, d8fVar, (byte) 16), 100L);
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
        oq4 oq4Var = this.e;
        we3 we3Var = this.b;
        um8 um8Var = this.a;
        if (oq4Var != null) {
            this.e = null;
            if (z && b == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            Objects.requireNonNull(um8Var);
            hh8 hh8Var = new hh8(um8Var, (byte) 18);
            if (!oq4Var.O) {
                oq4Var.O = true;
                oq4Var.d();
                xxa xxaVar = oq4Var.H;
                if (xxaVar != null) {
                    xxaVar.d();
                    oq4Var.I.d();
                }
                if (z3 && oq4Var.i) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.setDuration(250L);
                    animatorSet.setInterpolator(h63.f);
                    animatorSet.playTogether(ObjectAnimator.ofFloat(oq4Var.k, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(oq4Var.k, View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(oq4Var.k, View.SCALE_Y, 0.1f));
                    animatorSet.addListener(new u5(oq4Var, hh8Var, (byte) 23));
                    animatorSet.start();
                } else {
                    oq4Var.f(hh8Var);
                }
            }
            we3Var.g(this, b);
            return;
        }
        um8Var.U();
        we3Var.g(this, b);
    }

    public final Bitmap d() {
        Bitmap bitmap;
        Bitmap.Config config;
        oq4 oq4Var = this.e;
        if (oq4Var != null) {
            try {
                ImageView imageView = oq4Var.o;
                if (imageView != null && imageView.getVisibility() == 0 && (oq4Var.o.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) oq4Var.o.getDrawable()).getBitmap()) != null && !bitmap.isRecycled()) {
                    if (bitmap.getConfig() != null) {
                        config = bitmap.getConfig();
                    } else {
                        config = Bitmap.Config.ARGB_8888;
                    }
                    return bitmap.copy(config, false);
                }
                ym8 ym8Var = oq4Var.m;
                if (ym8Var != null && ym8Var.isAvailable()) {
                    return oq4Var.m.getBitmap();
                }
                return null;
            } catch (Throwable th) {
                tg4.g(th, true);
                return null;
            }
        }
        return null;
    }

    public final void e() {
        oq4 oq4Var = this.e;
        if (oq4Var != null) {
            oq4Var.l();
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
        this.b.g(this, 0);
    }

    public final ym8 i(Activity activity, Bitmap bitmap, boolean z) {
        float f;
        float f2;
        we3 we3Var;
        int i;
        int i2;
        float f3;
        int i3;
        int i4;
        byte b;
        float n;
        float e;
        if (this.c == 0) {
            we3 we3Var2 = this.b;
            ArrayList arrayList = (ArrayList) we3Var2.c;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                xm8 xm8Var = (xm8) arrayList.get(size);
                if (xm8Var != this && xm8Var.g() && xm8Var.a.J() == this.a.J()) {
                    xm8Var.b();
                }
            }
            final oq4 oq4Var = new oq4(this, activity);
            this.e = oq4Var;
            RectF rectF = new RectF();
            um8 um8Var = oq4Var.b;
            boolean z2 = oq4Var.d;
            if (z2) {
                float M = nm.M(126.0f);
                SharedPreferences sharedPreferences = lq4.c(true).a;
                float f4 = sharedPreferences.getFloat("x", -1.0f);
                float f5 = sharedPreferences.getFloat("y", -1.0f);
                if (f4 != -1.0f) {
                    n = oq4.p(f4, M);
                } else {
                    n = (nm.q.x - M) - oq4.n();
                }
                if (f5 != -1.0f) {
                    e = oq4.e(f5, M);
                } else {
                    e = oq4.e(oq4.n() + a.getCurrentActionBarHeight(), M);
                }
                float f6 = e + nm.m;
                rectF.set(n, f6, n + M, M + f6);
                oq4Var.E = 1.0f;
                oq4Var.D = 1.0f;
            } else {
                oq4.k(rectF, um8Var.L(), um8Var.Z());
                oq4Var.D = lq4.c(z2).a.getFloat("scale_factor", 1.0f);
                Point point = nm.q;
                oq4Var.E = (Math.min(point.x, point.y) - (oq4.n() * 2.0f)) / oq4Var.i();
            }
            oq4Var.B = (int) rectF.width();
            oq4Var.C = (int) rectF.height();
            oq4Var.F = rectF.left;
            oq4Var.G = rectF.top - nm.m;
            int L = um8Var.L();
            int Z = um8Var.Z();
            if (L > 0 && Z > 0) {
                f = Z / L;
            } else {
                f = 0.5625f;
            }
            if (f < 1.0f) {
                f2 = 0.6f;
            } else {
                f2 = 0.45f;
            }
            jaf jafVar = oq4Var.J;
            jafVar.q = f2;
            jafVar.a();
            xxa xxaVar = new xxa(oq4Var, oq4.X);
            yxa yxaVar = new yxa();
            yxaVar.a(0.75f);
            yxaVar.b(650.0f);
            xxaVar.m = yxaVar;
            xxaVar.a(new ew3() {
                @Override
                public final void a(xxa xxaVar2, boolean z3, float f7, float f8) {
                    byte b2 = r2;
                    oq4 oq4Var2 = oq4Var;
                    switch (b2) {
                        case 0:
                            lq4.c(oq4Var2.d).a.edit().putFloat("x", f7).apply();
                            oq4Var2.a.b.d();
                            return;
                        default:
                            lq4.c(oq4Var2.d).a.edit().putFloat("y", f7).apply();
                            oq4Var2.a.b.d();
                            return;
                    }
                }
            });
            oq4Var.H = xxaVar;
            xxa xxaVar2 = new xxa(oq4Var, oq4.Y);
            yxa yxaVar2 = new yxa();
            yxaVar2.a(0.75f);
            yxaVar2.b(650.0f);
            xxaVar2.m = yxaVar2;
            xxaVar2.a(new ew3() {
                @Override
                public final void a(xxa xxaVar22, boolean z3, float f7, float f8) {
                    byte b2 = r2;
                    oq4 oq4Var2 = oq4Var;
                    switch (b2) {
                        case 0:
                            lq4.c(oq4Var2.d).a.edit().putFloat("x", f7).apply();
                            oq4Var2.a.b.d();
                            return;
                        default:
                            lq4.c(oq4Var2.d).a.edit().putFloat("y", f7).apply();
                            oq4Var2.a.b.d();
                            return;
                    }
                }
            });
            oq4Var.I = xxaVar2;
            Activity activity2 = oq4Var.c;
            int scaledTouchSlop = ViewConfiguration.get(activity2).getScaledTouchSlop();
            ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(activity2, new j53(oq4Var, (byte) 1));
            oq4Var.t = scaleGestureDetector;
            scaleGestureDetector.setQuickScaleEnabled(false);
            oq4Var.t.setStylusScaleEnabled(false);
            oq4Var.u = new yd3(activity2, new kq4(oq4Var, scaledTouchSlop));
            oq4Var.l = new gq4(oq4Var, activity2, (byte) 1);
            nq4 nq4Var = new nq4(oq4Var, activity2);
            oq4Var.k = nq4Var;
            nq4Var.addView(oq4Var.l, nqh.c(-1.0f, -1));
            gq4 gq4Var = oq4Var.l;
            if (z2) {
                gq4Var.setOutlineProvider(xef.a);
            } else {
                hk hkVar = xef.a;
                gq4Var.setOutlineProvider(new vef(0, nm.M(10.0f)));
                cke.h(aje.Pg, null, oq4Var.l);
            }
            gq4 gq4Var2 = oq4Var.l;
            boolean z3 = oq4Var.e;
            gq4Var2.setClipToOutline(!z3);
            ImageView imageView = new ImageView(activity2);
            oq4Var.o = imageView;
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            oq4Var.o.setVisibility(8);
            oq4Var.l.addView(oq4Var.o, nqh.c(-1.0f, -1));
            if (z2) {
                mq4 mq4Var = new mq4(oq4Var, activity2);
                oq4Var.s = mq4Var;
                oq4Var.l.addView(mq4Var, nqh.c(-1.0f, -1));
                we3Var = we3Var2;
                f3 = -1.0f;
                i3 = -1;
            } else {
                jafVar.n = new ae3(oq4Var, (byte) 6);
                oq4Var.p = new gq4(oq4Var, activity2, (byte) 0);
                gq4 gq4Var3 = oq4Var.p;
                Objects.requireNonNull(gq4Var3);
                oq4Var.K = new j7a(new zk4(gq4Var3, (byte) 8), true);
                oq4Var.p.setWillNotDraw(false);
                oq4Var.p.setAlpha(0.0f);
                View view = new View(activity2);
                view.setBackgroundColor(1275068416);
                oq4Var.p.addView(view, nqh.c(-1.0f, -1));
                int M2 = nm.M(8.0f);
                ImageView imageView2 = new ImageView(activity2);
                imageView2.setImageResource(2131232578);
                int i5 = aje.Qg;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                cke.s(imageView2, i5, null, mode);
                int i6 = aje.c6;
                we3Var = we3Var2;
                wu9 d0 = aje.d0(aje.v0(null, i6, false), 1, -1);
                yje M3 = cke.M(i6);
                imageView2.setBackground(d0);
                cke.j(imageView2, d0, null, M3, null);
                imageView2.setPadding(M2, M2, M2, M2);
                imageView2.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        oq4 oq4Var2 = oq4Var;
                        switch (b2) {
                            case 0:
                                oq4Var2.a.c(true, true);
                                return;
                            case 1:
                                xm8 xm8Var2 = oq4Var2.a;
                                if (xm8Var2.c == 1) {
                                    we3 we3Var3 = xm8Var2.b;
                                    hh8 hh8Var = new hh8(xm8Var2, (byte) 19);
                                    if (we3Var3.b && (launchActivity = (LaunchActivity) we3Var3.f) != null && !nm.J1(launchActivity)) {
                                        hh8Var.run();
                                        return;
                                    }
                                    ((ArrayList) we3Var3.d).add(hh8Var);
                                    if (((LaunchActivity) we3Var3.f) != null && !we3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) we3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            tg4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                oq4Var2.r();
                                return;
                        }
                    }
                });
                oq4Var.p.addView(imageView2, nqh.d(38, 38.0f, 5, 0.0f, 4.0f, 4.0f, 0.0f));
                ImageView imageView3 = new ImageView(activity2);
                imageView3.setImageResource(2131232579);
                cke.s(imageView3, i5, null, mode);
                wu9 d02 = aje.d0(aje.v0(null, i6, false), 1, -1);
                yje M4 = cke.M(i6);
                imageView3.setBackground(d02);
                cke.j(imageView3, d02, null, M4, null);
                imageView3.setPadding(M2, M2, M2, M2);
                imageView3.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        oq4 oq4Var2 = oq4Var;
                        switch (b2) {
                            case 0:
                                oq4Var2.a.c(true, true);
                                return;
                            case 1:
                                xm8 xm8Var2 = oq4Var2.a;
                                if (xm8Var2.c == 1) {
                                    we3 we3Var3 = xm8Var2.b;
                                    hh8 hh8Var = new hh8(xm8Var2, (byte) 19);
                                    if (we3Var3.b && (launchActivity = (LaunchActivity) we3Var3.f) != null && !nm.J1(launchActivity)) {
                                        hh8Var.run();
                                        return;
                                    }
                                    ((ArrayList) we3Var3.d).add(hh8Var);
                                    if (((LaunchActivity) we3Var3.f) != null && !we3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) we3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            tg4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                oq4Var2.r();
                                return;
                        }
                    }
                });
                oq4Var.p.addView(imageView3, nqh.d(38, 38.0f, 5, 0.0f, 4.0f, 48.0f, 0.0f));
                ImageView imageView4 = new ImageView(activity2);
                oq4Var.q = imageView4;
                cke.s(imageView4, i5, null, mode);
                cke.R(oq4Var.q, aje.d0(aje.v0(null, i6, false), 1, -1), null, cke.M(i6), null);
                oq4Var.q.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        oq4 oq4Var2 = oq4Var;
                        switch (b2) {
                            case 0:
                                oq4Var2.a.c(true, true);
                                return;
                            case 1:
                                xm8 xm8Var2 = oq4Var2.a;
                                if (xm8Var2.c == 1) {
                                    we3 we3Var3 = xm8Var2.b;
                                    hh8 hh8Var = new hh8(xm8Var2, (byte) 19);
                                    if (we3Var3.b && (launchActivity = (LaunchActivity) we3Var3.f) != null && !nm.J1(launchActivity)) {
                                        hh8Var.run();
                                        return;
                                    }
                                    ((ArrayList) we3Var3.d).add(hh8Var);
                                    if (((LaunchActivity) we3Var3.f) != null && !we3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) we3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            tg4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                oq4Var2.r();
                                return;
                        }
                    }
                });
                ImageView imageView5 = oq4Var.q;
                if (um8Var.k0()) {
                    i = 0;
                } else {
                    i = 8;
                }
                imageView5.setVisibility(i);
                oq4Var.p.addView(oq4Var.q, nqh.e(38, 38, 17));
                zc zcVar = new zc(oq4Var, activity2);
                oq4Var.r = zcVar;
                if (um8Var.k0()) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                zcVar.setVisibility(i2);
                f3 = -1.0f;
                i3 = -1;
                oq4Var.p.addView(oq4Var.r, nqh.c(-1.0f, -1));
                oq4Var.l.addView(oq4Var.p, nqh.c(-1.0f, -1));
            }
            View G = um8Var.G();
            oq4Var.n = G;
            if (G != null) {
                nm.F2(G);
                gq4 gq4Var4 = oq4Var.l;
                View view2 = oq4Var.n;
                FrameLayout.LayoutParams c = nqh.c(f3, i3);
                i4 = 0;
                gq4Var4.addView(view2, 0, c);
            } else {
                ym8 ym8Var = new ym8(activity2);
                oq4Var.m = ym8Var;
                if (z2 && !z3) {
                    ym8Var.setScaleX(1.0166667f);
                    oq4Var.m.setScaleY(1.0166667f);
                }
                i4 = 0;
                oq4Var.l.addView(oq4Var.m, 0, nqh.c(-1.0f, -1));
            }
            if (bitmap != null && oq4Var.m != null) {
                oq4Var.o.setImageBitmap(bitmap);
                oq4Var.o.setVisibility(i4);
                oq4Var.m.setFirstFrameCallback(new eq4(oq4Var, (byte) 3));
            }
            oq4Var.a();
            if (z) {
                oq4Var.k.setAlpha(0.0f);
                oq4Var.k.setScaleX(0.1f);
                oq4Var.k.setScaleY(0.1f);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(250L);
                animatorSet.setInterpolator(h63.f);
                b = 1;
                animatorSet.playTogether(ObjectAnimator.ofFloat(oq4Var.k, View.ALPHA, 1.0f), ObjectAnimator.ofFloat(oq4Var.k, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(oq4Var.k, View.SCALE_Y, 1.0f));
                animatorSet.start();
            } else {
                b = 1;
            }
            oq4Var.l();
            ym8 ym8Var2 = oq4Var.m;
            this.c = b;
            we3Var.d();
            return ym8Var2;
        }
        i1g.f(this.c, "startFloating in state ");
        return null;
    }
}
