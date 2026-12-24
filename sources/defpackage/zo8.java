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
public final class zo8 {
    public final wo8 a;
    public final xe3 b;
    public byte c = 0;
    public byte d = 0;
    public tp4 e;
    public boolean f;
    public boolean g;
    public boolean h;

    public zo8(xe3 xe3Var, wo8 wo8Var) {
        this.b = xe3Var;
        this.a = wo8Var;
    }

    public final void a(cqc cqcVar) {
        tp4 tp4Var;
        if (this.c == 1 && (tp4Var = this.e) != null) {
            this.e = null;
            this.c = (byte) 0;
            tp4Var.N = true;
            tp4Var.d();
            bm.h3(new pi4(tp4Var, cqcVar, (byte) 8), 100L);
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
        tp4 tp4Var = this.e;
        xe3 xe3Var = this.b;
        wo8 wo8Var = this.a;
        if (tp4Var != null) {
            this.e = null;
            if (z && b == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            Objects.requireNonNull(wo8Var);
            zm8 zm8Var = new zm8(wo8Var, (byte) 8);
            if (!tp4Var.N) {
                tp4Var.N = true;
                tp4Var.d();
                l1b l1bVar = tp4Var.G;
                if (l1bVar != null) {
                    l1bVar.d();
                    tp4Var.H.d();
                }
                if (z3 && tp4Var.h) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.setDuration(250L);
                    animatorSet.setInterpolator(a73.f);
                    animatorSet.playTogether(ObjectAnimator.ofFloat(tp4Var.j, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(tp4Var.j, View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(tp4Var.j, View.SCALE_Y, 0.1f));
                    animatorSet.addListener(new v5(tp4Var, zm8Var, (byte) 23));
                    animatorSet.start();
                } else {
                    tp4Var.f(zm8Var);
                }
            }
            xe3Var.j(this, b);
            return;
        }
        wo8Var.g0();
        xe3Var.j(this, b);
    }

    public final Bitmap d() {
        Bitmap bitmap;
        Bitmap.Config config;
        tp4 tp4Var = this.e;
        if (tp4Var != null) {
            try {
                ImageView imageView = tp4Var.n;
                if (imageView != null && imageView.getVisibility() == 0 && (tp4Var.n.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) tp4Var.n.getDrawable()).getBitmap()) != null && !bitmap.isRecycled()) {
                    if (bitmap.getConfig() != null) {
                        config = bitmap.getConfig();
                    } else {
                        config = Bitmap.Config.ARGB_8888;
                    }
                    return bitmap.copy(config, false);
                }
                ap8 ap8Var = tp4Var.l;
                if (ap8Var != null && ap8Var.isAvailable()) {
                    return tp4Var.l.getBitmap();
                }
                return null;
            } catch (Throwable th) {
                zf4.g(th, true);
                return null;
            }
        }
        return null;
    }

    public final void e() {
        tp4 tp4Var = this.e;
        if (tp4Var != null) {
            tp4Var.l();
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

    public final ap8 i(Activity activity, Bitmap bitmap, boolean z) {
        float f;
        float f2;
        xe3 xe3Var;
        int i;
        int i2;
        float f3;
        int i3;
        byte b;
        float n;
        float e;
        if (this.c == 0) {
            xe3 xe3Var2 = this.b;
            ArrayList arrayList = (ArrayList) xe3Var2.c;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                zo8 zo8Var = (zo8) arrayList.get(size);
                if (zo8Var != this && zo8Var.g() && zo8Var.a.S() == this.a.S()) {
                    zo8Var.b();
                }
            }
            final tp4 tp4Var = new tp4(this, activity);
            this.e = tp4Var;
            RectF rectF = new RectF();
            wo8 wo8Var = tp4Var.b;
            boolean z2 = tp4Var.d;
            if (z2) {
                float M = bm.M(126.0f);
                SharedPreferences sharedPreferences = qp4.b(true).a;
                float f4 = sharedPreferences.getFloat("x", -1.0f);
                float f5 = sharedPreferences.getFloat("y", -1.0f);
                if (f4 != -1.0f) {
                    n = tp4.p(f4, M);
                } else {
                    n = (bm.q.x - M) - tp4.n();
                }
                if (f5 != -1.0f) {
                    e = tp4.e(f5, M);
                } else {
                    e = tp4.e(tp4.n() + a.getCurrentActionBarHeight(), M);
                }
                float f6 = e + bm.m;
                rectF.set(n, f6, n + M, M + f6);
                tp4Var.D = 1.0f;
                tp4Var.C = 1.0f;
            } else {
                tp4.k(rectF, wo8Var.X(), wo8Var.n0());
                tp4Var.C = qp4.b(z2).a.getFloat("scale_factor", 1.0f);
                Point point = bm.q;
                tp4Var.D = (Math.min(point.x, point.y) - (tp4.n() * 2.0f)) / tp4Var.i();
            }
            tp4Var.A = (int) rectF.width();
            tp4Var.B = (int) rectF.height();
            tp4Var.E = rectF.left;
            tp4Var.F = rectF.top - bm.m;
            int X = wo8Var.X();
            int n0 = wo8Var.n0();
            if (X > 0 && n0 > 0) {
                f = n0 / X;
            } else {
                f = 0.5625f;
            }
            if (f < 1.0f) {
                f2 = 0.6f;
            } else {
                f2 = 0.45f;
            }
            jsc jscVar = tp4Var.I;
            jscVar.q = f2;
            jscVar.a();
            l1b l1bVar = new l1b(tp4Var, tp4.W);
            m1b m1bVar = new m1b();
            m1bVar.a(0.75f);
            m1bVar.b(650.0f);
            l1bVar.m = m1bVar;
            l1bVar.a(new rv3() {
                @Override
                public final void a(l1b l1bVar2, boolean z3, float f7, float f8) {
                    byte b2 = r2;
                    tp4 tp4Var2 = tp4Var;
                    switch (b2) {
                        case 0:
                            qp4.b(tp4Var2.d).a.edit().putFloat("x", f7).apply();
                            tp4Var2.a.b.d();
                            return;
                        default:
                            qp4.b(tp4Var2.d).a.edit().putFloat("y", f7).apply();
                            tp4Var2.a.b.d();
                            return;
                    }
                }
            });
            tp4Var.G = l1bVar;
            l1b l1bVar2 = new l1b(tp4Var, tp4.X);
            m1b m1bVar2 = new m1b();
            m1bVar2.a(0.75f);
            m1bVar2.b(650.0f);
            l1bVar2.m = m1bVar2;
            l1bVar2.a(new rv3() {
                @Override
                public final void a(l1b l1bVar22, boolean z3, float f7, float f8) {
                    byte b2 = r2;
                    tp4 tp4Var2 = tp4Var;
                    switch (b2) {
                        case 0:
                            qp4.b(tp4Var2.d).a.edit().putFloat("x", f7).apply();
                            tp4Var2.a.b.d();
                            return;
                        default:
                            qp4.b(tp4Var2.d).a.edit().putFloat("y", f7).apply();
                            tp4Var2.a.b.d();
                            return;
                    }
                }
            });
            tp4Var.H = l1bVar2;
            Activity activity2 = tp4Var.c;
            int scaledTouchSlop = ViewConfiguration.get(activity2).getScaledTouchSlop();
            ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(activity2, new c63(tp4Var, (byte) 1));
            tp4Var.s = scaleGestureDetector;
            scaleGestureDetector.setQuickScaleEnabled(false);
            tp4Var.s.setStylusScaleEnabled(false);
            tp4Var.t = new gm3(activity2, new pp4(tp4Var, scaledTouchSlop));
            tp4Var.k = new lp4(tp4Var, activity2, (byte) 1);
            sp4 sp4Var = new sp4(tp4Var, activity2);
            tp4Var.j = sp4Var;
            sp4Var.addView(tp4Var.k, n6f.c(-1.0f, -1));
            lp4 lp4Var = tp4Var.k;
            if (z2) {
                lp4Var.setOutlineProvider(svc.a);
            } else {
                sj sjVar = svc.a;
                lp4Var.setOutlineProvider(new qvc(0, bm.M(10.0f)));
                r1c.h(p0c.Pg, null, tp4Var.k);
            }
            tp4Var.k.setClipToOutline(true);
            ImageView imageView = new ImageView(activity2);
            tp4Var.n = imageView;
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            tp4Var.n.setVisibility(8);
            tp4Var.k.addView(tp4Var.n, n6f.c(-1.0f, -1));
            if (z2) {
                rp4 rp4Var = new rp4(tp4Var, activity2);
                tp4Var.r = rp4Var;
                tp4Var.k.addView(rp4Var, n6f.c(-1.0f, -1));
                xe3Var = xe3Var2;
                f3 = -1.0f;
                i3 = -1;
            } else {
                jscVar.n = new zd3(tp4Var);
                tp4Var.o = new lp4(tp4Var, activity2, (byte) 0);
                lp4 lp4Var2 = tp4Var.o;
                Objects.requireNonNull(lp4Var2);
                tp4Var.J = new y9a(new mn4(lp4Var2, (byte) 1), true);
                tp4Var.o.setWillNotDraw(false);
                tp4Var.o.setAlpha(0.0f);
                View view = new View(activity2);
                view.setBackgroundColor(1275068416);
                tp4Var.o.addView(view, n6f.c(-1.0f, -1));
                int M2 = bm.M(8.0f);
                ImageView imageView2 = new ImageView(activity2);
                imageView2.setImageResource(2131232577);
                int i4 = p0c.Qg;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                r1c.s(imageView2, i4, null, mode);
                int i5 = p0c.c6;
                xe3Var = xe3Var2;
                tx9 d0 = p0c.d0(p0c.v0(null, i5, false), 1, -1);
                n1c M3 = r1c.M(i5);
                imageView2.setBackground(d0);
                r1c.j(imageView2, d0, null, M3, null);
                imageView2.setPadding(M2, M2, M2, M2);
                imageView2.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        tp4 tp4Var2 = tp4Var;
                        switch (b2) {
                            case 0:
                                tp4Var2.a.c(true, true);
                                return;
                            case 1:
                                zo8 zo8Var2 = tp4Var2.a;
                                if (zo8Var2.c == 1) {
                                    xe3 xe3Var3 = zo8Var2.b;
                                    zm8 zm8Var = new zm8(zo8Var2, (byte) 9);
                                    if (xe3Var3.b && (launchActivity = (LaunchActivity) xe3Var3.f) != null && !bm.J1(launchActivity)) {
                                        zm8Var.run();
                                        return;
                                    }
                                    ((ArrayList) xe3Var3.d).add(zm8Var);
                                    if (((LaunchActivity) xe3Var3.f) != null && !xe3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) xe3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            zf4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                tp4Var2.r();
                                return;
                        }
                    }
                });
                tp4Var.o.addView(imageView2, n6f.d(38, 38.0f, 5, 0.0f, 4.0f, 4.0f, 0.0f));
                ImageView imageView3 = new ImageView(activity2);
                imageView3.setImageResource(2131232578);
                r1c.s(imageView3, i4, null, mode);
                tx9 d02 = p0c.d0(p0c.v0(null, i5, false), 1, -1);
                n1c M4 = r1c.M(i5);
                imageView3.setBackground(d02);
                r1c.j(imageView3, d02, null, M4, null);
                imageView3.setPadding(M2, M2, M2, M2);
                imageView3.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        tp4 tp4Var2 = tp4Var;
                        switch (b2) {
                            case 0:
                                tp4Var2.a.c(true, true);
                                return;
                            case 1:
                                zo8 zo8Var2 = tp4Var2.a;
                                if (zo8Var2.c == 1) {
                                    xe3 xe3Var3 = zo8Var2.b;
                                    zm8 zm8Var = new zm8(zo8Var2, (byte) 9);
                                    if (xe3Var3.b && (launchActivity = (LaunchActivity) xe3Var3.f) != null && !bm.J1(launchActivity)) {
                                        zm8Var.run();
                                        return;
                                    }
                                    ((ArrayList) xe3Var3.d).add(zm8Var);
                                    if (((LaunchActivity) xe3Var3.f) != null && !xe3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) xe3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            zf4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                tp4Var2.r();
                                return;
                        }
                    }
                });
                tp4Var.o.addView(imageView3, n6f.d(38, 38.0f, 5, 0.0f, 4.0f, 48.0f, 0.0f));
                ImageView imageView4 = new ImageView(activity2);
                tp4Var.p = imageView4;
                r1c.s(imageView4, i4, null, mode);
                r1c.R(tp4Var.p, p0c.d0(p0c.v0(null, i5, false), 1, -1), null, r1c.M(i5), null);
                tp4Var.p.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        tp4 tp4Var2 = tp4Var;
                        switch (b2) {
                            case 0:
                                tp4Var2.a.c(true, true);
                                return;
                            case 1:
                                zo8 zo8Var2 = tp4Var2.a;
                                if (zo8Var2.c == 1) {
                                    xe3 xe3Var3 = zo8Var2.b;
                                    zm8 zm8Var = new zm8(zo8Var2, (byte) 9);
                                    if (xe3Var3.b && (launchActivity = (LaunchActivity) xe3Var3.f) != null && !bm.J1(launchActivity)) {
                                        zm8Var.run();
                                        return;
                                    }
                                    ((ArrayList) xe3Var3.d).add(zm8Var);
                                    if (((LaunchActivity) xe3Var3.f) != null && !xe3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) xe3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            zf4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                tp4Var2.r();
                                return;
                        }
                    }
                });
                ImageView imageView5 = tp4Var.p;
                if (wo8Var.x0()) {
                    i = 0;
                } else {
                    i = 8;
                }
                imageView5.setVisibility(i);
                tp4Var.o.addView(tp4Var.p, n6f.e(38, 38, 17));
                es1 es1Var = new es1(tp4Var, activity2);
                tp4Var.q = es1Var;
                if (wo8Var.x0()) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                es1Var.setVisibility(i2);
                f3 = -1.0f;
                i3 = -1;
                tp4Var.o.addView(tp4Var.q, n6f.c(-1.0f, -1));
                tp4Var.k.addView(tp4Var.o, n6f.c(-1.0f, -1));
            }
            View O = wo8Var.O();
            tp4Var.m = O;
            if (O != null) {
                bm.F2(O);
                tp4Var.k.addView(tp4Var.m, 0, n6f.c(f3, i3));
            } else {
                ap8 ap8Var = new ap8(activity2);
                tp4Var.l = ap8Var;
                if (z2) {
                    ap8Var.setScaleX(1.0166667f);
                    tp4Var.l.setScaleY(1.0166667f);
                }
                tp4Var.k.addView(tp4Var.l, 0, n6f.c(-1.0f, -1));
            }
            if (bitmap != null && tp4Var.l != null) {
                tp4Var.n.setImageBitmap(bitmap);
                tp4Var.n.setVisibility(0);
                tp4Var.l.setFirstFrameCallback(new jp4(tp4Var, (byte) 3));
            }
            tp4Var.a();
            if (z) {
                tp4Var.j.setAlpha(0.0f);
                tp4Var.j.setScaleX(0.1f);
                tp4Var.j.setScaleY(0.1f);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(250L);
                animatorSet.setInterpolator(a73.f);
                b = 1;
                animatorSet.playTogether(ObjectAnimator.ofFloat(tp4Var.j, View.ALPHA, 1.0f), ObjectAnimator.ofFloat(tp4Var.j, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(tp4Var.j, View.SCALE_Y, 1.0f));
                animatorSet.start();
            } else {
                b = 1;
            }
            tp4Var.l();
            ap8 ap8Var2 = tp4Var.l;
            this.c = b;
            xe3Var.d();
            return ap8Var2;
        }
        hed.d(this.c, "startFloating in state ");
        return null;
    }
}
