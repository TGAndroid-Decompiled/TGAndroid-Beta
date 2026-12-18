package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.Date;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class yja extends bh0 implements c6c {
    public final ImageView H;
    public boolean I;
    public final ImageView J;
    public boolean K;
    public TLRPC.User L;
    public TLRPC.Chat M;
    public TL_stories.TL_myBoost N;
    public final tjb O;
    public int P;
    public final boolean[] s;
    public final ck2 w;
    public final ImageView x;
    public boolean y;

    public yja(Context context, boolean z, boolean z2, f6c f6cVar, boolean z3) {
        super(context, f6cVar);
        int i;
        int i2;
        int i3;
        float f;
        float f2;
        int i4;
        float f3;
        this.s = new boolean[1];
        this.K = true;
        this.O = new tjb(this);
        this.d.setTypeface(cm.o());
        this.f.setVisibility(8);
        if (z2) {
            ck2 ck2Var = new ck2(21, f6cVar, context);
            this.w = ck2Var;
            ck2Var.b(j6c.v5, j6c.b5, j6c.e7);
            ck2Var.setDrawUnchecked(false);
            ck2Var.setDrawBackgroundAsArc(3);
            boolean z4 = on6.a0;
            if (z4) {
                i4 = 5;
            } else {
                i4 = 3;
            }
            int i5 = i4 | 48;
            if (z4) {
                f3 = 0.0f;
            } else {
                f3 = 40.0f;
            }
            addView(ck2Var, zdf.d(24, 24.0f, i5, f3, 33.0f, z4 ? 39.0f : 0.0f, 0.0f));
            d();
        } else if (z) {
            ck2 ck2Var2 = new ck2(21, f6cVar, context);
            this.w = ck2Var2;
            if (z3) {
                ck2Var2.b(j6c.c7, j6c.d7, j6c.w5);
            } else {
                ck2Var2.b(j6c.v5, j6c.d7, j6c.w5);
            }
            ck2Var2.setDrawUnchecked(true);
            ck2Var2.setDrawBackgroundAsArc(10);
            addView(ck2Var2);
            ck2Var2.a(false, false);
            if (on6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            ck2Var2.setLayoutParams(zdf.d(24, 24.0f, i | 16, 13.0f, 0.0f, 14.0f, 0.0f));
            d();
        } else {
            this.w = null;
        }
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231252);
        int i6 = j6c.ld;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        m7c.s(imageView, i6, f6cVar, mode);
        if (on6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        addView(imageView, zdf.d(32, 32.0f, i2 | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.H = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131231858);
        int i7 = j6c.xi;
        m7c.s(imageView2, i7, f6cVar, mode);
        boolean z5 = on6.a0;
        if (z5) {
            i3 = 3;
        } else {
            i3 = 5;
        }
        int i8 = i3 | 16;
        if (z5) {
            f = 52.0f;
        } else {
            f = 12.0f;
        }
        if (z5) {
            f2 = 12.0f;
        } else {
            f2 = 52.0f;
        }
        addView(imageView2, zdf.d(32, 32.0f, i8, f, 0.0f, f2, 0.0f));
        imageView2.setVisibility(8);
        ImageView imageView3 = new ImageView(context);
        this.J = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131231927);
        m7c.s(imageView3, i7, f6cVar, mode);
        addView(imageView3, zdf.d(32, 32.0f, (on6.a0 ? 3 : 5) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        imageView3.setVisibility(8);
    }

    public static String f(long j) {
        long j2 = j / 3600000;
        long j3 = j % 3600000;
        long j4 = j3 / 60000;
        long j5 = (j3 % 60000) / 1000;
        StringBuilder sb = new StringBuilder();
        if (j2 > 0) {
            sb.append(String.format("%02d", Long.valueOf(j2)));
            sb.append(":");
        }
        sb.append(String.format("%02d", Long.valueOf(j4)));
        sb.append(":");
        sb.append(String.format("%02d", Long.valueOf(j5)));
        return sb.toString();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.t9));
    }

    @Override
    public final boolean b() {
        ck2 ck2Var = this.w;
        if (ck2Var != null && ck2Var.getDrawUnchecked()) {
            return true;
        }
        return false;
    }

    @Override
    public final void c(boolean z, boolean z2) {
        ck2 ck2Var = this.w;
        if (ck2Var != null && ck2Var.getVisibility() == 0) {
            ck2Var.a(z, z2);
        }
    }

    public final void g(boolean z, boolean z2) {
        float f;
        int i;
        float f2;
        Runnable runnable;
        if (this.K == z) {
            return;
        }
        this.K = z;
        float f3 = 0.0f;
        int i2 = 0;
        ImageView imageView = this.H;
        ImageView imageView2 = this.J;
        if (z2) {
            imageView.setVisibility(0);
            ViewPropertyAnimator animate = imageView.animate();
            if (z && this.y) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f2);
            Runnable runnable2 = null;
            if (z && this.y) {
                runnable = null;
            } else {
                runnable = new Runnable(this) {
                    public final yja b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        yja yjaVar = this.b;
                        switch (b) {
                            case 0:
                                yjaVar.H.setVisibility(8);
                                return;
                            default:
                                yjaVar.J.setVisibility(8);
                                return;
                        }
                    }
                };
            }
            alpha.withEndAction(runnable).start();
            imageView2.setVisibility(0);
            ViewPropertyAnimator animate2 = imageView2.animate();
            if (z && this.I) {
                f3 = 1.0f;
            }
            ViewPropertyAnimator alpha2 = animate2.alpha(f3);
            if (!z || !this.I) {
                runnable2 = new Runnable(this) {
                    public final yja b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        yja yjaVar = this.b;
                        switch (b) {
                            case 0:
                                yjaVar.H.setVisibility(8);
                                return;
                            default:
                                yjaVar.J.setVisibility(8);
                                return;
                        }
                    }
                };
            }
            alpha2.withEndAction(runnable2).start();
            return;
        }
        imageView.animate().cancel();
        if (z && this.y) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        imageView.setAlpha(f);
        if (z && this.y) {
            i = 0;
        } else {
            i = 8;
        }
        imageView.setVisibility(i);
        imageView2.animate().cancel();
        if (z && this.I) {
            f3 = 1.0f;
        }
        imageView2.setAlpha(f3);
        if (!z || !this.I) {
            i2 = 8;
        }
        imageView2.setVisibility(i2);
    }

    public TL_stories.TL_myBoost getBoost() {
        return this.N;
    }

    public TLRPC.Chat getChat() {
        return this.M;
    }

    public TLRPC.User getUser() {
        return this.L;
    }

    public final void h(int i, TLRPC.Chat chat) {
        float f;
        int i2;
        String M0;
        float f2;
        String str;
        this.x.setVisibility(8);
        this.M = chat;
        this.L = null;
        ld0 ld0Var = this.b;
        ld0Var.p(chat);
        if (dg2.c0(chat)) {
            f = 12.0f;
        } else {
            f = 20.0f;
        }
        int M = cm.M(f);
        xf0 xf0Var = this.c;
        xf0Var.setRoundRadius(M);
        xf0Var.g(chat, ld0Var);
        String str2 = chat.title;
        zg0 zg0Var = this.d;
        zg0Var.k(str2);
        zg0Var.i(null);
        if (i <= 0) {
            i = chat.participants_count;
        }
        boolean V = dg2.V(chat);
        if (i >= 1) {
            if (V) {
                str = "Subscribers";
            } else {
                str = "Members";
            }
            M0 = on6.G(i, str, new Object[0]);
        } else {
            if (V) {
                i2 = 2131751349;
            } else {
                i2 = 2131754872;
            }
            M0 = on6.M0(i2, null);
        }
        setSubtitle(M0);
        m7c.W(this.e, j6c.l5, this.a);
        if (i > 200) {
            f2 = 0.3f;
        } else {
            f2 = 1.0f;
        }
        i(false, f2);
    }

    public final void i(boolean z, float f) {
        ck2 ck2Var = this.w;
        if (ck2Var != null) {
            if (z) {
                if (Math.abs(ck2Var.getAlpha() - f) > 0.1d) {
                    ck2Var.animate().cancel();
                    ck2Var.animate().alpha(f).start();
                    return;
                }
                return;
            }
            ck2Var.animate().cancel();
            ck2Var.setAlpha(f);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.O.a.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.O.a.b();
    }

    public void setBoost(TL_stories.TL_myBoost tL_myBoost) {
        this.x.setVisibility(8);
        this.N = tL_myBoost;
        TLRPC.Chat M0 = ep7.s1(ztc.w0).M0(Long.valueOf(-gl3.n(tL_myBoost.peer)));
        this.M = M0;
        ld0 ld0Var = this.b;
        ld0Var.p(M0);
        int M = cm.M(20.0f);
        xf0 xf0Var = this.c;
        xf0Var.setRoundRadius(M);
        xf0Var.g(this.M, ld0Var);
        String str = this.M.title;
        zg0 zg0Var = this.d;
        zg0Var.k(str);
        int i = j6c.l5;
        f6c f6cVar = this.a;
        t3b t3bVar = this.e;
        m7c.W(t3bVar, i, f6cVar);
        setSubtitle(on6.a0(null, null, 2131753648, on6.D0().n0().format(new Date(tL_myBoost.expires * 1000))));
        int i2 = tL_myBoost.cooldown_until_date;
        if (i2 > 0) {
            setSubtitle(on6.a0(null, null, 2131753581, f((i2 * 1000) - System.currentTimeMillis())));
            zg0Var.setAlpha(0.65f);
            t3bVar.setAlpha(0.65f);
            i(false, 0.3f);
            return;
        }
        zg0Var.setAlpha(1.0f);
        t3bVar.setAlpha(1.0f);
        i(false, 1.0f);
    }

    public void setOptions(View.OnClickListener onClickListener) {
        ImageView imageView = this.x;
        if (onClickListener != null) {
            imageView.setVisibility(0);
            imageView.setOnClickListener(onClickListener);
            return;
        }
        imageView.setVisibility(8);
    }

    public void setUser(TLRPC.User user) {
        int i;
        this.x.setVisibility(8);
        this.L = user;
        this.M = null;
        ld0 ld0Var = this.b;
        ld0Var.q(user);
        int M = cm.M(20.0f);
        xf0 xf0Var = this.c;
        xf0Var.setRoundRadius(M);
        xf0Var.g(user, ld0Var);
        String r = muc.r(user);
        zg0 zg0Var = this.d;
        zg0Var.k(r);
        boolean[] zArr = this.s;
        zArr[0] = false;
        if (muc.v(user)) {
            int i2 = user.bot_active_users;
            if (i2 > 0) {
                setSubtitle(on6.H(',', "BotUsers", i2));
            } else {
                setSubtitle(on6.M0(2131753143, null));
            }
        } else {
            setSubtitle(on6.d0(ztc.w0, user, zArr, null));
        }
        if (zArr[0]) {
            i = j6c.h5;
        } else {
            i = j6c.l5;
        }
        m7c.W(this.e, i, this.a);
        ck2 ck2Var = this.w;
        if (ck2Var != null) {
            ck2Var.setAlpha(1.0f);
        }
        int v0 = j6c.v0(null, j6c.t9, false);
        this.P = v0;
        zg0Var.i(this.O.a(user, v0, false));
    }

    @Override
    public final void updateColors() {
        tjb tjbVar;
        zg0 zg0Var;
        int v0;
        try {
            if (this.L != null && (tjbVar = this.O) != null && (zg0Var = this.d) != null && (v0 = j6c.v0(null, j6c.t9, false)) != this.P) {
                this.P = v0;
                tjbVar.a(this.L, v0, false);
                zg0Var.invalidate();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
