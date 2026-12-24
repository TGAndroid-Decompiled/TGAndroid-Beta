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
public class z92 extends FrameLayout implements nb4, tw7, h0c {
    public a A0;
    public final ImageView E;
    public final ImageView F;
    public final t5c G;
    public final zv1 H;
    public final wdb[] I;
    public final ad0 J;
    public final int K;
    public boolean L;
    public int M;
    public int N;
    public wdb O;
    public int P;
    public int Q;
    public AnimatorSet R;
    public final boolean[] S;
    public final boolean[] T;
    public final boolean U;
    public int V;
    public int W;
    public final mn0 a;
    public CharSequence a0;
    public boolean b;
    public int b0;
    public Integer c;
    public Integer c0;
    public final byte d;
    public final cua d0;
    public final v92 e;
    public final k0c e0;
    public final boolean f;
    public boolean f0;
    public final om g0;
    public final nt1 h;
    public final om h0;
    public final b61 i0;
    public final r92 j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final AtomicReference n;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public String q0;
    public final nt1 r;
    public String r0;
    public final jo s;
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

    public z92(android.content.Context r22, org.telegram.ui.ActionBar.e r23, boolean r24, defpackage.k0c r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z92.<init>(android.content.Context, org.telegram.ui.ActionBar.e, boolean, k0c):void");
    }

