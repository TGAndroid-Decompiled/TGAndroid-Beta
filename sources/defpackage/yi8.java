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
public final class yi8 {
    public final ui8 a;
    public final ld3 b;
    public byte c = 0;
    public byte d = 0;
    public wn4 e;
    public boolean f;
    public boolean g;
    public boolean h;

    public yi8(ld3 ld3Var, ui8 ui8Var) {
        this.b = ld3Var;
        this.a = ui8Var;
    }

    public final void a(phc phcVar) {
        wn4 wn4Var;
        if (this.c == 1 && (wn4Var = this.e) != null) {
            this.e = null;
            this.c = (byte) 0;
            wn4Var.N = true;
            wn4Var.d();
            gl.e3(new nh4(wn4Var, phcVar, (byte) 7), 100L);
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
        wn4 wn4Var = this.e;
        ld3 ld3Var = this.b;
        ui8 ui8Var = this.a;
        if (wn4Var != null) {
            this.e = null;
            if (z && b == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            Objects.requireNonNull(ui8Var);
            b58 b58Var = new b58(ui8Var, (byte) 29);
            if (!wn4Var.N) {
                wn4Var.N = true;
                wn4Var.d();
                qua quaVar = wn4Var.G;
                if (quaVar != null) {
                    quaVar.d();
                    wn4Var.H.d();
                }
                if (z3 && wn4Var.h) {
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.setDuration(250L);
                    animatorSet.setInterpolator(q53.f);
                    animatorSet.playTogether(ObjectAnimator.ofFloat(wn4Var.j, View.ALPHA, 0.0f), ObjectAnimator.ofFloat(wn4Var.j, View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(wn4Var.j, View.SCALE_Y, 0.1f));
                    animatorSet.addListener(new v5(wn4Var, b58Var, (byte) 21));
                    animatorSet.start();
                } else {
                    wn4Var.f(b58Var);
                }
            }
            ld3Var.g(this, b);
            return;
        }
        ui8Var.d0();
        ld3Var.g(this, b);
    }

    public final Bitmap d() {
        Bitmap bitmap;
        Bitmap.Config config;
        wn4 wn4Var = this.e;
        if (wn4Var != null) {
            try {
                ImageView imageView = wn4Var.n;
                if (imageView != null && imageView.getVisibility() == 0 && (wn4Var.n.getDrawable() instanceof BitmapDrawable) && (bitmap = ((BitmapDrawable) wn4Var.n.getDrawable()).getBitmap()) != null && !bitmap.isRecycled()) {
                    if (bitmap.getConfig() != null) {
                        config = bitmap.getConfig();
                    } else {
                        config = Bitmap.Config.ARGB_8888;
                    }
                    return bitmap.copy(config, false);
                }
                zi8 zi8Var = wn4Var.l;
                if (zi8Var != null && zi8Var.isAvailable()) {
                    return wn4Var.l.getBitmap();
                }
                return null;
            } catch (Throwable th) {
                zd4.g(th, true);
                return null;
            }
        }
        return null;
    }

    public final void e() {
        wn4 wn4Var = this.e;
        if (wn4Var != null) {
            wn4Var.l();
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

    public final zi8 i(Activity activity, Bitmap bitmap, boolean z) {
        float f;
        float f2;
        ld3 ld3Var;
        int i;
        int i2;
        float f3;
        int i3;
        byte b;
        float n;
        float e;
        if (this.c == 0) {
            ld3 ld3Var2 = this.b;
            ArrayList arrayList = (ArrayList) ld3Var2.c;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                yi8 yi8Var = (yi8) arrayList.get(size);
                if (yi8Var != this && yi8Var.g() && yi8Var.a.O() == this.a.O()) {
                    yi8Var.b();
                }
            }
            final wn4 wn4Var = new wn4(this, activity);
            this.e = wn4Var;
            RectF rectF = new RectF();
            ui8 ui8Var = wn4Var.b;
            boolean z2 = wn4Var.d;
            if (z2) {
                float M = gl.M(126.0f);
                SharedPreferences sharedPreferences = sn4.b(true).a;
                float f4 = sharedPreferences.getFloat("x", -1.0f);
                float f5 = sharedPreferences.getFloat("y", -1.0f);
                if (f4 != -1.0f) {
                    n = wn4.p(f4, M);
                } else {
                    n = (gl.q.x - M) - wn4.n();
                }
                if (f5 != -1.0f) {
                    e = wn4.e(f5, M);
                } else {
                    e = wn4.e(wn4.n() + a.getCurrentActionBarHeight(), M);
                }
                float f6 = e + gl.m;
                rectF.set(n, f6, n + M, M + f6);
                wn4Var.D = 1.0f;
                wn4Var.C = 1.0f;
            } else {
                wn4.k(rectF, ui8Var.R(), ui8Var.n0());
                wn4Var.C = sn4.b(z2).a.getFloat("scale_factor", 1.0f);
                Point point = gl.q;
                wn4Var.D = (Math.min(point.x, point.y) - (wn4.n() * 2.0f)) / wn4Var.i();
            }
            wn4Var.A = (int) rectF.width();
            wn4Var.B = (int) rectF.height();
            wn4Var.E = rectF.left;
            wn4Var.F = rectF.top - gl.m;
            int R = ui8Var.R();
            int n0 = ui8Var.n0();
            if (R > 0 && n0 > 0) {
                f = n0 / R;
            } else {
                f = 0.5625f;
            }
            if (f < 1.0f) {
                f2 = 0.6f;
            } else {
                f2 = 0.45f;
            }
            sjc sjcVar = wn4Var.I;
            sjcVar.q = f2;
            sjcVar.a();
            qua quaVar = new qua(wn4Var, wn4.W);
            rua ruaVar = new rua();
            ruaVar.a(0.75f);
            ruaVar.b(650.0f);
            quaVar.m = ruaVar;
            quaVar.a(new xt3() {
                @Override
                public final void a(qua quaVar2, boolean z3, float f7, float f8) {
                    byte b2 = r2;
                    wn4 wn4Var2 = wn4Var;
                    switch (b2) {
                        case 0:
                            sn4.b(wn4Var2.d).a.edit().putFloat("x", f7).apply();
                            wn4Var2.a.b.d();
                            return;
                        default:
                            sn4.b(wn4Var2.d).a.edit().putFloat("y", f7).apply();
                            wn4Var2.a.b.d();
                            return;
                    }
                }
            });
            wn4Var.G = quaVar;
            qua quaVar2 = new qua(wn4Var, wn4.X);
            rua ruaVar2 = new rua();
            ruaVar2.a(0.75f);
            ruaVar2.b(650.0f);
            quaVar2.m = ruaVar2;
            quaVar2.a(new xt3() {
                @Override
                public final void a(qua quaVar22, boolean z3, float f7, float f8) {
                    byte b2 = r2;
                    wn4 wn4Var2 = wn4Var;
                    switch (b2) {
                        case 0:
                            sn4.b(wn4Var2.d).a.edit().putFloat("x", f7).apply();
                            wn4Var2.a.b.d();
                            return;
                        default:
                            sn4.b(wn4Var2.d).a.edit().putFloat("y", f7).apply();
                            wn4Var2.a.b.d();
                            return;
                    }
                }
            });
            wn4Var.H = quaVar2;
            Activity activity2 = wn4Var.c;
            int scaledTouchSlop = ViewConfiguration.get(activity2).getScaledTouchSlop();
            ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(activity2, new s43(wn4Var, (byte) 1));
            wn4Var.s = scaleGestureDetector;
            scaleGestureDetector.setQuickScaleEnabled(false);
            wn4Var.s.setStylusScaleEnabled(false);
            wn4Var.t = new th4(activity2, new rn4(wn4Var, scaledTouchSlop));
            wn4Var.k = new nn4(wn4Var, activity2, (byte) 1);
            vn4 vn4Var = new vn4(wn4Var, activity2);
            wn4Var.j = vn4Var;
            vn4Var.addView(wn4Var.k, rxe.c(-1.0f, -1));
            nn4 nn4Var = wn4Var.k;
            if (z2) {
                nn4Var.setOutlineProvider(ymc.a);
            } else {
                xi xiVar = ymc.a;
                nn4Var.setOutlineProvider(new wmc(0, gl.M(10.0f)));
                xtb.h(zsb.Xg, null, wn4Var.k);
            }
            wn4Var.k.setClipToOutline(true);
            ImageView imageView = new ImageView(activity2);
            wn4Var.n = imageView;
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            wn4Var.n.setVisibility(8);
            wn4Var.k.addView(wn4Var.n, rxe.c(-1.0f, -1));
            if (z2) {
                tn4 tn4Var = new tn4(wn4Var, activity2);
                wn4Var.r = tn4Var;
                wn4Var.k.addView(tn4Var, rxe.c(-1.0f, -1));
                ld3Var = ld3Var2;
                f3 = -1.0f;
                i3 = -1;
            } else {
                sjcVar.n = new li4(wn4Var, (byte) 1);
                wn4Var.o = new nn4(wn4Var, activity2, (byte) 0);
                nn4 nn4Var2 = wn4Var.o;
                Objects.requireNonNull(nn4Var2);
                wn4Var.J = new t3a(new lj4(nn4Var2, (byte) 3), true);
                wn4Var.o.setWillNotDraw(false);
                wn4Var.o.setAlpha(0.0f);
                View view = new View(activity2);
                view.setBackgroundColor(1275068416);
                wn4Var.o.addView(view, rxe.c(-1.0f, -1));
                int M2 = gl.M(8.0f);
                ImageView imageView2 = new ImageView(activity2);
                imageView2.setImageResource(2131232566);
                int i4 = zsb.Yg;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                xtb.s(imageView2, i4, null, mode);
                int i5 = zsb.i6;
                ld3Var = ld3Var2;
                rf0 f0 = zsb.f0(zsb.w0(null, i5, false), 1, -1);
                ttb M3 = xtb.M(i5);
                imageView2.setBackground(f0);
                xtb.j(imageView2, f0, null, M3, null);
                imageView2.setPadding(M2, M2, M2, M2);
                imageView2.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        wn4 wn4Var2 = wn4Var;
                        switch (b2) {
                            case 0:
                                wn4Var2.a.c(true, true);
                                return;
                            case 1:
                                yi8 yi8Var2 = wn4Var2.a;
                                if (yi8Var2.c == 1) {
                                    ld3 ld3Var3 = yi8Var2.b;
                                    xi8 xi8Var = new xi8(yi8Var2, (byte) 0);
                                    if (ld3Var3.b && (launchActivity = (LaunchActivity) ld3Var3.f) != null && !gl.G1(launchActivity)) {
                                        xi8Var.run();
                                        return;
                                    }
                                    ((ArrayList) ld3Var3.d).add(xi8Var);
                                    if (((LaunchActivity) ld3Var3.f) != null && !ld3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) ld3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            zd4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                wn4Var2.r();
                                return;
                        }
                    }
                });
                wn4Var.o.addView(imageView2, rxe.d(38, 38.0f, 5, 0.0f, 4.0f, 4.0f, 0.0f));
                ImageView imageView3 = new ImageView(activity2);
                imageView3.setImageResource(2131232567);
                xtb.s(imageView3, i4, null, mode);
                rf0 f02 = zsb.f0(zsb.w0(null, i5, false), 1, -1);
                ttb M4 = xtb.M(i5);
                imageView3.setBackground(f02);
                xtb.j(imageView3, f02, null, M4, null);
                imageView3.setPadding(M2, M2, M2, M2);
                imageView3.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        wn4 wn4Var2 = wn4Var;
                        switch (b2) {
                            case 0:
                                wn4Var2.a.c(true, true);
                                return;
                            case 1:
                                yi8 yi8Var2 = wn4Var2.a;
                                if (yi8Var2.c == 1) {
                                    ld3 ld3Var3 = yi8Var2.b;
                                    xi8 xi8Var = new xi8(yi8Var2, (byte) 0);
                                    if (ld3Var3.b && (launchActivity = (LaunchActivity) ld3Var3.f) != null && !gl.G1(launchActivity)) {
                                        xi8Var.run();
                                        return;
                                    }
                                    ((ArrayList) ld3Var3.d).add(xi8Var);
                                    if (((LaunchActivity) ld3Var3.f) != null && !ld3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) ld3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            zd4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                wn4Var2.r();
                                return;
                        }
                    }
                });
                wn4Var.o.addView(imageView3, rxe.d(38, 38.0f, 5, 0.0f, 4.0f, 48.0f, 0.0f));
                ImageView imageView4 = new ImageView(activity2);
                wn4Var.p = imageView4;
                xtb.s(imageView4, i4, null, mode);
                xtb.R(wn4Var.p, zsb.f0(zsb.w0(null, i5, false), 1, -1), null, xtb.M(i5), null);
                wn4Var.p.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public final void onClick(View view2) {
                        LaunchActivity launchActivity;
                        byte b2 = r2;
                        wn4 wn4Var2 = wn4Var;
                        switch (b2) {
                            case 0:
                                wn4Var2.a.c(true, true);
                                return;
                            case 1:
                                yi8 yi8Var2 = wn4Var2.a;
                                if (yi8Var2.c == 1) {
                                    ld3 ld3Var3 = yi8Var2.b;
                                    xi8 xi8Var = new xi8(yi8Var2, (byte) 0);
                                    if (ld3Var3.b && (launchActivity = (LaunchActivity) ld3Var3.f) != null && !gl.G1(launchActivity)) {
                                        xi8Var.run();
                                        return;
                                    }
                                    ((ArrayList) ld3Var3.d).add(xi8Var);
                                    if (((LaunchActivity) ld3Var3.f) != null && !ld3Var3.a) {
                                        try {
                                            Intent intent = new Intent(org.telegram.messenger.a.b, ((LaunchActivity) ld3Var3.f).getClass());
                                            intent.addFlags(268435456);
                                            org.telegram.messenger.a.b.startActivity(intent);
                                            return;
                                        } catch (Exception e2) {
                                            zd4.g(e2, true);
                                            return;
                                        }
                                    }
                                    return;
                                }
                                return;
                            default:
                                wn4Var2.r();
                                return;
                        }
                    }
                });
                ImageView imageView5 = wn4Var.p;
                if (ui8Var.B0()) {
                    i = 0;
                } else {
                    i = 8;
                }
                imageView5.setVisibility(i);
                wn4Var.o.addView(wn4Var.p, rxe.e(38, 38, 17));
                un4 un4Var = new un4(wn4Var, activity2);
                wn4Var.q = un4Var;
                if (ui8Var.B0()) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                un4Var.setVisibility(i2);
                f3 = -1.0f;
                i3 = -1;
                wn4Var.o.addView(wn4Var.q, rxe.c(-1.0f, -1));
                wn4Var.k.addView(wn4Var.o, rxe.c(-1.0f, -1));
            }
            View L = ui8Var.L();
            wn4Var.m = L;
            if (L != null) {
                gl.C2(L);
                wn4Var.k.addView(wn4Var.m, 0, rxe.c(f3, i3));
            } else {
                zi8 zi8Var = new zi8(activity2);
                wn4Var.l = zi8Var;
                if (z2) {
                    zi8Var.setScaleX(1.0166667f);
                    wn4Var.l.setScaleY(1.0166667f);
                }
                wn4Var.k.addView(wn4Var.l, 0, rxe.c(-1.0f, -1));
            }
            if (bitmap != null && wn4Var.l != null) {
                wn4Var.n.setImageBitmap(bitmap);
                wn4Var.n.setVisibility(0);
                wn4Var.l.setFirstFrameCallback(new ln4(wn4Var, (byte) 3));
            }
            wn4Var.a();
            if (z) {
                wn4Var.j.setAlpha(0.0f);
                wn4Var.j.setScaleX(0.1f);
                wn4Var.j.setScaleY(0.1f);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(250L);
                animatorSet.setInterpolator(q53.f);
                b = 1;
                animatorSet.playTogether(ObjectAnimator.ofFloat(wn4Var.j, View.ALPHA, 1.0f), ObjectAnimator.ofFloat(wn4Var.j, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(wn4Var.j, View.SCALE_Y, 1.0f));
                animatorSet.start();
            } else {
                b = 1;
            }
            wn4Var.l();
            zi8 zi8Var2 = wn4Var.l;
            this.c = b;
            ld3Var.d();
            return zi8Var2;
        }
        p5d.g(this.c, "startFloating in state ");
        return null;
    }
}
