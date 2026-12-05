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
public final class zk8 {
    public final wk8 a;
    public final ee3 b;
    public byte c = 0;
    public byte d = 0;
    public zo4 e;
    public boolean f;
    public boolean g;
    public boolean h;

    public zk8(ee3 ee3Var, wk8 wk8Var) {
        this.b = ee3Var;
        this.a = wk8Var;
    }

    public final void a(fkc fkcVar) {
        zo4 zo4Var;
        if (this.c == 1 && (zo4Var = this.e) != null) {
            this.e = null;
            this.c = (byte) 0;
            zo4Var.N = true;
            zo4Var.d();
            pl.f3(new vh4(zo4Var, fkcVar, (byte) 9), 100L);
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
        zo4 zo4Var = this.e;
        ee3 ee3Var = this.b;
        wk8 wk8Var = this.a;
        if (zo4Var != null) {
            this.e = null;
            if (z && b == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            Objects.requireNonNull(wk8Var);
            vj8 vj8Var = new vj8(wk8Var, (byte) 3);
            if (!zo4Var.N) {
                zo4Var.N = true;
                zo4Var.d();
                axa axaVar = zo4Var.G;
                if (axaVar != null) {
                    axaVar.d();
                    zo4Var.H.d();
                }
                if (z3 && zo4Var.h) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.setDuration(250L);
                    animatorSet.setInterpolator(j63.f);
                    animatorSet.playTogether(ObjectAnimator.ofFloat(zo4Var.j, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(zo4Var.j, View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(zo4Var.j, View.SCALE_Y, 0.1f));
                    animatorSet.addListener(new v5(zo4Var, vj8Var, (byte) 21));
                    animatorSet.start();
                } else {
                    zo4Var.f(vj8Var);
                }
            }
            ee3Var.g(this, b);
            return;
        }
        wk8Var.c0();
        ee3Var.g(this, b);
    }

    public final Bitmap d() {
        Bitmap bitmap;
        Bitmap.Config config;
        zo4 zo4Var = this.e;
        if (zo4Var != null) {
            try {
                ImageView imageView = zo4Var.n;
                if (imageView != null && imageView.getVisibility() == 0 && (zo4Var.n.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) zo4Var.n.getDrawable()).getBitmap()) != null && !bitmap.isRecycled()) {
                    if (bitmap.getConfig() != null) {
                        config = bitmap.getConfig();
                    } else {
                        config = Bitmap.Config.ARGB_8888;
                    }
                    return bitmap.copy(config, false);
                }
                al8 al8Var = zo4Var.l;
                if (al8Var != null && al8Var.isAvailable()) {
                    return zo4Var.l.getBitmap();
                }
                return null;
            } catch (Throwable th) {
                ef4.g(th, true);
                return null;
            }
        }
        return null;
    }

    public final void e() {
        zo4 zo4Var = this.e;
        if (zo4Var != null) {
            zo4Var.l();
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

    public final al8 i(Activity activity, Bitmap bitmap, boolean z) {
        float f;
        float f2;
        ee3 ee3Var;
        int i;
        int i2;
        float f3;
        int i3;
        byte b;
        float n;
        float e;
        if (this.c == 0) {
            ee3 ee3Var2 = this.b;
            ArrayList arrayList = (ArrayList) ee3Var2.c;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                zk8 zk8Var = (zk8) arrayList.get(size);
                if (zk8Var != this && zk8Var.g() && zk8Var.a.N() == this.a.N()) {
                    zk8Var.b();
                }
            }
            final zo4 zo4Var = new zo4(this, activity);
            this.e = zo4Var;
            RectF rectF = new RectF();
            wk8 wk8Var = zo4Var.b;
            boolean z2 = zo4Var.d;
            if (z2) {
                float M = pl.M(126.0f);
                SharedPreferences sharedPreferences = (SharedPreferences) ap3.z(true).a;
                float f4 = sharedPreferences.getFloat("x", -1.0f);
                float f5 = sharedPreferences.getFloat("y", -1.0f);
                if (f4 != -1.0f) {
                    n = zo4.p(f4, M);
                } else {
                    n = (pl.q.x - M) - zo4.n();
                }
                if (f5 != -1.0f) {
                    e = zo4.e(f5, M);
                } else {
                    e = zo4.e(zo4.n() + a.getCurrentActionBarHeight(), M);
                }
                float f6 = e + pl.m;
                rectF.set(n, f6, n + M, M + f6);
                zo4Var.D = 1.0f;
                zo4Var.C = 1.0f;
            } else {
                zo4.k(rectF, wk8Var.Q(), wk8Var.n0());
                zo4Var.C = ((SharedPreferences) ap3.z(z2).a).getFloat("scale_factor", 1.0f);
                Point point = pl.q;
                zo4Var.D = (Math.min(point.x, point.y) - (zo4.n() * 2.0f)) / zo4Var.i();
            }
            zo4Var.A = (int) rectF.width();
            zo4Var.B = (int) rectF.height();
            zo4Var.E = rectF.left;
            zo4Var.F = rectF.top - pl.m;
            int Q = wk8Var.Q();
            int n0 = wk8Var.n0();
            if (Q > 0 && n0 > 0) {
                f = n0 / Q;
            } else {
                f = 0.5625f;
            }
            if (f < 1.0f) {
                f2 = 0.6f;
            } else {
                f2 = 0.45f;
            }
            hmc hmcVar = zo4Var.I;
            hmcVar.q = f2;
            hmcVar.a();
            axa axaVar = new axa(zo4Var, zo4.W);
            bxa bxaVar = new bxa();
            bxaVar.a(0.75f);
            bxaVar.b(650.0f);
            axaVar.m = bxaVar;
            axaVar.a(new tu3() {
                @Override
                public final void a(axa axaVar2, boolean z3, float f7, float f8) {
                    byte b2 = r2;
                    zo4 zo4Var2 = zo4Var;
                    switch (b2) {
                        case 0:
                            ((SharedPreferences) ap3.z(zo4Var2.d).a).edit().putFloat("x", f7).apply();
                            zo4Var2.a.b.d();
                            return;
                        default:
                            ((SharedPreferences) ap3.z(zo4Var2.d).a).edit().putFloat("y", f7).apply();
                            zo4Var2.a.b.d();
                            return;
                    }
                }
            });
            zo4Var.G = axaVar;
            axa axaVar2 = new axa(zo4Var, zo4.X);
            bxa bxaVar2 = new bxa();
            bxaVar2.a(0.75f);
            bxaVar2.b(650.0f);
            axaVar2.m = bxaVar2;
            axaVar2.a(new tu3() {
                @Override
                public final void a(axa axaVar22, boolean z3, float f7, float f8) {
                    byte b2 = r2;
                    zo4 zo4Var2 = zo4Var;
                    switch (b2) {
                        case 0:
                            ((SharedPreferences) ap3.z(zo4Var2.d).a).edit().putFloat("x", f7).apply();
                            zo4Var2.a.b.d();
                            return;
                        default:
                            ((SharedPreferences) ap3.z(zo4Var2.d).a).edit().putFloat("y", f7).apply();
                            zo4Var2.a.b.d();
                            return;
                    }
                }
            });
            zo4Var.H = axaVar2;
            Activity activity2 = zo4Var.c;
            int scaledTouchSlop = ViewConfiguration.get(activity2).getScaledTouchSlop();
            ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(activity2, new l53(zo4Var, (byte) 1));
            zo4Var.s = scaleGestureDetector;
            scaleGestureDetector.setQuickScaleEnabled(false);
            zo4Var.s.setStylusScaleEnabled(false);
            zo4Var.t = new yi4(activity2, new vo4(zo4Var, scaledTouchSlop));
            zo4Var.k = new ro4(zo4Var, activity2, (byte) 1);
            yo4 yo4Var = new yo4(zo4Var, activity2);
            zo4Var.j = yo4Var;
            yo4Var.addView(zo4Var.k, j0f.c(-1.0f, -1));
            ro4 ro4Var = zo4Var.k;
            if (z2) {
                ro4Var.setOutlineProvider(ppc.a);
            } else {
                gj gjVar = ppc.a;
                ro4Var.setOutlineProvider(new npc(0, pl.M(10.0f)));
                jwb.h(lvb.Xg, null, zo4Var.k);
            }
            zo4Var.k.setClipToOutline(true);
            ImageView imageView = new ImageView(activity2);
            zo4Var.n = imageView;
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            zo4Var.n.setVisibility(8);
            zo4Var.k.addView(zo4Var.n, j0f.c(-1.0f, -1));
            if (z2) {
                wo4 wo4Var = new wo4(zo4Var, activity2);
                zo4Var.r = wo4Var;
                zo4Var.k.addView(wo4Var, j0f.c(-1.0f, -1));
                ee3Var = ee3Var2;
                f3 = -1.0f;
                i3 = -1;
            } else {
                hmcVar.n = new qj4(zo4Var, (byte) 1);
                zo4Var.o = new ro4(zo4Var, activity2, (byte) 0);
                ro4 ro4Var2 = zo4Var.o;
                Objects.requireNonNull(ro4Var2);
                zo4Var.J = new v5a(new qk4(ro4Var2, (byte) 3), true);
                zo4Var.o.setWillNotDraw(false);
                zo4Var.o.setAlpha(0.0f);
                View view = new View(activity2);
                view.setBackgroundColor(1275068416);
                zo4Var.o.addView(view, j0f.c(-1.0f, -1));
                int M2 = pl.M(8.0f);
                ImageView imageView2 = new ImageView(activity2);
                imageView2.setImageResource(2131232571);
                int i4 = lvb.Yg;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                jwb.s(imageView2, i4, null, mode);
                int i5 = lvb.i6;
                ee3Var = ee3Var2;
                fg0 f0 = lvb.f0(lvb.w0(null, i5, false), 1, -1);
                fwb M3 = jwb.M(i5);
                imageView2.setBackground(f0);
                jwb.j(imageView2, f0, null, M3, null);
                imageView2.setPadding(M2, M2, M2, M2);
                imageView2.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        zo4 zo4Var2 = zo4Var;
                        switch (b2) {
                            case 0:
                                zo4Var2.a.c(true, true);
                                return;
                            case 1:
                                zk8 zk8Var2 = zo4Var2.a;
                                if (zk8Var2.c == 1) {
                                    ee3 ee3Var3 = zk8Var2.b;
                                    vj8 vj8Var = new vj8(zk8Var2, (byte) 4);
                                    if (ee3Var3.b && (launchActivity = (LaunchActivity) ee3Var3.f) != null && !pl.H1(launchActivity)) {
                                        vj8Var.run();
                                        return;
                                    }
                                    ((ArrayList) ee3Var3.d).add(vj8Var);
                                    if (((LaunchActivity) ee3Var3.f) != null && !ee3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) ee3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            ef4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                zo4Var2.r();
                                return;
                        }
                    }
                });
                zo4Var.o.addView(imageView2, j0f.d(38, 38.0f, 5, 0.0f, 4.0f, 4.0f, 0.0f));
                ImageView imageView3 = new ImageView(activity2);
                imageView3.setImageResource(2131232572);
                jwb.s(imageView3, i4, null, mode);
                fg0 f02 = lvb.f0(lvb.w0(null, i5, false), 1, -1);
                fwb M4 = jwb.M(i5);
                imageView3.setBackground(f02);
                jwb.j(imageView3, f02, null, M4, null);
                imageView3.setPadding(M2, M2, M2, M2);
                imageView3.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        zo4 zo4Var2 = zo4Var;
                        switch (b2) {
                            case 0:
                                zo4Var2.a.c(true, true);
                                return;
                            case 1:
                                zk8 zk8Var2 = zo4Var2.a;
                                if (zk8Var2.c == 1) {
                                    ee3 ee3Var3 = zk8Var2.b;
                                    vj8 vj8Var = new vj8(zk8Var2, (byte) 4);
                                    if (ee3Var3.b && (launchActivity = (LaunchActivity) ee3Var3.f) != null && !pl.H1(launchActivity)) {
                                        vj8Var.run();
                                        return;
                                    }
                                    ((ArrayList) ee3Var3.d).add(vj8Var);
                                    if (((LaunchActivity) ee3Var3.f) != null && !ee3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) ee3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            ef4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                zo4Var2.r();
                                return;
                        }
                    }
                });
                zo4Var.o.addView(imageView3, j0f.d(38, 38.0f, 5, 0.0f, 4.0f, 48.0f, 0.0f));
                ImageView imageView4 = new ImageView(activity2);
                zo4Var.p = imageView4;
                jwb.s(imageView4, i4, null, mode);
                jwb.R(zo4Var.p, lvb.f0(lvb.w0(null, i5, false), 1, -1), null, jwb.M(i5), null);
                zo4Var.p.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        zo4 zo4Var2 = zo4Var;
                        switch (b2) {
                            case 0:
                                zo4Var2.a.c(true, true);
                                return;
                            case 1:
                                zk8 zk8Var2 = zo4Var2.a;
                                if (zk8Var2.c == 1) {
                                    ee3 ee3Var3 = zk8Var2.b;
                                    vj8 vj8Var = new vj8(zk8Var2, (byte) 4);
                                    if (ee3Var3.b && (launchActivity = (LaunchActivity) ee3Var3.f) != null && !pl.H1(launchActivity)) {
                                        vj8Var.run();
                                        return;
                                    }
                                    ((ArrayList) ee3Var3.d).add(vj8Var);
                                    if (((LaunchActivity) ee3Var3.f) != null && !ee3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) ee3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            ef4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                zo4Var2.r();
                                return;
                        }
                    }
                });
                ImageView imageView5 = zo4Var.p;
                if (wk8Var.B0()) {
                    i = 0;
                } else {
                    i = 8;
                }
                imageView5.setVisibility(i);
                zo4Var.o.addView(zo4Var.p, j0f.e(38, 38, 17));
                xo4 xo4Var = new xo4(zo4Var, activity2);
                zo4Var.q = xo4Var;
                if (wk8Var.B0()) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                xo4Var.setVisibility(i2);
                f3 = -1.0f;
                i3 = -1;
                zo4Var.o.addView(zo4Var.q, j0f.c(-1.0f, -1));
                zo4Var.k.addView(zo4Var.o, j0f.c(-1.0f, -1));
            }
            View K = wk8Var.K();
            zo4Var.m = K;
            if (K != null) {
                pl.D2(K);
                zo4Var.k.addView(zo4Var.m, 0, j0f.c(f3, i3));
            } else {
                al8 al8Var = new al8(activity2);
                zo4Var.l = al8Var;
                if (z2) {
                    al8Var.setScaleX(1.0166667f);
                    zo4Var.l.setScaleY(1.0166667f);
                }
                zo4Var.k.addView(zo4Var.l, 0, j0f.c(-1.0f, -1));
            }
            if (bitmap != null && zo4Var.l != null) {
                zo4Var.n.setImageBitmap(bitmap);
                zo4Var.n.setVisibility(0);
                zo4Var.l.setFirstFrameCallback(new po4(zo4Var, (byte) 3));
            }
            zo4Var.a();
            if (z) {
                zo4Var.j.setAlpha(0.0f);
                zo4Var.j.setScaleX(0.1f);
                zo4Var.j.setScaleY(0.1f);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(250L);
                animatorSet.setInterpolator(j63.f);
                b = 1;
                animatorSet.playTogether(ObjectAnimator.ofFloat(zo4Var.j, View.ALPHA, 1.0f), ObjectAnimator.ofFloat(zo4Var.j, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(zo4Var.j, View.SCALE_Y, 1.0f));
                animatorSet.start();
            } else {
                b = 1;
            }
            zo4Var.l();
            al8 al8Var2 = zo4Var.l;
            this.c = b;
            ee3Var.d();
            return al8Var2;
        }
        b8d.g(this.c, "startFloating in state ");
        return null;
    }
}