    private void setTypingAnimation(boolean z) {
        zv1 zv1Var = this.H;
        nt1 nt1Var = this.r;
        if (nt1Var != null) {
            int i = 0;
            wdb[] wdbVarArr = this.I;
            if (z) {
                try {
                    int intValue = pk7.u1(this.K).F1(zv1Var.a(), zv1Var.t4).intValue();
                    wdb wdbVar = wdbVarArr[intValue];
                    if (wdbVar != null) {
                        k0c k0cVar = this.e0;
                        if (intValue == 5) {
                            nt1Var.g(wdbVar, "**oo**");
                            wdbVarArr[intValue].b(p0c.u0(p0c.ja, k0cVar));
                            nt1Var.setLeftDrawable((Drawable) null);
                        } else {
                            nt1Var.g(null, null);
                            wdbVarArr[intValue].b(p0c.u0(p0c.ja, k0cVar));
                            nt1Var.setLeftDrawable(wdbVarArr[intValue]);
                        }
                        this.O = wdbVarArr[intValue];
                        while (i < wdbVarArr.length) {
                            wdb wdbVar2 = wdbVarArr[i];
                            if (wdbVar2 != null) {
                                if (i == intValue) {
                                    wdbVar2.d();
                                } else {
                                    wdbVar2.e();
                                }
                            }
                            i++;
                        }
                        return;
                    }
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            }
            this.O = null;
            nt1Var.setLeftDrawable((Drawable) null);
            nt1Var.g(null, null);
            while (i < wdbVarArr.length) {
                wdb wdbVar3 = wdbVarArr[i];
                if (wdbVar3 != null) {
                    wdbVar3.e();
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
        zv1 zv1Var = this.H;
        if (zv1Var != null) {
            TLRPC.User i2 = zv1Var.i();
            TLRPC.Chat chat = zv1Var.e;
            if (zv1Var.h4 == 3) {
                long d7 = zv1Var.d7();
                if (d7 >= 0) {
                    user = zv1Var.getMessagesController().Z1(Long.valueOf(d7));
                    chat = null;
                } else {
                    chat = zv1Var.getMessagesController().M0(Long.valueOf(-d7));
                    user = null;
                }
            } else {
                user = i2;
            }
            ad0 ad0Var = this.J;
            v92 v92Var = this.e;
            if (user != null) {
                ad0Var.q(user);
                if (moc.B(user)) {
                    ad0Var.p = 0.8f;
                    ad0Var.f(12);
                    if (v92Var != null) {
                        v92Var.setAnimatedEmojiDrawable(null);
                        v92Var.n(null, null, ad0Var, user);
                    }
                } else if (moc.u(user)) {
                    ad0Var.p = 0.8f;
                    ad0Var.f(21);
                    if (v92Var != null) {
                        v92Var.setAnimatedEmojiDrawable(null);
                        v92Var.n(null, null, ad0Var, user);
                    }
                } else if (moc.D(user) && zv1Var.h4 == 3) {
                    ad0Var.p = 0.8f;
                    ad0Var.f(22);
                    if (v92Var != null) {
                        v92Var.setAnimatedEmojiDrawable(null);
                        v92Var.n(null, null, ad0Var, user);
                    }
                } else if (moc.D(user)) {
                    ad0Var.p = 0.8f;
                    ad0Var.f(1);
                    if (v92Var != null) {
                        v92Var.setAnimatedEmojiDrawable(null);
                        v92Var.n(null, null, ad0Var, user);
                    }
                } else {
                    ad0Var.p = 1.0f;
                    if (v92Var != null) {
                        v92Var.setAnimatedEmojiDrawable(null);
                        v92Var.a.T(user, ad0Var, null, true, 3, false);
                    }
                }
            } else if (bf2.p0(chat)) {
                long c = zv1Var.c();
                int i3 = this.K;
                if (bf2.A(i3, chat, 24) && c != 0) {
                    if (i > 0) {
                        TLRPC.User Z1 = zv1Var.getMessagesController().Z1(Long.valueOf(c));
                        ad0Var.q(Z1);
                        v92Var.setAnimatedEmojiDrawable(null);
                        v92Var.g(Z1, ad0Var);
                    } else {
                        TLRPC.Chat M0 = zv1Var.getMessagesController().M0(Long.valueOf(-c));
                        ad0Var.p(M0);
                        v92Var.setAnimatedEmojiDrawable(null);
                        v92Var.g(M0, ad0Var);
                    }
                } else {
                    v92Var.setAnimatedEmojiDrawable(null);
                    ps4.n(i3, chat, ad0Var, v92Var);
                }
                v92Var.setRoundRadius(bm.M(21.0f));
            } else if (chat != null) {
                ad0Var.p = 1.0f;
                ad0Var.p(chat);
                if (v92Var != null) {
                    v92Var.setAnimatedEmojiDrawable(null);
                    v92Var.g(chat, ad0Var);
                    if (chat.forum) {
                        if (pk7.u1(znc.t0).Q1().J(-chat.id)) {
                            f = 11.0f;
                        } else {
                            f = 16.0f;
                        }
                        M = bm.M(f);
                    } else {
                        M = bm.M(21.0f);
                    }
                    v92Var.setRoundRadius(M);
                }
            }
        }
    }

    public final om c(long j) {
        if (j == 0) {
            return null;
        }
        om omVar = this.h0;
        omVar.j(j, false);
        omVar.k(Integer.valueOf(p0c.u0(p0c.ii, this.e0)));
        int M = bm.M(1.0f);
        omVar.J = 0;
        omVar.K = M;
        return omVar;
    }

    public boolean d() {
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.V1) {
            int connectionState = ConnectionsManager.getInstance(this.K).getConnectionState();
            if (this.W != connectionState) {
                this.W = connectionState;
                l();
            }
        } else if (i == xw7.q4) {
            nt1 nt1Var = this.h;
            if (nt1Var != null) {
                nt1Var.invalidate();
            }
            if (getSubtitleTextView() != null) {
                getSubtitleTextView().invalidate();
            }
            invalidate();
        } else if (i == xw7.m3) {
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
                RectF rectF = bm.P;
                rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                rectF.inset(-bm.M(3.0f), -bm.M(3.0f));
                canvas.saveLayer(rectF, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                if (z) {
                    canvas.drawCircle((imageView.getWidth() / 2.0f) + imageView.getX(), ((imageView.getHeight() / 2.0f) + imageView.getY()) - bm.O(0.33f), imageView.getScaleX() * bm.O(12.0f), p0c.ym);
                }
                if (z2) {
                    canvas.drawCircle((imageView2.getWidth() / 2.0f) + imageView2.getX(), (imageView2.getHeight() / 2.0f) + imageView2.getY(), imageView2.getScaleX() * bm.O(7.66f), p0c.ym);
                }
                canvas.restore();
                return drawChild;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(boolean r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z92.e(boolean, boolean):void");
    }

    public final void g(int i, boolean z) {
        t5c t5cVar = this.G;
        if (t5cVar != null) {
            boolean z2 = this.n0;
            if (i == 0 && !this.U) {
                return;
            }
            mn0 mn0Var = this.a;
            if (!z2) {
                mn0Var.a(true, z);
                t5cVar.b(i);
                return;
            }
            mn0Var.a(false, z);
        }
    }

    public mf0 getAvatarImageView() {
        return this.e;
    }

    public int getLastSubtitleColorKey() {
        return this.b0;
    }

    public int getLeftPadding() {
        return this.M;
    }

    public cua getSharedMediaPreloader() {
        return this.d0;
    }

    public TextPaint getSubtitlePaint() {
        nt1 nt1Var = this.r;
        if (nt1Var != null) {
            return nt1Var.getTextPaint();
        }
        return this.s.getPaint();
    }

    public View getSubtitleTextView() {
        nt1 nt1Var = this.r;
        if (nt1Var != null) {
            return nt1Var;
        }
        jo joVar = this.s;
        if (joVar != null) {
            return joVar;
        }
        return null;
    }

    public ImageView getTimeItem() {
        return this.x;
    }

    public xxa getTitleTextView() {
        return this.h;
    }

    public int getVisualWidth() {
        int M;
        float f = 0.0f;
        nt1 nt1Var = this.h;
        if (nt1Var != null) {
            f = Math.max(0.0f, nt1Var.getExactWidthIncludeDrawables());
        }
        nt1 nt1Var2 = this.r;
        if (nt1Var2 != null) {
            f = Math.max(f, nt1Var2.getExactWidthIncludeDrawables());
        }
        v92 v92Var = this.e;
        if (v92Var != null && v92Var.getVisibility() == 0) {
            M = bm.M(70.0f);
        } else {
            M = bm.M(34.0f);
        }
        return (int) (f + M);
    }

    public final void h(CharSequence charSequence, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, TLRPC.EmojiStatus emojiStatus, boolean z6) {
        int i;
        int i2;
        int i3;
        if (charSequence != null) {
            charSequence = sy3.m(charSequence, this.h.getPaint().getFontMetricsInt(), false, null, 0);
        }
        this.h.k(charSequence);
        this.p0 = false;
        if (!z && !z2 && !z3) {
            if (z4) {
                Drawable mutate = getResources().getDrawable(2131232830).mutate();
                this.t0 = mutate;
                int i4 = p0c.ii;
                k0c k0cVar = this.e0;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                r1c.x(this, mutate, i4, k0cVar, mode);
                Drawable mutate2 = getResources().getDrawable(2131232831).mutate();
                this.u0 = mutate2;
                r1c.x(this, mutate2, p0c.ji, this.e0, mode);
                this.h.j(new jp2(this.t0, this.u0));
                this.o0 = true;
                this.r0 = wi6.M0(2131754734, null);
            } else if (this.h.getRightDrawable2() instanceof s4a) {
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
            if (!(this.h.getRightDrawable2() instanceof s4a) || ((s4a) this.h.getRightDrawable2()).f != i) {
                s4a s4aVar = new s4a(i);
                if (i == 2) {
                    i2 = p0c.j7;
                } else {
                    i2 = p0c.v8;
                }
                s4aVar.b(p0c.u0(i2, this.e0));
                this.h.j(s4aVar);
                if (i == 2) {
                    i3 = 2131744827;
                } else {
                    i3 = 2131745452;
                }
                this.r0 = wi6.M0(i3, null);
                this.o0 = true;
            }
        }
        if (!z5 && qi3.f(emojiStatus) == 0) {
            this.h.i(null);
            this.q0 = null;
        } else {
            if ((this.h.getRightDrawable() instanceof pm) && (((pm) this.h.getRightDrawable()).a instanceof qm)) {
                ((qm) ((pm) this.h.getRightDrawable()).a).o(this.h);
            }
            if (qi3.f(emojiStatus) != 0) {
                this.g0.j(qi3.f(emojiStatus), z6);
            } else if (z5) {
                Drawable mutate3 = org.telegram.messenger.a.b.getDrawable(2131232321).mutate();
                this.s0 = mutate3;
                r1c.x(this, mutate3, p0c.ii, this.e0, PorterDuff.Mode.MULTIPLY);
                this.g0.g(this.s0, z6);
            } else {
                this.g0.g(null, z6);
            }
            this.g0.k(Integer.valueOf(p0c.u0(p0c.ii, this.e0)));
            this.h.i(this.g0);
            this.o0 = false;
            this.q0 = wi6.M0(2131754797, null);
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.o(z6);
        }
    }

    public final void i(int i, int i2) {
        nt1 nt1Var = this.h;
        r1c.q(nt1Var);
        nt1 nt1Var2 = this.r;
        r1c.q(nt1Var2);
        nt1Var.setTextColor(i);
        nt1Var2.setTextColor(i2);
        nt1Var2.setTag(Integer.valueOf(i2));
    }

    public final void j(Drawable drawable, Drawable drawable2) {
        nt1 nt1Var = this.h;
        nt1Var.setLeftDrawable(drawable);
        if (!this.o0 && !this.p0) {
            if (drawable2 != null) {
                this.r0 = wi6.M0(2131747494, null);
            } else {
                this.r0 = null;
            }
            nt1Var.j(drawable2);
        }
        a aVar = this.A0;
        if (aVar != null) {
            aVar.o(true);
        }
    }

    public final void k(TLRPC.User user, boolean z) {
        ad0 ad0Var = this.J;
        ad0Var.q(user);
        boolean B = moc.B(user);
        v92 v92Var = this.e;
        if (B) {
            ad0Var.f(12);
            ad0Var.p = 0.8f;
            if (v92Var != null) {
                v92Var.n(null, null, ad0Var, user);
            }
        } else if (moc.u(user)) {
            ad0Var.f(21);
            ad0Var.p = 0.8f;
            if (v92Var != null) {
                v92Var.n(null, null, ad0Var, user);
            }
        } else if (moc.D(user) && !z) {
            ad0Var.f(1);
            ad0Var.p = 0.8f;
            if (v92Var != null) {
                v92Var.n(null, null, ad0Var, user);
            }
        } else {
            ad0Var.p = 1.0f;
            if (v92Var != null) {
                v92Var.g(user, ad0Var);
            }
        }
    }

    public final void l() {
        String str;
        int i = this.W;
        if (i == 2) {
            str = wi6.M0(2131742685, null);
        } else if (i == 1) {
            str = wi6.M0(2131751765, null);
        } else if (i == 5) {
            str = wi6.M0(2131743287, null);
        } else if (i == 4) {
            str = wi6.M0(2131751763, null);
        } else {
            str = null;
        }
        k0c k0cVar = this.e0;
        jo joVar = this.s;
        nt1 nt1Var = this.r;
        if (str == null) {
            CharSequence charSequence = this.a0;
            if (charSequence != null) {
                if (nt1Var != null) {
                    nt1Var.k(charSequence);
                    this.a0 = null;
                    Integer num = this.c0;
                    if (num != null) {
                        nt1Var.setTextColor(num.intValue());
                    } else {
                        int i2 = this.b0;
                        if (i2 >= 0) {
                            r1c.W(nt1Var, i2, k0cVar);
                            nt1Var.setTag(Integer.valueOf(this.b0));
                        }
                    }
                } else if (joVar != null) {
                    joVar.c(charSequence, !wi6.a0, true);
                    this.a0 = null;
                    Integer num2 = this.c0;
                    if (num2 != null) {
                        joVar.setTextColor(num2.intValue());
                    } else {
                        int i3 = this.b0;
                        if (i3 >= 0) {
                            r1c.U(joVar, i3, k0cVar);
                            joVar.setTag(Integer.valueOf(this.b0));
                        }
                    }
                }
            }
        } else if (nt1Var != null) {
            if (this.a0 == null) {
                this.a0 = nt1Var.getText();
            }
            nt1Var.k(str);
            Integer num3 = this.c0;
            if (num3 != null) {
                nt1Var.setTextColor(num3.intValue());
            } else {
                int i4 = p0c.v8;
                r1c.W(nt1Var, i4, k0cVar);
                nt1Var.setTag(Integer.valueOf(i4));
            }
        } else if (joVar != null) {
            if (this.a0 == null) {
                this.a0 = joVar.getText();
            }
            joVar.c(str, !wi6.a0, true);
            Integer num4 = this.c0;
            if (num4 != null) {
                joVar.setTextColor(num4.intValue());
            } else {
                int i5 = p0c.v8;
                r1c.U(joVar, i5, k0cVar);
                joVar.setTag(Integer.valueOf(i5));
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
        zv1 zv1Var = this.H;
        if (zv1Var != null) {
            this.V = 0;
            TLRPC.ChatFull chatFull = zv1Var.u8;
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
                    TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(chatFull.participants.participants.get(i2).user_id));
                    if (Z1 != null && (userStatus = Z1.status) != null && ((userStatus.expires > currentTime || Z1.id == znc.h(i).e()) && Z1.status.expires > 10000)) {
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
        ArrayList m;
        int i8;
        int i9;
        k0c k0cVar = this.e0;
        boolean[] zArr2 = this.S;
        jo joVar = this.s;
        nt1 nt1Var = this.r;
        nt1 nt1Var2 = this.h;
        int i10 = this.K;
        zv1 zv1Var = this.H;
        if (zv1Var != null) {
            if (zv1Var.h4 == 6) {
                String str = zv1Var.f4.link;
                x51[] x51VarArr = x51.e;
                if (str.startsWith("https://")) {
                    str = str.substring(8);
                }
                setSubtitle(str);
                return;
            }
            TLRPC.User i11 = zv1Var.i();
            TLRPC.Chat chat = zv1Var.e;
            if (moc.D(i11) && zv1Var.h4 == 0 && zv1Var.getMessagesController().H1().c() >= 3 && (this.v0 || pk7.e1().getInt("savedmsgschatshint", 0) < 3)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (((moc.D(i11) && !z2) || moc.B(i11) || ((i11 != null && i11.id == 489000) || ((i = zv1Var.h4) != 0 && i != 8))) && zv1Var.h4 != 3) {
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
                    pk7.e1().edit().putInt("savedmsgschatshint", pk7.e1().getInt("savedmsgschatshint", i9) + 1).apply();
                    this.v0 = true;
                }
            }
            CharSequence E1 = pk7.u1(i10).E1(zv1Var.a(), zv1Var.t4, false);
            CharSequence charSequence = "";
            if (E1 != null) {
                E1 = TextUtils.replace(E1, new String[]{"..."}, new String[]{""});
            }
            Property property = View.ALPHA;
            Property property2 = View.TRANSLATION_Y;
            boolean z5 = z2;
            if (E1 != null && E1.length() != 0 && (!bf2.T(chat) || chat.megagroup)) {
                if (zv1Var.i8() && nt1Var2.getTag() != null) {
                    nt1Var2.setTag(null);
                    getSubtitleTextView().setVisibility(0);
                    AnimatorSet animatorSet = this.R;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        this.R = null;
                    }
                    if (z) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.R = animatorSet2;
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(nt1Var2, property2, 0.0f), ObjectAnimator.ofFloat(getSubtitleTextView(), property, 1.0f));
                        this.R.addListener(new y92(this, (byte) 1));
                        this.R.setDuration(180L);
                        this.R.start();
                    } else {
                        nt1Var2.setTranslationY(0.0f);
                        getSubtitleTextView().setAlpha(1.0f);
                    }
                }
                Integer F1 = pk7.u1(i10).F1(zv1Var.a(), zv1Var.t4);
                if (F1 != null && F1.intValue() == 5) {
                    charSequence = sy3.m(E1, getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                } else {
                    charSequence = E1;
                }
                setTypingAnimation(true);
                z4 = true;
            } else if (zv1Var.i8() && !zv1Var.y4) {
                if (nt1Var2.getTag() == null) {
                    nt1Var2.setTag(1);
                    AnimatorSet animatorSet3 = this.R;
                    if (animatorSet3 != null) {
                        animatorSet3.cancel();
                        this.R = null;
                    }
                    if (z) {
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        this.R = animatorSet4;
                        animatorSet4.playTogether(ObjectAnimator.ofFloat(nt1Var2, property2, bm.M(9.7f)), ObjectAnimator.ofFloat(getSubtitleTextView(), property, 0.0f));
                        this.R.addListener(new y92(this, (byte) 0));
                        this.R.setDuration(180L);
                        this.R.start();
                        return;
                    }
                    nt1Var2.setTranslationY(bm.M(9.7f));
                    getSubtitleTextView().setAlpha(0.0f);
                    getSubtitleTextView().setVisibility(4);
                    return;
                }
                return;
            } else {
                setTypingAnimation(false);
                int i12 = zv1Var.h4;
                if (i12 == 8) {
                    if (zv1Var.j4) {
                        charSequence = wi6.M0(2131752175, null);
                        z4 = false;
                    } else {
                        if (zv1Var.c() == 0) {
                            sbc sbcVar = zv1Var.getMessagesController().j4;
                            long j = -zv1Var.a();
                            if (sbcVar.f(j) && (m = sbcVar.m(j)) != null) {
                                i7 = m.size();
                            } else {
                                i7 = 0;
                            }
                            if (i7 > 0) {
                                G = wi6.H(',', "Chats", i7);
                            } else {
                                G = wi6.M0(2131752175, null);
                            }
                        } else {
                            TLRPC.TL_forumTopic g = pk7.u1(i10).j4.g(chat.id, zv1Var.c());
                            if (g != null) {
                                i6 = g.totalMessagesCount;
                            } else {
                                i6 = 0;
                            }
                            if (i6 > 0) {
                                G = wi6.G(i6, "messages", Integer.valueOf(i6));
                            } else {
                                G = wi6.a0(null, null, 2131743489, ps4.i(i10, chat, false));
                            }
                        }
                        charSequence = G;
                        z4 = false;
                    }
                } else {
                    if (i12 == 3) {
                        h4a H1 = zv1Var.getMessagesController().H1();
                        long d7 = zv1Var.d7();
                        ArrayList arrayList = H1.j;
                        int i13 = 0;
                        while (true) {
                            if (i13 < arrayList.size()) {
                                g4a g4aVar = (g4a) arrayList.get(i13);
                                if (g4aVar.a == d7) {
                                    i5 = g4aVar.e;
                                    break;
                                }
                                i13++;
                            } else {
                                i5 = 0;
                                break;
                            }
                        }
                        charSequence = wi6.G(Math.max(1, i5), "SavedMessagesCount", new Object[0]);
                    } else {
                        if (zv1Var.y4 && chat != null) {
                            TLRPC.TL_forumTopic g2 = pk7.u1(i10).j4.g(chat.id, zv1Var.c());
                            if (g2 != null) {
                                i3 = 1;
                                i4 = g2.totalMessagesCount - 1;
                            } else {
                                i3 = 1;
                                i4 = 0;
                            }
                            if (i4 > 0) {
                                Object[] objArr = new Object[i3];
                                objArr[0] = Integer.valueOf(i4);
                                G = wi6.G(i4, "messages", objArr);
                            } else {
                                Object[] objArr2 = new Object[i3];
                                objArr2[0] = chat.title;
                                G = wi6.a0(null, null, 2131743489, objArr2);
                            }
                        } else if (chat != null) {
                            TLRPC.ChatFull chatFull = zv1Var.u8;
                            int i14 = this.V;
                            if (bf2.T(chat)) {
                                if (chatFull != null && (i2 = chatFull.participants_count) != 0) {
                                    if (chat.megagroup) {
                                        if (i14 > 1) {
                                            G = ho4.x(wi6.G(i2, "Members", new Object[0]), ", ", wi6.G(Math.min(i14, chatFull.participants_count), "OnlineCount", new Object[0]));
                                        } else {
                                            G = wi6.G(i2, "Members", new Object[0]);
                                        }
                                    } else {
                                        int[] iArr = new int[1];
                                        boolean E12 = bm.E1();
                                        int i15 = chatFull.participants_count;
                                        if (E12) {
                                            iArr[0] = i15;
                                            S = String.valueOf(i15);
                                        } else {
                                            S = wi6.S(iArr, i15);
                                        }
                                        if (chat.megagroup) {
                                            G = wi6.G(iArr[0], "Members", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                        } else {
                                            G = wi6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                        }
                                    }
                                } else if (chat.megagroup) {
                                    if (chatFull == null) {
                                        G = wi6.M0(2131748448, null).toLowerCase();
                                    } else if (chat.has_geo) {
                                        G = wi6.M0(2131748311, null).toLowerCase();
                                    } else if (bf2.t0(chat)) {
                                        G = wi6.M0(2131748307, null).toLowerCase();
                                    } else {
                                        G = wi6.M0(2131748310, null).toLowerCase();
                                    }
                                } else if (bf2.t0(chat)) {
                                    G = wi6.M0(2131752279, null).toLowerCase();
                                } else {
                                    G = wi6.M0(2131752290, null).toLowerCase();
                                }
                            } else if (bf2.k0(chat)) {
                                G = wi6.M0(2131742203, null);
                            } else if (bf2.l0(chat)) {
                                G = wi6.M0(2131742209, null);
                            } else {
                                int i16 = chat.participants_count;
                                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                                    i16 = chatParticipants.participants.size();
                                }
                                if (i14 > 1 && i16 != 0) {
                                    G = ho4.x(wi6.G(i16, "Members", new Object[0]), ", ", wi6.G(i14, "OnlineCount", new Object[0]));
                                } else {
                                    G = wi6.G(i16, "Members", new Object[0]);
                                }
                            }
                        } else {
                            if (i11 != null) {
                                TLRPC.User Z1 = pk7.u1(i10).Z1(Long.valueOf(i11.id));
                                if (Z1 != null) {
                                    i11 = Z1;
                                }
                                if (!moc.B(i11)) {
                                    long j2 = i11.id;
                                    if (j2 != 489000) {
                                        if (j2 == znc.h(i10).e()) {
                                            charSequence = z5 ? bm.H2(wi6.M0(2131745482, null), false) : wi6.M0(2131752145, null);
                                        } else {
                                            long j3 = i11.id;
                                            if (j3 != 333000 && j3 != 777000 && j3 != 42777) {
                                                if (pk7.L2(i11)) {
                                                    charSequence = wi6.M0(2131743802, null);
                                                } else if (i11.bot) {
                                                    int i17 = i11.bot_active_users;
                                                    charSequence = i17 != 0 ? wi6.H(',', "BotUsers", i17) : moc.e(i11);
                                                } else {
                                                    zArr2[0] = false;
                                                    if (this.f0) {
                                                        zArr = this.T;
                                                    } else {
                                                        zArr = null;
                                                    }
                                                    charSequence = wi6.d0(i10, i11, zArr2, zArr);
                                                    z4 = zArr2[0];
                                                }
                                            } else {
                                                z3 = false;
                                                charSequence = wi6.M0(2131745145, null);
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
                i8 = p0c.ja;
            } else {
                i8 = p0c.v8;
            }
            this.b0 = i8;
            if (this.a0 == null) {
                if (nt1Var != null) {
                    nt1Var.k(charSequence);
                    Integer num = this.c0;
                    if (num == null) {
                        r1c.W(nt1Var, this.b0, k0cVar);
                        nt1Var.setTag(Integer.valueOf(this.b0));
                    } else {
                        nt1Var.setTextColor(num.intValue());
                    }
                } else {
                    joVar.c(charSequence, z, true);
                    Integer num2 = this.c0;
                    if (num2 == null) {
                        r1c.U(joVar, this.b0, k0cVar);
                        joVar.setTag(Integer.valueOf(this.b0));
                    } else {
                        joVar.setTextColor(num2.intValue());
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
        zv1 zv1Var = this.H;
        if (zv1Var != null) {
            int i = this.K;
            xw7.f(i).b(this, xw7.V1);
            xw7.e().b(this, xw7.q4);
            if (zv1Var.h4 == 3) {
                xw7.f(i).b(this, xw7.m3);
            }
            this.W = ConnectionsManager.getInstance(i).getConnectionState();
            l();
        }
        om omVar = this.g0;
        if (omVar != null) {
            omVar.a();
        }
        om omVar2 = this.h0;
        if (omVar2 != null) {
            omVar2.a();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        zv1 zv1Var = this.H;
        if (zv1Var != null) {
            int i = this.K;
            xw7.f(i).n(this, xw7.V1);
            xw7.e().n(this, xw7.q4);
            if (zv1Var.h4 == 3) {
                xw7.f(i).n(this, xw7.m3);
            }
        }
        om omVar = this.g0;
        if (omVar != null) {
            omVar.b();
        }
        om omVar2 = this.h0;
        if (omVar2 != null) {
            omVar2.b();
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
        nt1 nt1Var = this.r;
        if (nt1Var != null) {
            sb.append(nt1Var.getText());
        } else {
            jo joVar = this.s;
            if (joVar != null) {
                sb.append(joVar.getText());
            }
        }
        accessibilityNodeInfo.setContentDescription(sb);
        if (accessibilityNodeInfo.isClickable()) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, wi6.M0(2131747379, null)));
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        float f;
        float f2;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        v92 v92Var = this.e;
        int measuredHeight = ((currentActionBarHeight - v92Var.getMeasuredHeight()) - 2) / 2;
        if (this.L) {
            i5 = bm.m;
        } else {
            i5 = 0;
        }
        int i6 = measuredHeight + i5;
        if (this.m0) {
            f = 23.66f;
        } else {
            f = 24.0f;
        }
        int M = bm.M(f) + i6;
        int i7 = this.M + 1;
        int i8 = i6 + 1;
        v92Var.layout(i7, i8, v92Var.getMeasuredWidth() + i7, v92Var.getMeasuredHeight() + i8);
        int i9 = this.M;
        int visibility = v92Var.getVisibility();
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
        int M2 = i9 + bm.M(f2) + this.N;
        xxa xxaVar = (xxa) this.n.get();
        int visibility2 = getSubtitleTextView().getVisibility();
        nt1 nt1Var = this.h;
        if (visibility2 != 8) {
            nt1Var.layout(M2, (bm.M(1.66f) + i6) - nt1Var.getPaddingTop(), nt1Var.getMeasuredWidth() + M2, nt1Var.getPaddingBottom() + ((bm.M(1.66f) + (nt1Var.getTextHeight() + i6)) - nt1Var.getPaddingTop()));
            if (xxaVar != null) {
                xxaVar.layout(M2, bm.M(1.66f) + i6, xxaVar.getMeasuredWidth() + M2, bm.M(1.66f) + xxaVar.getTextHeight() + i6);
            }
        } else {
            nt1Var.layout(M2, (bm.M(11.0f) + i6) - nt1Var.getPaddingTop(), nt1Var.getMeasuredWidth() + M2, nt1Var.getPaddingBottom() + ((bm.M(11.0f) + (nt1Var.getTextHeight() + i6)) - nt1Var.getPaddingTop()));
            if (xxaVar != null) {
                xxaVar.layout(M2, bm.M(10.0f) + i6, xxaVar.getMeasuredWidth() + M2, bm.M(10.0f) + xxaVar.getTextHeight() + i6);
            }
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.layout(bm.M(29.0f) + this.M, bm.M(27.33f) + i6, imageView.getMeasuredWidth() + bm.M(29.0f) + this.M, imageView.getMeasuredHeight() + bm.M(27.33f) + i6);
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.layout(bm.M(19.333f) + this.M, i6 - bm.M(8.0f), imageView2.getMeasuredWidth() + bm.M(19.333f) + this.M, imageView2.getMeasuredHeight() + (i6 - bm.M(8.0f)));
        }
        ImageView imageView3 = this.E;
        if (imageView3 != null) {
            imageView3.layout(bm.M(28.0f) + this.M, bm.M(24.0f) + i6, imageView3.getMeasuredWidth() + bm.M(28.0f) + this.M, imageView3.getMeasuredHeight() + bm.M(24.0f) + i6);
        }
        ImageView imageView4 = this.F;
        if (imageView4 != null) {
            imageView4.layout(bm.M(28.0f) + this.M, bm.M(24.0f) + i6, imageView4.getMeasuredWidth() + bm.M(28.0f) + this.M, imageView4.getMeasuredHeight() + bm.M(24.0f) + i6);
        }
        nt1 nt1Var2 = this.r;
        if (nt1Var2 != null) {
            nt1Var2.layout(M2, M, nt1Var2.getMeasuredWidth() + M2, nt1Var2.getTextHeight() + M);
        } else {
            jo joVar = this.s;
            if (joVar != null) {
                joVar.layout(M2, M, joVar.getMeasuredWidth() + M2, joVar.getTextHeight() + M);
            }
        }
        xxa xxaVar2 = (xxa) this.w.get();
        if (xxaVar2 != null) {
            xxaVar2.layout(M2, M, xxaVar2.getMeasuredWidth() + M2, xxaVar2.getTextHeight() + M);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        float f;
        float f2;
        int size = View.MeasureSpec.getSize(i);
        v92 v92Var = this.e;
        int i4 = 0;
        if (v92Var.getVisibility() == 0) {
            i3 = 54;
        } else {
            i3 = 0;
        }
        int M = size - bm.M(i3 + 16);
        float f3 = this.d;
        v92Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(f3) - 2, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(f3) - 2, 1073741824));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), Integer.MIN_VALUE);
        nt1 nt1Var = this.h;
        nt1Var.measure(makeMeasureSpec, makeMeasureSpec2);
        jo joVar = this.s;
        nt1 nt1Var2 = this.r;
        if (nt1Var2 != null) {
            nt1Var2.measure(View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), Integer.MIN_VALUE));
        } else if (joVar != null) {
            joVar.measure(View.MeasureSpec.makeMeasureSpec(M, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), Integer.MIN_VALUE));
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(bm.M(14.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(14.0f), 1073741824));
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(bm.M(34.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(34.0f), 1073741824));
        }
        ImageView imageView3 = this.E;
        if (imageView3 != null) {
            imageView3.measure(View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), 1073741824));
        }
        ImageView imageView4 = this.F;
        if (imageView4 != null) {
            imageView4.measure(View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), 1073741824));
        }
        setMeasuredDimension(size, View.MeasureSpec.getSize(i2));
        int i5 = this.P;
        AtomicReference atomicReference = this.n;
        if (i5 != -1 && i5 != size && i5 > size) {
            this.Q = i5;
            View view = (xxa) atomicReference.get();
            if (view != null) {
                removeView(view);
            }
            xxa xxaVar = new xxa(getContext());
            atomicReference.set(xxaVar);
            int i6 = p0c.u8;
            k0c k0cVar = this.e0;
            r1c.W(xxaVar, i6, k0cVar);
            if (this.m0) {
                f = 17.5f;
            } else {
                f = 18.0f;
            }
            xxaVar.setTextSizePx(bm.M(f));
            xxaVar.setGravity(3);
            xxaVar.setTypeface(bm.o());
            xxaVar.setLeftDrawableTopPadding(-bm.M(1.3f));
            xxaVar.i(nt1Var.getRightDrawable());
            xxaVar.j(nt1Var.getRightDrawable2());
            xxaVar.setRightDrawableOutside(nt1Var.getRightDrawableOutside());
            xxaVar.setLeftDrawable(nt1Var.getLeftDrawable());
            xxaVar.l(nt1Var.getText(), false);
            ViewPropertyAnimator duration = xxaVar.animate().alpha(0.0f).setDuration(350L);
            a73 a73Var = a73.h;
            duration.setInterpolator(a73Var).withEndAction(new r92(this, (byte) 0)).start();
            addView(xxaVar);
            AtomicReference atomicReference2 = this.w;
            View view2 = (xxa) atomicReference2.get();
            if (view2 != null) {
                removeView(view2);
            }
            xxa xxaVar2 = new xxa(getContext());
            atomicReference2.set(xxaVar2);
            int i7 = p0c.v8;
            r1c.W(xxaVar2, i7, k0cVar);
            xxaVar2.setTag(Integer.valueOf(i7));
            if (this.m0) {
                f2 = 13.5f;
            } else {
                f2 = 14.0f;
            }
            xxaVar2.setTextSizePx(bm.M(f2));
            xxaVar2.setGravity(3);
            if (nt1Var2 != null) {
                xxaVar2.l(nt1Var2.getText(), false);
            } else if (joVar != null) {
                xxaVar2.l(joVar.getText(), false);
            }
            xxaVar2.animate().alpha(0.0f).setDuration(350L).setInterpolator(a73Var).withEndAction(new r92(this, (byte) 1)).start();
            addView(xxaVar2);
            setClipChildren(false);
        }
        xxa xxaVar3 = (xxa) atomicReference.get();
        if (xxaVar3 != null) {
            int i8 = this.Q;
            if (v92Var.getVisibility() == 0) {
                i4 = 54;
            }
            xxaVar3.measure(vu8.g(i4 + 16, i8, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(24.0f), Integer.MIN_VALUE));
        }
        this.P = size;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        b61 b61Var = this.i0;
        r92 r92Var = this.j0;
        if (action == 0 && a()) {
            this.k0 = true;
            b61Var.c(true);
            bm.r(r92Var);
            bm.h3(r92Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.k0) {
            b61Var.c(false);
            this.k0 = false;
            if (isClickable() && motionEvent.getAction() == 1) {
                e(false, false);
            }
            bm.r(r92Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setActionBar(a aVar) {
        this.A0 = aVar;
    }

    public void setChatAvatar(TLRPC.Chat chat) {
        float f;
        ad0 ad0Var = this.J;
        ad0Var.p(chat);
        v92 v92Var = this.e;
        if (v92Var != null) {
            v92Var.g(chat, ad0Var);
            if (bf2.c0(chat)) {
                if (chat != null && pk7.u1(znc.t0).Q1().J(-chat.id)) {
                    f = 11.0f;
                } else {
                    f = 16.0f;
                }
            } else {
                f = 21.0f;
            }
            v92Var.setRoundRadius(bm.M(f));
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
            nt1 nt1Var = this.r;
            if (nt1Var != null) {
                nt1Var.k(charSequence);
            } else {
                jo joVar = this.s;
                if (joVar != null) {
                    joVar.setText(charSequence);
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
        wdb wdbVar = this.O;
        k0c k0cVar = this.e0;
        if (wdbVar != null) {
            wdbVar.b(p0c.u0(p0c.ja, k0cVar));
        }
        Drawable drawable = this.s0;
        if (drawable != null) {
            int u0 = p0c.u0(p0c.ii, k0cVar);
            PorterDuffColorFilter porterDuffColorFilter = this.w0;
            if (porterDuffColorFilter == null || u0 != this.y0) {
                this.y0 = u0;
                porterDuffColorFilter = new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY);
                this.w0 = porterDuffColorFilter;
            }
            drawable.setColorFilter(porterDuffColorFilter);
        }
        om omVar = this.h0;
        if (omVar != null) {
            omVar.k(Integer.valueOf(p0c.u0(p0c.ii, k0cVar)));
        }
        om omVar2 = this.g0;
        if (omVar2 != null) {
            omVar2.k(Integer.valueOf(p0c.u0(p0c.ii, k0cVar)));
        }
        Drawable drawable2 = this.t0;
        if (drawable2 != null) {
            int u02 = p0c.u0(p0c.ii, k0cVar);
            PorterDuffColorFilter porterDuffColorFilter2 = this.w0;
            if (porterDuffColorFilter2 == null || u02 != this.y0) {
                this.y0 = u02;
                porterDuffColorFilter2 = new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY);
                this.w0 = porterDuffColorFilter2;
            }
            drawable2.setColorFilter(porterDuffColorFilter2);
        }
        if (this.u0 != null) {
            int u03 = p0c.u0(p0c.ji, k0cVar);
            PorterDuffColorFilter porterDuffColorFilter3 = this.x0;
            if (porterDuffColorFilter3 == null || u03 != this.z0) {
                this.z0 = u03;
                porterDuffColorFilter3 = new PorterDuffColorFilter(u03, PorterDuff.Mode.MULTIPLY);
                this.x0 = porterDuffColorFilter3;
            }
            this.u0.setColorFilter(porterDuffColorFilter3);
        }
        nt1 nt1Var = this.h;
        if (nt1Var != null) {
            try {
                if (nt1Var.getRightDrawable2() instanceof s4a) {
                    s4a s4aVar = (s4a) nt1Var.getRightDrawable2();
                    if (s4aVar.f == 2) {
                        i = p0c.j7;
                    } else {
                        i = p0c.v8;
                    }
                    s4aVar.b(p0c.u0(i, k0cVar));
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
        invalidate();
    }

    @Override
    public final void y(int i, float f, float f2, ob4 ob4Var) {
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

    public void f() {
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void o0(float f, int i) {
    }
}
