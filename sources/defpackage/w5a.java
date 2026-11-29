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
public final class w5a extends ig0 implements tqb {
    public final ImageView E;
    public boolean F;
    public final ImageView G;
    public boolean H;
    public TLRPC.User I;
    public TLRPC.Chat J;
    public TL_stories.TL_myBoost K;
    public final w4b L;
    public int M;
    public final boolean[] s;
    public final vh2 w;
    public final ImageView x;
    public boolean y;

    public w5a(Context context, boolean z, boolean z2, wqb wqbVar, boolean z3) {
        super(context, wqbVar);
        int i;
        int i2;
        int i3;
        float f;
        float f2;
        int i4;
        float f3;
        this.s = new boolean[1];
        this.H = true;
        this.L = new w4b(this);
        this.d.setTypeface(hm.o());
        this.f.setVisibility(8);
        if (z2) {
            vh2 vh2Var = new vh2(21, wqbVar, context);
            this.w = vh2Var;
            vh2Var.b(brb.B5, brb.h5, brb.k7);
            vh2Var.setDrawUnchecked(false);
            vh2Var.setDrawBackgroundAsArc(3);
            boolean z4 = nd6.a0;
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
            addView(vh2Var, dve.d(24, 24.0f, i5, f3, 33.0f, z4 ? 39.0f : 0.0f, 0.0f));
            d();
        } else if (z) {
            vh2 vh2Var2 = new vh2(21, wqbVar, context);
            this.w = vh2Var2;
            if (z3) {
                vh2Var2.b(brb.i7, brb.j7, brb.C5);
            } else {
                vh2Var2.b(brb.B5, brb.j7, brb.C5);
            }
            vh2Var2.setDrawUnchecked(true);
            vh2Var2.setDrawBackgroundAsArc(10);
            addView(vh2Var2);
            vh2Var2.a(false, false);
            if (nd6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            vh2Var2.setLayoutParams(dve.d(24, 24.0f, i | 16, 13.0f, 0.0f, 14.0f, 0.0f));
            d();
        } else {
            this.w = null;
        }
        ImageView imageView = new ImageView(context);
        this.x = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231248);
        int i6 = brb.rd;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        asb.s(imageView, i6, wqbVar, mode);
        if (nd6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        addView(imageView, dve.d(32, 32.0f, i2 | 16, 12.0f, 0.0f, 12.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.E = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131231851);
        int i7 = brb.Fi;
        asb.s(imageView2, i7, wqbVar, mode);
        boolean z5 = nd6.a0;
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
        addView(imageView2, dve.d(32, 32.0f, i8, f, 0.0f, f2, 0.0f));
        imageView2.setVisibility(8);
        ImageView imageView3 = new ImageView(context);
        this.G = imageView3;
        imageView3.setScaleType(scaleType);
        imageView3.setImageResource(2131231920);
        asb.s(imageView3, i7, wqbVar, mode);
        addView(imageView3, dve.d(32, 32.0f, (nd6.a0 ? 3 : 5) | 16, 12.0f, 0.0f, 12.0f, 0.0f));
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
        hashSet.add(Integer.valueOf(brb.z9));
    }

    @Override
    public final boolean b() {
        vh2 vh2Var = this.w;
        if (vh2Var != null && vh2Var.getDrawUnchecked()) {
            return true;
        }
        return false;
    }

    @Override
    public final void c(boolean z, boolean z2) {
        vh2 vh2Var = this.w;
        if (vh2Var != null && vh2Var.getVisibility() == 0) {
            vh2Var.a(z, z2);
        }
    }

    public final void g(boolean z, boolean z2) {
        float f;
        int i;
        float f2;
        Runnable runnable;
        if (this.H == z) {
            return;
        }
        this.H = z;
        float f3 = 0.0f;
        int i2 = 0;
        ImageView imageView = this.E;
        ImageView imageView2 = this.G;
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
                    public final w5a b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        w5a w5aVar = this.b;
                        switch (b) {
                            case 0:
                                w5aVar.E.setVisibility(8);
                                return;
                            default:
                                w5aVar.G.setVisibility(8);
                                return;
                        }
                    }
                };
            }
            alpha.withEndAction(runnable).start();
            imageView2.setVisibility(0);
            ViewPropertyAnimator animate2 = imageView2.animate();
            if (z && this.F) {
                f3 = 1.0f;
            }
            ViewPropertyAnimator alpha2 = animate2.alpha(f3);
            if (!z || !this.F) {
                runnable2 = new Runnable(this) {
                    public final w5a b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        w5a w5aVar = this.b;
                        switch (b) {
                            case 0:
                                w5aVar.E.setVisibility(8);
                                return;
                            default:
                                w5aVar.G.setVisibility(8);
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
        if (z && this.F) {
            f3 = 1.0f;
        }
        imageView2.setAlpha(f3);
        if (!z || !this.F) {
            i2 = 8;
        }
        imageView2.setVisibility(i2);
    }

    public TL_stories.TL_myBoost getBoost() {
        return this.K;
    }

    public TLRPC.Chat getChat() {
        return this.J;
    }

    public TLRPC.User getUser() {
        return this.I;
    }

    public final void h(int i, TLRPC.Chat chat) {
        float f;
        int i2;
        String M0;
        float f2;
        String str;
        this.x.setVisibility(8);
        this.J = chat;
        this.I = null;
        rc0 rc0Var = this.b;
        rc0Var.p(chat);
        if (de2.c0(chat)) {
            f = 12.0f;
        } else {
            f = 20.0f;
        }
        int L = hm.L(f);
        df0 df0Var = this.c;
        df0Var.setRoundRadius(L);
        df0Var.g(chat, rc0Var);
        String str2 = chat.title;
        fg0 fg0Var = this.d;
        fg0Var.k(str2);
        fg0Var.i(null);
        if (i <= 0) {
            i = chat.participants_count;
        }
        boolean V = de2.V(chat);
        if (i >= 1) {
            if (V) {
                str = "Subscribers";
            } else {
                str = "Members";
            }
            M0 = nd6.G(i, str, new Object[0]);
        } else {
            if (V) {
                i2 = 2131751323;
            } else {
                i2 = 2131754872;
            }
            M0 = nd6.M0(i2, null);
        }
        setSubtitle(M0);
        asb.W(this.e, brb.r5, this.a);
        if (i > 200) {
            f2 = 0.3f;
        } else {
            f2 = 1.0f;
        }
        i(false, f2);
    }

    public final void i(boolean z, float f) {
        vh2 vh2Var = this.w;
        if (vh2Var != null) {
            if (z) {
                if (Math.abs(vh2Var.getAlpha() - f) > 0.1d) {
                    vh2Var.animate().cancel();
                    vh2Var.animate().alpha(f).start();
                    return;
                }
                return;
            }
            vh2Var.animate().cancel();
            vh2Var.setAlpha(f);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.L.a.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.L.a.b();
    }

    public void setBoost(TL_stories.TL_myBoost tL_myBoost) {
        this.x.setVisibility(8);
        this.K = tL_myBoost;
        TLRPC.Chat N0 = ye7.t1(aec.t0).N0(Long.valueOf(-fh3.n(tL_myBoost.peer)));
        this.J = N0;
        rc0 rc0Var = this.b;
        rc0Var.p(N0);
        int L = hm.L(20.0f);
        df0 df0Var = this.c;
        df0Var.setRoundRadius(L);
        df0Var.g(this.J, rc0Var);
        String str = this.J.title;
        fg0 fg0Var = this.d;
        fg0Var.k(str);
        int i = brb.r5;
        wqb wqbVar = this.a;
        yoa yoaVar = this.e;
        asb.W(yoaVar, i, wqbVar);
        setSubtitle(nd6.a0(null, null, 2131753622, nd6.D0().n0().format(new Date(tL_myBoost.expires * 1000))));
        int i2 = tL_myBoost.cooldown_until_date;
        if (i2 > 0) {
            setSubtitle(nd6.a0(null, null, 2131753555, f((i2 * 1000) - System.currentTimeMillis())));
            fg0Var.setAlpha(0.65f);
            yoaVar.setAlpha(0.65f);
            i(false, 0.3f);
            return;
        }
        fg0Var.setAlpha(1.0f);
        yoaVar.setAlpha(1.0f);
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
        this.I = user;
        this.J = null;
        rc0 rc0Var = this.b;
        rc0Var.q(user);
        int L = hm.L(20.0f);
        df0 df0Var = this.c;
        df0Var.setRoundRadius(L);
        df0Var.g(user, rc0Var);
        String r = nec.r(user);
        fg0 fg0Var = this.d;
        fg0Var.k(r);
        boolean[] zArr = this.s;
        zArr[0] = false;
        if (nec.v(user)) {
            int i2 = user.bot_active_users;
            if (i2 > 0) {
                setSubtitle(nd6.H(',', "BotUsers", i2));
            } else {
                setSubtitle(nd6.M0(2131753117, null));
            }
        } else {
            setSubtitle(nd6.d0(aec.t0, user, zArr, null));
        }
        if (zArr[0]) {
            i = brb.n5;
        } else {
            i = brb.r5;
        }
        asb.W(this.e, i, this.a);
        vh2 vh2Var = this.w;
        if (vh2Var != null) {
            vh2Var.setAlpha(1.0f);
        }
        int w0 = brb.w0(null, brb.z9, false);
        this.M = w0;
        fg0Var.i(this.L.a(user, w0, false));
    }

    @Override
    public final void updateColors() {
        w4b w4bVar;
        fg0 fg0Var;
        int w0;
        try {
            if (this.I != null && (w4bVar = this.L) != null && (fg0Var = this.d) != null && (w0 = brb.w0(null, brb.z9, false)) != this.M) {
                this.M = w0;
                w4bVar.a(this.I, w0, false);
                fg0Var.invalidate();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
