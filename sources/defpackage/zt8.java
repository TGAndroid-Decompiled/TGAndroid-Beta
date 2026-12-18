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
public final class zt8 {
    public final wt8 a;
    public final vg3 b;
    public byte c = 0;
    public byte d = 0;
    public nt4 e;
    public boolean f;
    public boolean g;
    public boolean h;

    public zt8(vg3 vg3Var, wt8 wt8Var) {
        this.b = vg3Var;
        this.a = wt8Var;
    }

    public final void a(yvc yvcVar) {
        nt4 nt4Var;
        if (this.c == 1 && (nt4Var = this.e) != null) {
            this.e = null;
            this.c = (byte) 0;
            nt4Var.O = true;
            nt4Var.d();
            cm.g3(new hm4(nt4Var, yvcVar, (byte) 15), 100L);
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
        nt4 nt4Var = this.e;
        vg3 vg3Var = this.b;
        wt8 wt8Var = this.a;
        if (nt4Var != null) {
            this.e = null;
            if (z && b == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            Objects.requireNonNull(wt8Var);
            pr8 pr8Var = new pr8(wt8Var, (byte) 10);
            if (!nt4Var.O) {
                nt4Var.O = true;
                nt4Var.d();
                j7b j7bVar = nt4Var.H;
                if (j7bVar != null) {
                    j7bVar.d();
                    nt4Var.I.d();
                }
                if (z3 && nt4Var.i) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.setDuration(250L);
                    animatorSet.setInterpolator(i83.f);
                    animatorSet.playTogether(ObjectAnimator.ofFloat(nt4Var.k, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(nt4Var.k, View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(nt4Var.k, View.SCALE_Y, 0.1f));
                    animatorSet.addListener(new v5(nt4Var, pr8Var, (byte) 23));
                    animatorSet.start();
                } else {
                    nt4Var.f(pr8Var);
                }
            }
            vg3Var.g(this, b);
            return;
        }
        wt8Var.e0();
        vg3Var.g(this, b);
    }

    public final Bitmap d() {
        Bitmap bitmap;
        Bitmap.Config config;
        nt4 nt4Var = this.e;
        if (nt4Var != null) {
            try {
                ImageView imageView = nt4Var.o;
                if (imageView != null && imageView.getVisibility() == 0 && (nt4Var.o.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) nt4Var.o.getDrawable()).getBitmap()) != null && !bitmap.isRecycled()) {
                    if (bitmap.getConfig() != null) {
                        config = bitmap.getConfig();
                    } else {
                        config = Bitmap.Config.ARGB_8888;
                    }
                    return bitmap.copy(config, false);
                }
                au8 au8Var = nt4Var.m;
                if (au8Var != null && au8Var.isAvailable()) {
                    return nt4Var.m.getBitmap();
                }
                return null;
            } catch (Throwable th) {
                pj4.g(th, true);
                return null;
            }
        }
        return null;
    }

    public final void e() {
        nt4 nt4Var = this.e;
        if (nt4Var != null) {
            nt4Var.l();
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

    public final au8 i(Activity activity, Bitmap bitmap, boolean z) {
        float f;
        float f2;
        vg3 vg3Var;
        wt8 wt8Var;
        int i;
        int i2;
        float f3;
        int i3;
        byte b;
        float n;
        float e;
        if (this.c == 0) {
            vg3 vg3Var2 = this.b;
            ArrayList arrayList = (ArrayList) vg3Var2.c;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                zt8 zt8Var = (zt8) arrayList.get(size);
                if (zt8Var != this && zt8Var.g() && zt8Var.a.Q() == this.a.Q()) {
                    zt8Var.b();
                }
            }
            final nt4 nt4Var = new nt4(this, activity);
            this.e = nt4Var;
            RectF rectF = new RectF();
            wt8 wt8Var2 = nt4Var.b;
            boolean z2 = nt4Var.d;
            if (z2) {
                float M = cm.M(126.0f);
                SharedPreferences sharedPreferences = kt4.b(true).a;
                float f4 = sharedPreferences.getFloat("x", -1.0f);
                float f5 = sharedPreferences.getFloat("y", -1.0f);
                if (f4 != -1.0f) {
                    n = nt4.p(f4, M);
                } else {
                    n = (cm.q.x - M) - nt4.n();
                }
                if (f5 != -1.0f) {
                    e = nt4.e(f5, M);
                } else {
                    e = nt4.e(nt4.n() + a.getCurrentActionBarHeight(), M);
                }
                float f6 = e + cm.m;
                rectF.set(n, f6, n + M, M + f6);
                nt4Var.E = 1.0f;
                nt4Var.D = 1.0f;
            } else {
                nt4.k(rectF, wt8Var2.V(), wt8Var2.i0());
                nt4Var.D = kt4.b(z2).a.getFloat("scale_factor", 1.0f);
                Point point = cm.q;
                nt4Var.E = (Math.min(point.x, point.y) - (nt4.n() * 2.0f)) / nt4Var.i();
            }
            nt4Var.B = (int) rectF.width();
            nt4Var.C = (int) rectF.height();
            nt4Var.F = rectF.left;
            nt4Var.G = rectF.top - cm.m;
            int V = wt8Var2.V();
            int i0 = wt8Var2.i0();
            if (V > 0 && i0 > 0) {
                f = i0 / V;
            } else {
                f = 0.5625f;
            }
            if (f < 1.0f) {
                f2 = 0.6f;
            } else {
                f2 = 0.45f;
            }
            iyc iycVar = nt4Var.J;
            iycVar.q = f2;
            iycVar.a();
            j7b j7bVar = new j7b(nt4Var, nt4.X);
            k7b k7bVar = new k7b();
            k7bVar.a(0.75f);
            k7bVar.b(650.0f);
            j7bVar.m = k7bVar;
            j7bVar.a(new dy3() {
                @Override
                public final void a(j7b j7bVar2, boolean z3, float f7, float f8) {
                    byte b2 = r2;
                    nt4 nt4Var2 = nt4Var;
                    switch (b2) {
                        case 0:
                            kt4.b(nt4Var2.d).a.edit().putFloat("x", f7).apply();
                            nt4Var2.a.b.d();
                            return;
                        default:
                            kt4.b(nt4Var2.d).a.edit().putFloat("y", f7).apply();
                            nt4Var2.a.b.d();
                            return;
                    }
                }
            });
            nt4Var.H = j7bVar;
            j7b j7bVar2 = new j7b(nt4Var, nt4.Y);
            k7b k7bVar2 = new k7b();
            k7bVar2.a(0.75f);
            k7bVar2.b(650.0f);
            j7bVar2.m = k7bVar2;
            j7bVar2.a(new dy3() {
                @Override
                public final void a(j7b j7bVar22, boolean z3, float f7, float f8) {
                    byte b2 = r2;
                    nt4 nt4Var2 = nt4Var;
                    switch (b2) {
                        case 0:
                            kt4.b(nt4Var2.d).a.edit().putFloat("x", f7).apply();
                            nt4Var2.a.b.d();
                            return;
                        default:
                            kt4.b(nt4Var2.d).a.edit().putFloat("y", f7).apply();
                            nt4Var2.a.b.d();
                            return;
                    }
                }
            });
            nt4Var.I = j7bVar2;
            Activity activity2 = nt4Var.c;
            int scaledTouchSlop = ViewConfiguration.get(activity2).getScaledTouchSlop();
            ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(activity2, new k73(nt4Var, (byte) 1));
            nt4Var.t = scaleGestureDetector;
            scaleGestureDetector.setQuickScaleEnabled(false);
            nt4Var.t.setStylusScaleEnabled(false);
            nt4Var.u = new kn4(activity2, new jt4(nt4Var, scaledTouchSlop));
            nt4Var.l = new ft4(nt4Var, activity2, (byte) 1);
            mt4 mt4Var = new mt4(nt4Var, activity2);
            nt4Var.k = mt4Var;
            mt4Var.addView(nt4Var.l, zdf.c(-1.0f, -1));
            ft4 ft4Var = nt4Var.l;
            if (z2) {
                ft4Var.setOutlineProvider(t2d.a);
            } else {
                tj tjVar = t2d.a;
                ft4Var.setOutlineProvider(new r2d(0, cm.M(10.0f)));
                m7c.h(j6c.Pg, null, nt4Var.l);
            }
            ft4 ft4Var2 = nt4Var.l;
            boolean z3 = nt4Var.e;
            ft4Var2.setClipToOutline(!z3);
            ImageView imageView = new ImageView(activity2);
            nt4Var.o = imageView;
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            nt4Var.o.setVisibility(8);
            nt4Var.l.addView(nt4Var.o, zdf.c(-1.0f, -1));
            if (z2) {
                lt4 lt4Var = new lt4(nt4Var, activity2);
                nt4Var.s = lt4Var;
                nt4Var.l.addView(lt4Var, zdf.c(-1.0f, -1));
                vg3Var = vg3Var2;
                f3 = -1.0f;
                wt8Var = wt8Var2;
                i3 = -1;
            } else {
                iycVar.n = new ah3(nt4Var);
                nt4Var.p = new ft4(nt4Var, activity2, (byte) 0);
                ft4 ft4Var3 = nt4Var.p;
                Objects.requireNonNull(ft4Var3);
                nt4Var.K = new vfa(new cp4(ft4Var3, (byte) 3), true);
                nt4Var.p.setWillNotDraw(false);
                nt4Var.p.setAlpha(0.0f);
                View view = new View(activity2);
                view.setBackgroundColor(1275068416);
                nt4Var.p.addView(view, zdf.c(-1.0f, -1));
                int M2 = cm.M(8.0f);
                ImageView imageView2 = new ImageView(activity2);
                imageView2.setImageResource(2131232577);
                int i4 = j6c.Qg;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                m7c.s(imageView2, i4, null, mode);
                vg3Var = vg3Var2;
                int i5 = j6c.c6;
                wt8Var = wt8Var2;
                w2a c0 = j6c.c0(j6c.v0(null, i5, false), 1, -1);
                i7c M3 = m7c.M(i5);
                imageView2.setBackground(c0);
                m7c.j(imageView2, c0, null, M3, null);
                imageView2.setPadding(M2, M2, M2, M2);
                imageView2.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        nt4 nt4Var2 = nt4Var;
                        switch (b2) {
                            case 0:
                                nt4Var2.a.c(true, true);
                                return;
                            case 1:
                                zt8 zt8Var2 = nt4Var2.a;
                                if (zt8Var2.c == 1) {
                                    vg3 vg3Var3 = zt8Var2.b;
                                    pr8 pr8Var = new pr8(zt8Var2, (byte) 11);
                                    if (vg3Var3.b && (launchActivity = (LaunchActivity) vg3Var3.f) != null && !cm.I1(launchActivity)) {
                                        pr8Var.run();
                                        return;
                                    }
                                    ((ArrayList) vg3Var3.d).add(pr8Var);
                                    if (((LaunchActivity) vg3Var3.f) != null && !vg3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) vg3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            pj4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                nt4Var2.r();
                                return;
                        }
                    }
                });
                nt4Var.p.addView(imageView2, zdf.d(38, 38.0f, 5, 0.0f, 4.0f, 4.0f, 0.0f));
                ImageView imageView3 = new ImageView(activity2);
                imageView3.setImageResource(2131232578);
                m7c.s(imageView3, i4, null, mode);
                w2a c02 = j6c.c0(j6c.v0(null, i5, false), 1, -1);
                i7c M4 = m7c.M(i5);
                imageView3.setBackground(c02);
                m7c.j(imageView3, c02, null, M4, null);
                imageView3.setPadding(M2, M2, M2, M2);
                imageView3.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        nt4 nt4Var2 = nt4Var;
                        switch (b2) {
                            case 0:
                                nt4Var2.a.c(true, true);
                                return;
                            case 1:
                                zt8 zt8Var2 = nt4Var2.a;
                                if (zt8Var2.c == 1) {
                                    vg3 vg3Var3 = zt8Var2.b;
                                    pr8 pr8Var = new pr8(zt8Var2, (byte) 11);
                                    if (vg3Var3.b && (launchActivity = (LaunchActivity) vg3Var3.f) != null && !cm.I1(launchActivity)) {
                                        pr8Var.run();
                                        return;
                                    }
                                    ((ArrayList) vg3Var3.d).add(pr8Var);
                                    if (((LaunchActivity) vg3Var3.f) != null && !vg3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) vg3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            pj4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                nt4Var2.r();
                                return;
                        }
                    }
                });
                nt4Var.p.addView(imageView3, zdf.d(38, 38.0f, 5, 0.0f, 4.0f, 48.0f, 0.0f));
                ImageView imageView4 = new ImageView(activity2);
                nt4Var.q = imageView4;
                m7c.s(imageView4, i4, null, mode);
                m7c.R(nt4Var.q, j6c.c0(j6c.v0(null, i5, false), 1, -1), null, m7c.M(i5), null);
                nt4Var.q.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        nt4 nt4Var2 = nt4Var;
                        switch (b2) {
                            case 0:
                                nt4Var2.a.c(true, true);
                                return;
                            case 1:
                                zt8 zt8Var2 = nt4Var2.a;
                                if (zt8Var2.c == 1) {
                                    vg3 vg3Var3 = zt8Var2.b;
                                    pr8 pr8Var = new pr8(zt8Var2, (byte) 11);
                                    if (vg3Var3.b && (launchActivity = (LaunchActivity) vg3Var3.f) != null && !cm.I1(launchActivity)) {
                                        pr8Var.run();
                                        return;
                                    }
                                    ((ArrayList) vg3Var3.d).add(pr8Var);
                                    if (((LaunchActivity) vg3Var3.f) != null && !vg3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) vg3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            pj4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                nt4Var2.r();
                                return;
                        }
                    }
                });
                ImageView imageView5 = nt4Var.q;
                if (wt8Var.y0()) {
                    i = 0;
                } else {
                    i = 8;
                }
                imageView5.setVisibility(i);
                nt4Var.p.addView(nt4Var.q, zdf.e(38, 38, 17));
                dt1 dt1Var = new dt1(nt4Var, activity2);
                nt4Var.r = dt1Var;
                if (wt8Var.y0()) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                dt1Var.setVisibility(i2);
                f3 = -1.0f;
                i3 = -1;
                nt4Var.p.addView(nt4Var.r, zdf.c(-1.0f, -1));
                nt4Var.l.addView(nt4Var.p, zdf.c(-1.0f, -1));
            }
            View L = wt8Var.L();
            nt4Var.n = L;
            if (L != null) {
                cm.E2(L);
                nt4Var.l.addView(nt4Var.n, 0, zdf.c(f3, i3));
            } else {
                au8 au8Var = new au8(activity2);
                nt4Var.m = au8Var;
                if (z2 && !z3) {
                    au8Var.setScaleX(1.0166667f);
                    nt4Var.m.setScaleY(1.0166667f);
                }
                nt4Var.l.addView(nt4Var.m, 0, zdf.c(-1.0f, -1));
            }
            if (bitmap != null && nt4Var.m != null) {
                nt4Var.o.setImageBitmap(bitmap);
                nt4Var.o.setVisibility(0);
                nt4Var.m.setFirstFrameCallback(new dt4(nt4Var, (byte) 3));
            }
            nt4Var.a();
            if (z) {
                nt4Var.k.setAlpha(0.0f);
                nt4Var.k.setScaleX(0.1f);
                nt4Var.k.setScaleY(0.1f);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(250L);
                animatorSet.setInterpolator(i83.f);
                b = 1;
                animatorSet.playTogether(ObjectAnimator.ofFloat(nt4Var.k, View.ALPHA, 1.0f), ObjectAnimator.ofFloat(nt4Var.k, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(nt4Var.k, View.SCALE_Y, 1.0f));
                animatorSet.start();
            } else {
                b = 1;
            }
            nt4Var.l();
            au8 au8Var2 = nt4Var.m;
            this.c = b;
            vg3Var.d();
            return au8Var2;
        }
        hpd.f(this.c, "startFloating in state ");
        return null;
    }
}
