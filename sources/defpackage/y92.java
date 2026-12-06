package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public class y92 extends FrameLayout implements wa4, ut7, kvb {
    public a A0;
    public final ImageView E;
    public final ImageView F;
    public final l0c G;
    public final gw1 H;
    public final s9b[] I;
    public final uc0 J;
    public final int K;
    public boolean L;
    public int M;
    public int N;
    public s9b O;
    public int P;
    public int Q;
    public AnimatorSet R;
    public final boolean[] S;
    public final boolean[] T;
    public final boolean U;
    public int V;
    public int W;
    public final in0 a;
    public CharSequence a0;
    public boolean b;
    public int b0;
    public Integer c;
    public Integer c0;
    public final byte d;
    public final gqa d0;
    public final u92 e;
    public final nvb e0;
    public final boolean f;
    public boolean f0;
    public final hm g0;
    public final tt1 h;
    public final hm h0;
    public final z51 i0;
    public final q92 j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final AtomicReference n;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public String q0;
    public final tt1 r;
    public String r0;
    public final ao s;
    public Drawable s0;
    public Drawable t0;
    public Drawable u0;
    public boolean v0;
    public final AtomicReference w;
    public PorterDuffColorFilter w0;
    public final ImageView x;
    public PorterDuffColorFilter x0;
    public final ImageView y;
    public int y0;
    public int z0;

    public y92(android.content.Context r22, org.telegram.ui.ActionBar.e r23, boolean r24, defpackage.nvb r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y92.<init>(android.content.Context, org.telegram.ui.ActionBar.e, boolean, nvb):void");
    }

    private void setTypingAnimation(boolean z) {
        gw1 gw1Var = this.H;
        tt1 tt1Var = this.r;
        if (tt1Var != null) {
            int i = 0;
            s9b[] s9bVarArr = this.I;
            if (z) {
                try {
                    int intValue = qh7.s1(this.K).D1(gw1Var.a(), gw1Var.s4).intValue();
                    s9b s9bVar = s9bVarArr[intValue];
                    if (s9bVar != null) {
                        nvb nvbVar = this.e0;
                        if (intValue == 5) {
                            tt1Var.g(s9bVar, "**oo**");
                            s9bVarArr[intValue].b(svb.w0(svb.pa, nvbVar));
                            tt1Var.setLeftDrawable((Drawable) null);
                        } else {
                            tt1Var.g(null, null);
                            s9bVarArr[intValue].b(svb.w0(svb.pa, nvbVar));
                            tt1Var.setLeftDrawable(s9bVarArr[intValue]);
                        }
                        this.O = s9bVarArr[intValue];
                        while (i < s9bVarArr.length) {
                            s9b s9bVar2 = s9bVarArr[i];
                            if (s9bVar2 != null) {
                                if (i == intValue) {
                                    s9bVar2.d();
                                } else {
                                    s9bVar2.e();
                                }
                            }
                            i++;
                        }
                        return;
                    }
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            }
            this.O = null;
            tt1Var.setLeftDrawable((Drawable) null);
            tt1Var.g(null, null);
            while (i < s9bVarArr.length) {
                s9b s9bVar3 = s9bVarArr[i];
                if (s9bVar3 != null) {
                    s9bVar3.e();
                }
                i++;
            }
        }
    }

    public boolean a() {
        return false;
    }

    public final void b() {
        TLRPC.User user;
        int M;
        float f;
        int i;
        gw1 gw1Var = this.H;
        if (gw1Var != null) {
            TLRPC.User i2 = gw1Var.i();
            TLRPC.Chat chat = gw1Var.e;
            if (gw1Var.g4 == 3) {
                long e7 = gw1Var.e7();
                if (e7 >= 0) {
                    user = gw1Var.getMessagesController().X1(Long.valueOf(e7));
                    chat = null;
                } else {
                    chat = gw1Var.getMessagesController().M0(Long.valueOf(-e7));
                    user = null;
                }
            } else {
                user = i2;
            }
            uc0 uc0Var = this.J;
            u92 u92Var = this.e;
            if (user != null) {
                uc0Var.q(user);
                if (ijc.B(user)) {
                    uc0Var.p = 0.8f;
                    uc0Var.f(12);
                    if (u92Var != null) {
                        u92Var.setAnimatedEmojiDrawable(null);
                        u92Var.n(null, null, uc0Var, user);
                    }
                } else if (ijc.u(user)) {
                    uc0Var.p = 0.8f;
                    uc0Var.f(21);
                    if (u92Var != null) {
                        u92Var.setAnimatedEmojiDrawable(null);
                        u92Var.n(null, null, uc0Var, user);
                    }
                } else if (ijc.D(user) && gw1Var.g4 == 3) {
                    uc0Var.p = 0.8f;
                    uc0Var.f(22);
                    if (u92Var != null) {
                        u92Var.setAnimatedEmojiDrawable(null);
                        u92Var.n(null, null, uc0Var, user);
                    }
                } else if (ijc.D(user)) {
                    uc0Var.p = 0.8f;
                    uc0Var.f(1);
                    if (u92Var != null) {
                        u92Var.setAnimatedEmojiDrawable(null);
                        u92Var.n(null, null, uc0Var, user);
                    }
                } else {
                    uc0Var.p = 1.0f;
                    if (u92Var != null) {
                        u92Var.setAnimatedEmojiDrawable(null);
                        u92Var.a.V(user, uc0Var, null, true, 3, false);
                    }
                }
            } else if (se2.p0(chat)) {
                long c = gw1Var.c();
                int i3 = this.K;
                if (se2.A(i3, chat, 24) && c != 0) {
                    if (i > 0) {
                        TLRPC.User X1 = gw1Var.getMessagesController().X1(Long.valueOf(c));
                        uc0Var.q(X1);
                        u92Var.setAnimatedEmojiDrawable(null);
                        u92Var.g(X1, uc0Var);
                    } else {
                        TLRPC.Chat M0 = gw1Var.getMessagesController().M0(Long.valueOf(-c));
                        uc0Var.p(M0);
                        u92Var.setAnimatedEmojiDrawable(null);
                        u92Var.g(M0, uc0Var);
                    }
                } else {
                    u92Var.setAnimatedEmojiDrawable(null);
                    vr4.o(i3, chat, uc0Var, u92Var);
                }
                u92Var.setRoundRadius(ul.M(21.0f));
            } else if (chat != null) {
                uc0Var.p = 1.0f;
                uc0Var.p(chat);
                if (u92Var != null) {
                    u92Var.setAnimatedEmojiDrawable(null);
                    u92Var.g(chat, uc0Var);
                    if (chat.forum) {
                        if (qh7.s1(uic.t0).O1().J(-chat.id)) {
                            f = 11.0f;
                        } else {
                            f = 16.0f;
                        }
                        M = ul.M(f);
                    } else {
                        M = ul.M(21.0f);
                    }
                    u92Var.setRoundRadius(M);
                }
            }
        }
    }

    public final hm c(long j) {
        if (j == 0) {
            return null;
        }
        hm hmVar = this.h0;
        hmVar.j(j, false);
        hmVar.k(Integer.valueOf(svb.w0(svb.oi, this.e0)));
        int M = ul.M(1.0f);
        hmVar.J = 0;
        hmVar.K = M;
        return hmVar;
    }

    public boolean d() {
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.V1) {
            int connectionState = ConnectionsManager.getInstance(this.K).getConnectionState();
            if (this.W != connectionState) {
                this.W = connectionState;
                l();
            }
        } else if (i == yt7.n4) {
            tt1 tt1Var = this.h;
            if (tt1Var != null) {
                tt1Var.invalidate();
            }
            if (getSubtitleTextView() != null) {
                getSubtitleTextView().invalidate();
            }
            invalidate();
        } else if (i == yt7.j3) {
            n(true);
        }
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        canvas.save();
        float a = this.i0.a(0.02f);
        canvas.scale(a, a, getPivotX(), getHeight() - (a.getCurrentActionBarHeight() / 2.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.l0) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        if (view == this.e) {
            boolean z2 = false;
            ImageView imageView = this.x;
            if (imageView != null && imageView.getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            ImageView imageView2 = this.y;
            if (imageView2 != null && imageView2.getVisibility() == 0) {
                z2 = true;
            }
            if (z || z2) {
                RectF rectF = ul.P;
                rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                rectF.inset(-ul.M(3.0f), -ul.M(3.0f));
                canvas.saveLayer(rectF, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                if (z) {
                    canvas.drawCircle((imageView.getWidth() / 2.0f) + imageView.getX(), ((imageView.getHeight() / 2.0f) + imageView.getY()) - ul.O(0.33f), imageView.getScaleX() * ul.O(12.0f), svb.Em);
                }
                if (z2) {
                    canvas.drawCircle((imageView2.getWidth() / 2.0f) + imageView2.getX(), (imageView2.getHeight() / 2.0f) + imageView2.getY(), imageView2.getScaleX() * ul.O(7.66f), svb.Em);
                }
                canvas.restore();
                return drawChild;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(boolean r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y92.e(boolean, boolean):void");
    }

    public final void g(int i, boolean z) {
        l0c l0cVar = this.G;
        if (l0cVar != null) {
            boolean z2 = this.n0;
            if (i == 0 && !this.U) {
                return;
            }
            in0 in0Var = this.a;
            if (!z2) {
                in0Var.a(true, z);
                l0cVar.b(i);
                return;
            }
            in0Var.a(false, z);
        }
    }

    public gf0 getAvatarImageView() {
        return this.e;
    }

    public int getLastSubtitleColorKey() {
        return this.b0;
    }

    public int getLeftPadding() {
        return this.M;
    }

    public gqa getSharedMediaPreloader() {
        return this.d0;
    }

    public TextPaint getSubtitlePaint() {
        tt1 tt1Var = this.r;
        if (tt1Var != null) {
            return tt1Var.getTextPaint();
        }
        return this.s.getPaint();
    }

    public View getSubtitleTextView() {
        tt1 tt1Var = this.r;
        if (tt1Var != null) {
            return tt1Var;
        }
        ao aoVar = this.s;
        if (aoVar != null) {
            return aoVar;
        }
        return null;
    }

    public ImageView getTimeItem() {
        return this.x;
    }

    public tta getTitleTextView() {
        return this.h;
    }

    public int getVisualWidth() {
        int M;
        float f = 0.0f;
        tt1 tt1Var = this.h;
        if (tt1Var != null) {
            f = Math.max(0.0f, tt1Var.getExactWidthIncludeDrawables());
        }
        tt1 tt1Var2 = this.r;
        if (tt1Var2 != null) {
            f = Math.max(f, tt1Var2.getExactWidthIncludeDrawables());
        }
        u92 u92Var = this.e;
        if (u92Var != null && u92Var.getVisibility() == 0) {
            M = ul.M(70.0f);
        } else {
            M = ul.M(34.0f);
        }
        return (int) (f + M);
    }

    public final void h(CharSequence charSequence, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, TLRPC.EmojiStatus emojiStatus, boolean z6) {
        int i;
        int i2;
        int i3;
        if (charSequence != null) {
            charSequence = yx3.m(charSequence, this.h.getPaint().getFontMetricsInt(), false, null, 0);
        }
        this.h.k(charSequence);
        this.p0 = false;
        if (!z && !z2 && !z3) {
            if (z4) {
                Drawable mutate = getResources().getDrawable(2131232823).mutate();
                this.t0 = mutate;
                int i4 = svb.oi;
                nvb nvbVar = this.e0;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                qwb.x(this, mutate, i4, nvbVar, mode);
                Drawable mutate2 = getResources().getDrawable(2131232824).mutate();
                this.u0 = mutate2;
                qwb.x(this, mutate2, svb.pi, this.e0, mode);
                this.h.j(new uo2(this.t0, this.u0));
                this.o0 = true;
                this.r0 = fg6.M0(2131754734, null);
            } else if (this.h.getRightDrawable2() instanceof a1a) {
                this.h.j(null);
                this.o0 = false;
                this.r0 = null;
            }
        } else {
            this.p0 = true;
            if (z) {
                i = 0;
            } else if (z2) {
                i = 1;
            } else {
                i = 2;
            }
            if (!(this.h.getRightDrawable2() instanceof a1a) || ((a1a) this.h.getRightDrawable2()).f != i) {
                a1a a1aVar = new a1a(i);
                if (i == 2) {
                    i2 = svb.p7;
                } else {
                    i2 = svb.B8;
                }
                a1aVar.b(svb.w0(i2, this.e0));
                this.h.j(a1aVar);
                if (i == 2) {
                    i3 = 2131744945;
                } else {
                    i3 = 2131745535;
                }
                this.r0 = fg6.M0(i3, null);
                this.o0 = true;
            }
        }
        if (!z5 && ai3.f(emojiStatus) == 0) {
            this.h.i(null);
            this.q0 = null;
        } else {
            if ((this.h.getRightDrawable() instanceof im) && (((im) this.h.getRightDrawable()).a instanceof jm)) {
                ((jm) ((im) this.h.getRightDrawable()).a).o(this.h);
            }
            if (ai3.f(emojiStatus) != 0) {
                this.g0.j(ai3.f(emojiStatus), z6);
            } else if (z5) {
                Drawable mutate3 = org.telegram.messenger.a.b.getDrawable(2131232315).mutate();
                this.s0 = mutate3;
                qwb.x(this, mutate3, svb.oi, this.e0, PorterDuff.Mode.MULTIPLY);
                this.g0.g(this.s0, z6);
            } else {
                this.g0.g(null, z6);
            }
            this.g0.k(Integer.valueOf(svb.w0(svb.oi, this.e0)));
            this.h.i(this.g0);
            this.o0 = false;
            this.q0 = fg6.M0(2131754797, null);
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.o(z6);
        }
    }

    public final void i(int i, int i2) {
        tt1 tt1Var = this.h;
        qwb.q(tt1Var);
        tt1 tt1Var2 = this.r;
        qwb.q(tt1Var2);
        tt1Var.setTextColor(i);
        tt1Var2.setTextColor(i2);
        tt1Var2.setTag(Integer.valueOf(i2));
    }

    public final void j(Drawable drawable, Drawable drawable2) {
        tt1 tt1Var = this.h;
        tt1Var.setLeftDrawable(drawable);
        if (!this.o0 && !this.p0) {
            if (drawable2 != null) {
                this.r0 = fg6.M0(2131747576, null);
            } else {
                this.r0 = null;
            }
            tt1Var.j(drawable2);
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.o(true);
        }
    }

    public final void k(TLRPC.User user, boolean z) {
        uc0 uc0Var = this.J;
        uc0Var.q(user);
        boolean B = ijc.B(user);
        u92 u92Var = this.e;
        if (B) {
            uc0Var.f(12);
            uc0Var.p = 0.8f;
            if (u92Var != null) {
                u92Var.n(null, null, uc0Var, user);
            }
        } else if (ijc.u(user)) {
            uc0Var.f(21);
            uc0Var.p = 0.8f;
            if (u92Var != null) {
                u92Var.n(null, null, uc0Var, user);
            }
        } else if (ijc.D(user) && !z) {
            uc0Var.f(1);
            uc0Var.p = 0.8f;
            if (u92Var != null) {
                u92Var.n(null, null, uc0Var, user);
            }
        } else {
            uc0Var.p = 1.0f;
            if (u92Var != null) {
                u92Var.g(user, uc0Var);
            }
        }
    }

    public final void l() {
        String str;
        int i = this.W;
        if (i == 2) {
            str = fg6.M0(2131742806, null);
        } else if (i == 1) {
            str = fg6.M0(2131751767, null);
        } else if (i == 5) {
            str = fg6.M0(2131743407, null);
        } else if (i == 4) {
            str = fg6.M0(2131751765, null);
        } else {
            str = null;
        }
        nvb nvbVar = this.e0;
        ao aoVar = this.s;
        tt1 tt1Var = this.r;
        if (str == null) {
            CharSequence charSequence = this.a0;
            if (charSequence != null) {
                if (tt1Var != null) {
                    tt1Var.k(charSequence);
                    this.a0 = null;
                    Integer num = this.c0;
                    if (num != null) {
                        tt1Var.setTextColor(num.intValue());
                    } else {
                        int i2 = this.b0;
                        if (i2 >= 0) {
                            qwb.W(tt1Var, i2, nvbVar);
                            tt1Var.setTag(Integer.valueOf(this.b0));
                        }
                    }
                } else if (aoVar != null) {
                    aoVar.c(charSequence, !fg6.a0, true);
                    this.a0 = null;
                    Integer num2 = this.c0;
                    if (num2 != null) {
                        aoVar.setTextColor(num2.intValue());
                    } else {
                        int i3 = this.b0;
                        if (i3 >= 0) {
                            qwb.U(aoVar, i3, nvbVar);
                            aoVar.setTag(Integer.valueOf(this.b0));
                        }
                    }
                }
            }
        } else if (tt1Var != null) {
            if (this.a0 == null) {
                this.a0 = tt1Var.getText();
            }
            tt1Var.k(str);
            Integer num3 = this.c0;
            if (num3 != null) {
                tt1Var.setTextColor(num3.intValue());
            } else {
                int i4 = svb.B8;
                qwb.W(tt1Var, i4, nvbVar);
                tt1Var.setTag(Integer.valueOf(i4));
            }
        } else if (aoVar != null) {
            if (this.a0 == null) {
                this.a0 = aoVar.getText();
            }
            aoVar.c(str, !fg6.a0, true);
            Integer num4 = this.c0;
            if (num4 != null) {
                aoVar.setTextColor(num4.intValue());
            } else {
                int i5 = svb.B8;
                qwb.U(aoVar, i5, nvbVar);
                aoVar.setTag(Integer.valueOf(i5));
            }
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.o(true);
        }
    }

    public final void m() {
        TLRPC.UserStatus userStatus;
        boolean z;
        gw1 gw1Var = this.H;
        if (gw1Var != null) {
            this.V = 0;
            TLRPC.ChatFull chatFull = gw1Var.s8;
            if (chatFull != null) {
                int i = this.K;
                int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                if (!(chatFull instanceof TLRPC.TL_chatFull) && (!((z = chatFull instanceof TLRPC.TL_channelFull)) || chatFull.participants_count > 200 || chatFull.participants == null)) {
                    if (z && chatFull.participants_count > 200) {
                        this.V = chatFull.online_count;
                        return;
                    }
                    return;
                }
                for (int i2 = 0; i2 < chatFull.participants.participants.size(); i2++) {
                    TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(chatFull.participants.participants.get(i2).user_id));
                    if (X1 != null && (userStatus = X1.status) != null && ((userStatus.expires > currentTime || X1.id == uic.h(i).e()) && X1.status.expires > 10000)) {
                        this.V++;
                    }
                }
            }
        }
    }

    public final void n(boolean z) {
        boolean z2;
        int i;
        boolean z3;
        boolean z4;
        boolean[] zArr;
        String G;
        TLRPC.ChatParticipants chatParticipants;
        int i2;
        String S;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        ArrayList l;
        int i8;
        int i9;
        nvb nvbVar = this.e0;
        boolean[] zArr2 = this.S;
        ao aoVar = this.s;
        tt1 tt1Var = this.r;
        tt1 tt1Var2 = this.h;
        int i10 = this.K;
        gw1 gw1Var = this.H;
        if (gw1Var != null) {
            if (gw1Var.g4 == 6) {
                String str = gw1Var.e4.link;
                v51[] v51VarArr = v51.e;
                if (str.startsWith("https://")) {
                    str = str.substring(8);
                }
                setSubtitle(str);
                return;
            }
            TLRPC.User i11 = gw1Var.i();
            TLRPC.Chat chat = gw1Var.e;
            if (ijc.D(i11) && gw1Var.g4 == 0 && gw1Var.getMessagesController().F1().c() >= 3 && (this.v0 || qh7.e1().getInt("savedmsgschatshint", 0) < 3)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (((ijc.D(i11) && !z2) || ijc.B(i11) || ((i11 != null && i11.id == 489000) || ((i = gw1Var.g4) != 0 && i != 8))) && gw1Var.g4 != 3) {
                if (getSubtitleTextView().getVisibility() != 8) {
                    getSubtitleTextView().setVisibility(8);
                    return;
                }
                return;
            }
            if (z2) {
                if (getSubtitleTextView().getVisibility() != 0) {
                    i9 = 0;
                    getSubtitleTextView().setVisibility(0);
                } else {
                    i9 = 0;
                }
                if (!this.v0) {
                    qh7.e1().edit().putInt("savedmsgschatshint", qh7.e1().getInt("savedmsgschatshint", i9) + 1).apply();
                    this.v0 = true;
                }
            }
            CharSequence C1 = qh7.s1(i10).C1(gw1Var.a(), gw1Var.s4, false);
            CharSequence charSequence = "";
            if (C1 != null) {
                C1 = TextUtils.replace(C1, new String[]{"..."}, new String[]{""});
            }
            Property property = View.ALPHA;
            Property property2 = View.TRANSLATION_Y;
            boolean z5 = z2;
            if (C1 != null && C1.length() != 0 && (!se2.T(chat) || chat.megagroup)) {
                if (gw1Var.j8() && tt1Var2.getTag() != null) {
                    tt1Var2.setTag(null);
                    getSubtitleTextView().setVisibility(0);
                    AnimatorSet animatorSet = this.R;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        this.R = null;
                    }
                    if (z) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.R = animatorSet2;
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(tt1Var2, property2, 0.0f), ObjectAnimator.ofFloat(getSubtitleTextView(), property, 1.0f));
                        this.R.addListener(new x92(this, (byte) 1));
                        this.R.setDuration(180L);
                        this.R.start();
                    } else {
                        tt1Var2.setTranslationY(0.0f);
                        getSubtitleTextView().setAlpha(1.0f);
                    }
                }
                Integer D1 = qh7.s1(i10).D1(gw1Var.a(), gw1Var.s4);
                if (D1 != null && D1.intValue() == 5) {
                    charSequence = yx3.m(C1, getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                } else {
                    charSequence = C1;
                }
                setTypingAnimation(true);
                z4 = true;
            } else if (gw1Var.j8() && !gw1Var.x4) {
                if (tt1Var2.getTag() == null) {
                    tt1Var2.setTag(1);
                    AnimatorSet animatorSet3 = this.R;
                    if (animatorSet3 != null) {
                        animatorSet3.cancel();
                        this.R = null;
                    }
                    if (z) {
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        this.R = animatorSet4;
                        animatorSet4.playTogether(ObjectAnimator.ofFloat(tt1Var2, property2, ul.M(9.7f)), ObjectAnimator.ofFloat(getSubtitleTextView(), property, 0.0f));
                        this.R.addListener(new x92(this, (byte) 0));
                        this.R.setDuration(180L);
                        this.R.start();
                        return;
                    }
                    tt1Var2.setTranslationY(ul.M(9.7f));
                    getSubtitleTextView().setAlpha(0.0f);
                    getSubtitleTextView().setVisibility(4);
                    return;
                }
                return;
            } else {
                setTypingAnimation(false);
                int i12 = gw1Var.g4;
                if (i12 == 8) {
                    if (gw1Var.i4) {
                        charSequence = fg6.M0(2131752177, null);
                        z4 = false;
                    } else {
                        if (gw1Var.c() == 0) {
                            l6c l6cVar = gw1Var.getMessagesController().j4;
                            long j = -gw1Var.a();
                            if (l6cVar.e(j) && (l = l6cVar.l(j)) != null) {
                                i7 = l.size();
                            } else {
                                i7 = 0;
                            }
                            if (i7 > 0) {
                                G = fg6.H(',', "Chats", i7);
                            } else {
                                G = fg6.M0(2131752177, null);
                            }
                        } else {
                            TLRPC.TL_forumTopic f = qh7.s1(i10).j4.f(chat.id, gw1Var.c());
                            if (f != null) {
                                i6 = f.totalMessagesCount;
                            } else {
                                i6 = 0;
                            }
                            if (i6 > 0) {
                                G = fg6.G(i6, "messages", Integer.valueOf(i6));
                            } else {
                                G = fg6.a0(null, null, 2131743609, vr4.j(i10, chat, false));
                            }
                        }
                        charSequence = G;
                        z4 = false;
                    }
                } else {
                    if (i12 == 3) {
                        p0a F1 = gw1Var.getMessagesController().F1();
                        long e7 = gw1Var.e7();
                        ArrayList arrayList = F1.j;
                        int i13 = 0;
                        while (true) {
                            if (i13 < arrayList.size()) {
                                o0a o0aVar = (o0a) arrayList.get(i13);
                                if (o0aVar.a == e7) {
                                    i5 = o0aVar.e;
                                    break;
                                }
                                i13++;
                            } else {
                                i5 = 0;
                                break;
                            }
                        }
                        charSequence = fg6.G(Math.max(1, i5), "SavedMessagesCount", new Object[0]);
                    } else {
                        if (gw1Var.x4 && chat != null) {
                            TLRPC.TL_forumTopic f2 = qh7.s1(i10).j4.f(chat.id, gw1Var.c());
                            if (f2 != null) {
                                i3 = 1;
                                i4 = f2.totalMessagesCount - 1;
                            } else {
                                i3 = 1;
                                i4 = 0;
                            }
                            if (i4 > 0) {
                                Object[] objArr = new Object[i3];
                                objArr[0] = Integer.valueOf(i4);
                                G = fg6.G(i4, "messages", objArr);
                            } else {
                                Object[] objArr2 = new Object[i3];
                                objArr2[0] = chat.title;
                                G = fg6.a0(null, null, 2131743609, objArr2);
                            }
                        } else if (chat != null) {
                            TLRPC.ChatFull chatFull = gw1Var.s8;
                            int i14 = this.V;
                            if (se2.T(chat)) {
                                if (chatFull != null && (i2 = chatFull.participants_count) != 0) {
                                    if (chat.megagroup) {
                                        if (i14 > 1) {
                                            G = xg4.y(fg6.G(i2, "Members", new Object[0]), ", ", fg6.G(Math.min(i14, chatFull.participants_count), "OnlineCount", new Object[0]));
                                        } else {
                                            G = fg6.G(i2, "Members", new Object[0]);
                                        }
                                    } else {
                                        int[] iArr = new int[1];
                                        boolean C12 = ul.C1();
                                        int i15 = chatFull.participants_count;
                                        if (C12) {
                                            iArr[0] = i15;
                                            S = String.valueOf(i15);
                                        } else {
                                            S = fg6.S(iArr, i15);
                                        }
                                        if (chat.megagroup) {
                                            G = fg6.G(iArr[0], "Members", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                        } else {
                                            G = fg6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                        }
                                    }
                                } else if (chat.megagroup) {
                                    if (chatFull == null) {
                                        G = fg6.M0(2131748523, null).toLowerCase();
                                    } else if (chat.has_geo) {
                                        G = fg6.M0(2131748386, null).toLowerCase();
                                    } else if (se2.t0(chat)) {
                                        G = fg6.M0(2131748382, null).toLowerCase();
                                    } else {
                                        G = fg6.M0(2131748385, null).toLowerCase();
                                    }
                                } else if (se2.t0(chat)) {
                                    G = fg6.M0(2131752281, null).toLowerCase();
                                } else {
                                    G = fg6.M0(2131752292, null).toLowerCase();
                                }
                            } else if (se2.k0(chat)) {
                                G = fg6.M0(2131742329, null);
                            } else if (se2.l0(chat)) {
                                G = fg6.M0(2131742335, null);
                            } else {
                                int i16 = chat.participants_count;
                                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                                    i16 = chatParticipants.participants.size();
                                }
                                if (i14 > 1 && i16 != 0) {
                                    G = xg4.y(fg6.G(i16, "Members", new Object[0]), ", ", fg6.G(i14, "OnlineCount", new Object[0]));
                                } else {
                                    G = fg6.G(i16, "Members", new Object[0]);
                                }
                            }
                        } else {
                            if (i11 != null) {
                                TLRPC.User X1 = qh7.s1(i10).X1(Long.valueOf(i11.id));
                                if (X1 != null) {
                                    i11 = X1;
                                }
                                if (!ijc.B(i11)) {
                                    long j2 = i11.id;
                                    if (j2 != 489000) {
                                        if (j2 == uic.h(i10).e()) {
                                            charSequence = z5 ? ul.F2(fg6.M0(2131745565, null), false) : fg6.M0(2131752147, null);
                                        } else {
                                            long j3 = i11.id;
                                            if (j3 != 333000 && j3 != 777000 && j3 != 42777) {
                                                if (qh7.K2(i11)) {
                                                    charSequence = fg6.M0(2131743920, null);
                                                } else if (i11.bot) {
                                                    int i17 = i11.bot_active_users;
                                                    charSequence = i17 != 0 ? fg6.H(',', "BotUsers", i17) : ijc.e(i11);
                                                } else {
                                                    zArr2[0] = false;
                                                    if (this.f0) {
                                                        zArr = this.T;
                                                    } else {
                                                        zArr = null;
                                                    }
                                                    charSequence = fg6.d0(i10, i11, zArr2, zArr);
                                                    z4 = zArr2[0];
                                                }
                                            } else {
                                                z3 = false;
                                                charSequence = fg6.M0(2131745234, null);
                                            }
                                        }
                                    }
                                }
                            } else {
                                z3 = false;
                            }
                            z4 = z3;
                        }
                        charSequence = G;
                    }
                    z4 = false;
                }
            }
            if (z4) {
                i8 = svb.pa;
            } else {
                i8 = svb.B8;
            }
            this.b0 = i8;
            if (this.a0 == null) {
                if (tt1Var != null) {
                    tt1Var.k(charSequence);
                    Integer num = this.c0;
                    if (num == null) {
                        qwb.W(tt1Var, this.b0, nvbVar);
                        tt1Var.setTag(Integer.valueOf(this.b0));
                    } else {
                        tt1Var.setTextColor(num.intValue());
                    }
                } else {
                    aoVar.c(charSequence, z, true);
                    Integer num2 = this.c0;
                    if (num2 == null) {
                        qwb.U(aoVar, this.b0, nvbVar);
                        aoVar.setTag(Integer.valueOf(this.b0));
                    } else {
                        aoVar.setTextColor(num2.intValue());
                    }
                }
            } else {
                this.a0 = charSequence;
            }
            a aVar = this.A0;
            if (aVar != null) {
                aVar.o(z);
            }
        }
    }

    public boolean o() {
        return false;
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        gw1 gw1Var = this.H;
        if (gw1Var != null) {
            int i = this.K;
            yt7.f(i).b(this, yt7.V1);
            yt7.e().b(this, yt7.n4);
            if (gw1Var.g4 == 3) {
                yt7.f(i).b(this, yt7.j3);
            }
            this.W = ConnectionsManager.getInstance(i).getConnectionState();
            l();
        }
        hm hmVar = this.g0;
        if (hmVar != null) {
            hmVar.a();
        }
        hm hmVar2 = this.h0;
        if (hmVar2 != null) {
            hmVar2.a();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gw1 gw1Var = this.H;
        if (gw1Var != null) {
            int i = this.K;
            yt7.f(i).n(this, yt7.V1);
            yt7.e().n(this, yt7.n4);
            if (gw1Var.g4 == 3) {
                yt7.f(i).n(this, yt7.j3);
            }
        }
        hm hmVar = this.g0;
        if (hmVar != null) {
            hmVar.b();
        }
        hm hmVar2 = this.h0;
        if (hmVar2 != null) {
            hmVar2.b();
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        sb.append(this.h.getText());
        if (this.q0 != null) {
            sb.append(", ");
            sb.append(this.q0);
        }
        if (this.r0 != null) {
            sb.append(", ");
            sb.append(this.r0);
        }
        sb.append("\n");
        tt1 tt1Var = this.r;
        if (tt1Var != null) {
            sb.append(tt1Var.getText());
        } else {
            ao aoVar = this.s;
            if (aoVar != null) {
                sb.append(aoVar.getText());
            }
        }
        accessibilityNodeInfo.setContentDescription(sb);
        if (accessibilityNodeInfo.isClickable()) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, fg6.M0(2131747461, null)));
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        float f;
        float f2;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        u92 u92Var = this.e;
        int measuredHeight = ((currentActionBarHeight - u92Var.getMeasuredHeight()) - 2) / 2;
        if (this.L) {
            i5 = ul.m;
        } else {
            i5 = 0;
        }
        int i6 = measuredHeight + i5;
        if (this.m0) {
            f = 23.66f;
        } else {
            f = 24.0f;
        }
        int M = ul.M(f) + i6;
        int i7 = this.M + 1;
        int i8 = i6 + 1;
        u92Var.layout(i7, i8, u92Var.getMeasuredWidth() + i7, u92Var.getMeasuredHeight() + i8);
        int i9 = this.M;
        int visibility = u92Var.getVisibility();
        boolean z2 = this.m0;
        if (visibility == 0) {
            if (z2) {
                f2 = 49.66f;
            } else {
                f2 = 55.0f;
            }
        } else if (z2) {
            f2 = 13.0f;
        } else {
            f2 = 1.0f;
        }
        int M2 = i9 + ul.M(f2) + this.N;
        tta ttaVar = (tta) this.n.get();
        int visibility2 = getSubtitleTextView().getVisibility();
        tt1 tt1Var = this.h;
        if (visibility2 != 8) {
            tt1Var.layout(M2, (ul.M(1.66f) + i6) - tt1Var.getPaddingTop(), tt1Var.getMeasuredWidth() + M2, tt1Var.getPaddingBottom() + ((ul.M(1.66f) + (tt1Var.getTextHeight() + i6)) - tt1Var.getPaddingTop()));
            if (ttaVar != null) {
                ttaVar.layout(M2, ul.M(1.66f) + i6, ttaVar.getMeasuredWidth() + M2, ul.M(1.66f) + ttaVar.getTextHeight() + i6);
            }
        } else {
            tt1Var.layout(M2, (ul.M(11.0f) + i6) - tt1Var.getPaddingTop(), tt1Var.getMeasuredWidth() + M2, tt1Var.getPaddingBottom() + ((ul.M(11.0f) + (tt1Var.getTextHeight() + i6)) - tt1Var.getPaddingTop()));
            if (ttaVar != null) {
                ttaVar.layout(M2, ul.M(10.0f) + i6, ttaVar.getMeasuredWidth() + M2, ul.M(10.0f) + ttaVar.getTextHeight() + i6);
            }
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.layout(ul.M(29.0f) + this.M, ul.M(27.33f) + i6, imageView.getMeasuredWidth() + ul.M(29.0f) + this.M, imageView.getMeasuredHeight() + ul.M(27.33f) + i6);
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.layout(ul.M(19.333f) + this.M, i6 - ul.M(8.0f), imageView2.getMeasuredWidth() + ul.M(19.333f) + this.M, imageView2.getMeasuredHeight() + (i6 - ul.M(8.0f)));
        }
        ImageView imageView3 = this.E;
        if (imageView3 != null) {
            imageView3.layout(ul.M(28.0f) + this.M, ul.M(24.0f) + i6, imageView3.getMeasuredWidth() + ul.M(28.0f) + this.M, imageView3.getMeasuredHeight() + ul.M(24.0f) + i6);
        }
        ImageView imageView4 = this.F;
        if (imageView4 != null) {
            imageView4.layout(ul.M(28.0f) + this.M, ul.M(24.0f) + i6, imageView4.getMeasuredWidth() + ul.M(28.0f) + this.M, imageView4.getMeasuredHeight() + ul.M(24.0f) + i6);
        }
        tt1 tt1Var2 = this.r;
        if (tt1Var2 != null) {
            tt1Var2.layout(M2, M, tt1Var2.getMeasuredWidth() + M2, tt1Var2.getTextHeight() + M);
        } else {
            ao aoVar = this.s;
            if (aoVar != null) {
                aoVar.layout(M2, M, aoVar.getMeasuredWidth() + M2, aoVar.getTextHeight() + M);
            }
        }
        tta ttaVar2 = (tta) this.w.get();
        if (ttaVar2 != null) {
            ttaVar2.layout(M2, M, ttaVar2.getMeasuredWidth() + M2, ttaVar2.getTextHeight() + M);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        float f;
        float f2;
        int size = View.MeasureSpec.getSize(i);
        u92 u92Var = this.e;
        int i4 = 0;
        if (u92Var.getVisibility() == 0) {
            i3 = 54;
        } else {
            i3 = 0;
        }
        int M = size - ul.M(i3 + 16);
        float f3 = this.d;
        u92Var.measure(View.MeasureSpec.makeMeasureSpec(ul.M(f3) - 2, 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(f3) - 2, 1073741824));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(ul.M(32.0f), Integer.MIN_VALUE);
        tt1 tt1Var = this.h;
        tt1Var.measure(makeMeasureSpec, makeMeasureSpec2);
        ao aoVar = this.s;
        tt1 tt1Var2 = this.r;
        if (tt1Var2 != null) {
            tt1Var2.measure(View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ul.M(20.0f), Integer.MIN_VALUE));
        } else if (aoVar != null) {
            aoVar.measure(View.MeasureSpec.makeMeasureSpec(M, 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(20.0f), Integer.MIN_VALUE));
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(ul.M(14.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(14.0f), 1073741824));
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(ul.M(34.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(34.0f), 1073741824));
        }
        ImageView imageView3 = this.E;
        if (imageView3 != null) {
            imageView3.measure(View.MeasureSpec.makeMeasureSpec(ul.M(20.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(20.0f), 1073741824));
        }
        ImageView imageView4 = this.F;
        if (imageView4 != null) {
            imageView4.measure(View.MeasureSpec.makeMeasureSpec(ul.M(20.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(20.0f), 1073741824));
        }
        setMeasuredDimension(size, View.MeasureSpec.getSize(i2));
        int i5 = this.P;
        AtomicReference atomicReference = this.n;
        if (i5 != -1 && i5 != size && i5 > size) {
            this.Q = i5;
            View view = (tta) atomicReference.get();
            if (view != null) {
                removeView(view);
            }
            tta ttaVar = new tta(getContext());
            atomicReference.set(ttaVar);
            int i6 = svb.A8;
            nvb nvbVar = this.e0;
            qwb.W(ttaVar, i6, nvbVar);
            if (this.m0) {
                f = 17.5f;
            } else {
                f = 18.0f;
            }
            ttaVar.setTextSizePx(ul.M(f));
            ttaVar.setGravity(3);
            ttaVar.setTypeface(ul.o());
            ttaVar.setLeftDrawableTopPadding(-ul.M(1.3f));
            ttaVar.i(tt1Var.getRightDrawable());
            ttaVar.j(tt1Var.getRightDrawable2());
            ttaVar.setRightDrawableOutside(tt1Var.getRightDrawableOutside());
            ttaVar.setLeftDrawable(tt1Var.getLeftDrawable());
            ttaVar.l(tt1Var.getText(), false);
            ViewPropertyAnimator duration = ttaVar.animate().alpha(0.0f).setDuration(350L);
            n63 n63Var = n63.h;
            duration.setInterpolator(n63Var).withEndAction(new q92(this, (byte) 0)).start();
            addView(ttaVar);
            AtomicReference atomicReference2 = this.w;
            View view2 = (tta) atomicReference2.get();
            if (view2 != null) {
                removeView(view2);
            }
            tta ttaVar2 = new tta(getContext());
            atomicReference2.set(ttaVar2);
            int i7 = svb.B8;
            qwb.W(ttaVar2, i7, nvbVar);
            ttaVar2.setTag(Integer.valueOf(i7));
            if (this.m0) {
                f2 = 13.5f;
            } else {
                f2 = 14.0f;
            }
            ttaVar2.setTextSizePx(ul.M(f2));
            ttaVar2.setGravity(3);
            if (tt1Var2 != null) {
                ttaVar2.l(tt1Var2.getText(), false);
            } else if (aoVar != null) {
                ttaVar2.l(aoVar.getText(), false);
            }
            ttaVar2.animate().alpha(0.0f).setDuration(350L).setInterpolator(n63Var).withEndAction(new q92(this, (byte) 1)).start();
            addView(ttaVar2);
            setClipChildren(false);
        }
        tta ttaVar3 = (tta) atomicReference.get();
        if (ttaVar3 != null) {
            int i8 = this.Q;
            if (u92Var.getVisibility() == 0) {
                i4 = 54;
            }
            ttaVar3.measure(er8.f(i4 + 16, i8, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ul.M(24.0f), Integer.MIN_VALUE));
        }
        this.P = size;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        z51 z51Var = this.i0;
        q92 q92Var = this.j0;
        if (action == 0 && a()) {
            this.k0 = true;
            z51Var.c(true);
            ul.r(q92Var);
            ul.f3(q92Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.k0) {
            z51Var.c(false);
            this.k0 = false;
            if (isClickable() && motionEvent.getAction() == 1) {
                e(false, false);
            }
            ul.r(q92Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        ImageView imageView;
        int i2;
        if (i == 0 && (imageView = this.x) != null) {
            imageView.setAlpha(f);
            float f3 = 0.85f * f;
            imageView.setScaleX(f3);
            imageView.setScaleY(f3);
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            imageView.setVisibility(i2);
        }
    }

    public void setActionBar(a aVar) {
        this.A0 = aVar;
    }

    public void setChatAvatar(TLRPC.Chat chat) {
        float f;
        uc0 uc0Var = this.J;
        uc0Var.p(chat);
        u92 u92Var = this.e;
        if (u92Var != null) {
            u92Var.g(chat, uc0Var);
            if (se2.c0(chat)) {
                if (chat != null && qh7.s1(uic.t0).O1().J(-chat.id)) {
                    f = 11.0f;
                } else {
                    f = 16.0f;
                }
            } else {
                f = 21.0f;
            }
            u92Var.setRoundRadius(ul.M(f));
        }
    }

    public void setCommunityItemVisible(boolean z) {
        int i;
        ImageView imageView = this.y;
        if (imageView != null) {
            if (z && !this.f) {
                i = 0;
            } else {
                i = 8;
            }
            imageView.setVisibility(i);
        }
    }

    public void setLeftPadding(int i) {
        this.M = i;
    }

    public void setOccupyStatusBar(boolean z) {
        this.L = z;
    }

    public void setOverrideSubtitleColor(Integer num) {
        this.c0 = num;
    }

    @Override
    public void setPressed(boolean z) {
        super.setPressed(z);
        this.i0.c(z);
    }

    public void setRightAvatarPadding(int i) {
        this.N = i;
    }

    public void setStoriesForceState(Integer num) {
        this.c = num;
    }

    public void setSubtitle(CharSequence charSequence) {
        if (this.a0 == null) {
            tt1 tt1Var = this.r;
            if (tt1Var != null) {
                tt1Var.k(charSequence);
            } else {
                ao aoVar = this.s;
                if (aoVar != null) {
                    aoVar.setText(charSequence);
                }
            }
        } else {
            this.a0 = charSequence;
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.o(true);
        }
    }

    public void setTitle(CharSequence charSequence) {
        h(charSequence, false, false, false, false, false, null, false);
    }

    public void setUserAvatar(TLRPC.User user) {
        k(user, false);
    }

    @Override
    public final void updateColors() {
        int i;
        s9b s9bVar = this.O;
        nvb nvbVar = this.e0;
        if (s9bVar != null) {
            s9bVar.b(svb.w0(svb.pa, nvbVar));
        }
        Drawable drawable = this.s0;
        if (drawable != null) {
            int w0 = svb.w0(svb.oi, nvbVar);
            PorterDuffColorFilter porterDuffColorFilter = this.w0;
            if (porterDuffColorFilter == null || w0 != this.y0) {
                this.y0 = w0;
                porterDuffColorFilter = new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY);
                this.w0 = porterDuffColorFilter;
            }
            drawable.setColorFilter(porterDuffColorFilter);
        }
        hm hmVar = this.h0;
        if (hmVar != null) {
            hmVar.k(Integer.valueOf(svb.w0(svb.oi, nvbVar)));
        }
        hm hmVar2 = this.g0;
        if (hmVar2 != null) {
            hmVar2.k(Integer.valueOf(svb.w0(svb.oi, nvbVar)));
        }
        Drawable drawable2 = this.t0;
        if (drawable2 != null) {
            int w02 = svb.w0(svb.oi, nvbVar);
            PorterDuffColorFilter porterDuffColorFilter2 = this.w0;
            if (porterDuffColorFilter2 == null || w02 != this.y0) {
                this.y0 = w02;
                porterDuffColorFilter2 = new PorterDuffColorFilter(w02, PorterDuff.Mode.MULTIPLY);
                this.w0 = porterDuffColorFilter2;
            }
            drawable2.setColorFilter(porterDuffColorFilter2);
        }
        if (this.u0 != null) {
            int w03 = svb.w0(svb.pi, nvbVar);
            PorterDuffColorFilter porterDuffColorFilter3 = this.x0;
            if (porterDuffColorFilter3 == null || w03 != this.z0) {
                this.z0 = w03;
                porterDuffColorFilter3 = new PorterDuffColorFilter(w03, PorterDuff.Mode.MULTIPLY);
                this.x0 = porterDuffColorFilter3;
            }
            this.u0.setColorFilter(porterDuffColorFilter3);
        }
        tt1 tt1Var = this.h;
        if (tt1Var != null) {
            try {
                if (tt1Var.getRightDrawable2() instanceof a1a) {
                    a1a a1aVar = (a1a) tt1Var.getRightDrawable2();
                    if (a1aVar.f == 2) {
                        i = svb.p7;
                    } else {
                        i = svb.B8;
                    }
                    a1aVar.b(svb.w0(i, nvbVar));
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void f() {
    }

    @Override
    public final void J(float f, int i) {
    }
}
