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
public class wb2 extends FrameLayout implements ag4, a38, hrd {
    public PorterDuffColorFilter A0;
    public int B0;
    public int C0;
    public a D0;
    public final ImageView H;
    public final ImageView I;
    public final vwd J;
    public final rx1 K;
    public final llb[] L;
    public final je0 M;
    public final int N;
    public boolean O;
    public int P;
    public int Q;
    public llb R;
    public int S;
    public int T;
    public AnimatorSet U;
    public final boolean[] V;
    public final boolean[] W;
    public final bp0 a;
    public final boolean a0;
    public boolean b;
    public int b0;
    public Integer c;
    public int c0;
    public final byte d;
    public CharSequence d0;
    public final sb2 e;
    public int e0;
    public final boolean f;
    public Integer f0;
    public final k1b g0;
    public final dv1 h;
    public final krd h0;
    public boolean i0;
    public final nn j0;
    public final nn k0;
    public final p71 l0;
    public final ob2 m0;
    public final AtomicReference n;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public boolean q0;
    public final dv1 r;
    public boolean r0;
    public final ip s;
    public boolean s0;
    public String t0;
    public String u0;
    public Drawable v0;
    public final AtomicReference w;
    public Drawable w0;
    public final ImageView x;
    public Drawable x0;
    public final ImageView y;
    public boolean y0;
    public PorterDuffColorFilter z0;

    public wb2(android.content.Context r22, org.telegram.ui.ActionBar.e r23, boolean r24, defpackage.krd r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wb2.<init>(android.content.Context, org.telegram.ui.ActionBar.e, boolean, krd):void");
    }

    private void setTypingAnimation(boolean z) {
        rx1 rx1Var = this.K;
        dv1 dv1Var = this.r;
        if (dv1Var != null) {
            int i = 0;
            llb[] llbVarArr = this.L;
            if (z) {
                try {
                    int intValue = kq7.w1(this.N).H1(rx1Var.a(), rx1Var.w4).intValue();
                    llb llbVar = llbVarArr[intValue];
                    if (llbVar != null) {
                        krd krdVar = this.h0;
                        if (intValue == 5) {
                            dv1Var.g(llbVar, "**oo**");
                            llbVarArr[intValue].b(ord.u0(ord.ja, krdVar));
                            dv1Var.setLeftDrawable((Drawable) null);
                        } else {
                            dv1Var.g(null, null);
                            llbVarArr[intValue].b(ord.u0(ord.ja, krdVar));
                            dv1Var.setLeftDrawable(llbVarArr[intValue]);
                        }
                        this.R = llbVarArr[intValue];
                        while (i < llbVarArr.length) {
                            llb llbVar2 = llbVarArr[i];
                            if (llbVar2 != null) {
                                if (i == intValue) {
                                    llbVar2.d();
                                } else {
                                    llbVar2.e();
                                }
                            }
                            i++;
                        }
                        return;
                    }
                    return;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            }
            this.R = null;
            dv1Var.setLeftDrawable((Drawable) null);
            dv1Var.g(null, null);
            while (i < llbVarArr.length) {
                llb llbVar3 = llbVarArr[i];
                if (llbVar3 != null) {
                    llbVar3.e();
                }
                i++;
            }
        }
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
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

    public boolean a() {
        return false;
    }

    public final void b() {
        TLRPC.User user;
        int M;
        float f;
        int i;
        rx1 rx1Var = this.K;
        if (rx1Var != null) {
            TLRPC.User j = rx1Var.j();
            TLRPC.Chat chat = rx1Var.e;
            if (rx1Var.k4 == 3) {
                long o7 = rx1Var.o7();
                if (o7 >= 0) {
                    user = rx1Var.getMessagesController().b2(Long.valueOf(o7));
                    chat = null;
                } else {
                    chat = rx1Var.getMessagesController().O0(Long.valueOf(-o7));
                    user = null;
                }
            } else {
                user = j;
            }
            je0 je0Var = this.M;
            sb2 sb2Var = this.e;
            if (user != null) {
                je0Var.q(user);
                if (zfe.B(user)) {
                    je0Var.p = 0.8f;
                    je0Var.f(12);
                    if (sb2Var != null) {
                        sb2Var.setAnimatedEmojiDrawable(null);
                        sb2Var.m(null, null, je0Var, user);
                    }
                } else if (zfe.u(user)) {
                    je0Var.p = 0.8f;
                    je0Var.f(21);
                    if (sb2Var != null) {
                        sb2Var.setAnimatedEmojiDrawable(null);
                        sb2Var.m(null, null, je0Var, user);
                    }
                } else if (zfe.D(user) && rx1Var.k4 == 3) {
                    je0Var.p = 0.8f;
                    je0Var.f(22);
                    if (sb2Var != null) {
                        sb2Var.setAnimatedEmojiDrawable(null);
                        sb2Var.m(null, null, je0Var, user);
                    }
                } else if (zfe.D(user)) {
                    je0Var.p = 0.8f;
                    je0Var.f(1);
                    if (sb2Var != null) {
                        sb2Var.setAnimatedEmojiDrawable(null);
                        sb2Var.m(null, null, je0Var, user);
                    }
                } else {
                    je0Var.p = 1.0f;
                    if (sb2Var != null) {
                        sb2Var.setAnimatedEmojiDrawable(null);
                        sb2Var.a.U(user, je0Var, null, true, 3, false);
                    }
                }
            } else if (yg2.p0(chat)) {
                long c = rx1Var.c();
                int i2 = this.N;
                if (yg2.A(i2, chat, 24) && c != 0) {
                    if (i > 0) {
                        TLRPC.User b2 = rx1Var.getMessagesController().b2(Long.valueOf(c));
                        je0Var.q(b2);
                        sb2Var.setAnimatedEmojiDrawable(null);
                        sb2Var.g(b2, je0Var);
                    } else {
                        TLRPC.Chat O0 = rx1Var.getMessagesController().O0(Long.valueOf(-c));
                        je0Var.p(O0);
                        sb2Var.setAnimatedEmojiDrawable(null);
                        sb2Var.g(O0, je0Var);
                    }
                } else {
                    sb2Var.setAnimatedEmojiDrawable(null);
                    jx4.n(i2, chat, je0Var, sb2Var);
                }
                sb2Var.setRoundRadius(an.M(21.0f));
            } else if (chat != null) {
                je0Var.p = 1.0f;
                je0Var.p(chat);
                if (sb2Var != null) {
                    sb2Var.setAnimatedEmojiDrawable(null);
                    sb2Var.g(chat, je0Var);
                    if (chat.forum) {
                        if (kq7.w1(mfe.w0).S1().J(-chat.id)) {
                            f = 11.0f;
                        } else {
                            f = 16.0f;
                        }
                        M = an.M(f);
                    } else {
                        M = an.M(21.0f);
                    }
                    sb2Var.setRoundRadius(M);
                }
            }
        }
    }

    public final nn c(long j) {
        if (j == 0) {
            return null;
        }
        nn nnVar = this.k0;
        nnVar.j(j, false);
        nnVar.k(Integer.valueOf(ord.u0(ord.ii, this.h0)));
        int M = an.M(1.0f);
        nnVar.M = 0;
        nnVar.N = M;
        return nnVar;
    }

    public boolean d() {
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.V1) {
            int connectionState = ConnectionsManager.getInstance(this.N).getConnectionState();
            if (this.c0 != connectionState) {
                this.c0 = connectionState;
                l();
            }
        } else if (i == e38.r4) {
            dv1 dv1Var = this.h;
            if (dv1Var != null) {
                dv1Var.invalidate();
            }
            if (getSubtitleTextView() != null) {
                getSubtitleTextView().invalidate();
            }
            invalidate();
        } else if (i == e38.m3) {
            n(true);
        }
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        canvas.save();
        float a = this.l0.a(0.02f);
        canvas.scale(a, a, getPivotX(), getHeight() - (a.getCurrentActionBarHeight() / 2.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.o0) {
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
                RectF rectF = an.P;
                rectF.set(view.getX(), view.getY(), view.getX() + view.getWidth(), view.getY() + view.getHeight());
                rectF.inset(-an.M(3.0f), -an.M(3.0f));
                canvas.saveLayer(rectF, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                if (z) {
                    canvas.drawCircle((imageView.getWidth() / 2.0f) + imageView.getX(), ((imageView.getHeight() / 2.0f) + imageView.getY()) - an.O(0.33f), imageView.getScaleX() * an.O(12.0f), ord.ym);
                }
                if (z2) {
                    canvas.drawCircle((imageView2.getWidth() / 2.0f) + imageView2.getX(), (imageView2.getHeight() / 2.0f) + imageView2.getY(), imageView2.getScaleX() * an.O(7.66f), ord.ym);
                }
                canvas.restore();
                return drawChild;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e(boolean r19, boolean r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wb2.e(boolean, boolean):void");
    }

    public final void g(int i, boolean z) {
        vwd vwdVar = this.J;
        if (vwdVar != null) {
            boolean z2 = this.q0;
            if (i == 0 && !this.a0) {
                return;
            }
            bp0 bp0Var = this.a;
            if (!z2) {
                bp0Var.a(true, z);
                vwdVar.b(i);
                return;
            }
            bp0Var.a(false, z);
        }
    }

    public vg0 getAvatarImageView() {
        return this.e;
    }

    public int getLastSubtitleColorKey() {
        return this.e0;
    }

    public int getLeftPadding() {
        return this.P;
    }

    public k1b getSharedMediaPreloader() {
        return this.g0;
    }

    public TextPaint getSubtitlePaint() {
        dv1 dv1Var = this.r;
        if (dv1Var != null) {
            return dv1Var.getTextPaint();
        }
        return this.s.getPaint();
    }

    public View getSubtitleTextView() {
        dv1 dv1Var = this.r;
        if (dv1Var != null) {
            return dv1Var;
        }
        ip ipVar = this.s;
        if (ipVar != null) {
            return ipVar;
        }
        return null;
    }

    public ImageView getTimeItem() {
        return this.x;
    }

    public i5b getTitleTextView() {
        return this.h;
    }

    public int getVisualWidth() {
        int M;
        float f = 0.0f;
        dv1 dv1Var = this.h;
        if (dv1Var != null) {
            f = Math.max(0.0f, dv1Var.getExactWidthIncludeDrawables());
        }
        dv1 dv1Var2 = this.r;
        if (dv1Var2 != null) {
            f = Math.max(f, dv1Var2.getExactWidthIncludeDrawables());
        }
        sb2 sb2Var = this.e;
        if (sb2Var != null && sb2Var.getVisibility() == 0) {
            M = an.M(70.0f);
        } else {
            M = an.M(34.0f);
        }
        return (int) (f + M);
    }

    public final void h(CharSequence charSequence, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, TLRPC.EmojiStatus emojiStatus, boolean z6) {
        int i;
        int i2;
        int i3;
        if (charSequence != null) {
            charSequence = p24.m(charSequence, this.h.getPaint().getFontMetricsInt(), false, null, 0);
        }
        this.h.k(charSequence);
        this.s0 = false;
        if (!z && !z2 && !z3) {
            if (z4) {
                Drawable mutate = getResources().getDrawable(2131232831).mutate();
                this.w0 = mutate;
                int i4 = ord.ii;
                krd krdVar = this.h0;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                qsd.x(this, mutate, i4, krdVar, mode);
                Drawable mutate2 = getResources().getDrawable(2131232832).mutate();
                this.x0 = mutate2;
                qsd.x(this, mutate2, ord.ji, this.h0, mode);
                this.h.j(new kr2(this.w0, this.x0));
                this.r0 = true;
                this.u0 = qo6.M0(2131754734, null);
            } else if (this.h.getRightDrawable2() instanceof uba) {
                this.h.j(null);
                this.r0 = false;
                this.u0 = null;
            }
        } else {
            this.s0 = true;
            if (z) {
                i = 0;
            } else if (z2) {
                i = 1;
            } else {
                i = 2;
            }
            if (!(this.h.getRightDrawable2() instanceof uba) || ((uba) this.h.getRightDrawable2()).f != i) {
                uba ubaVar = new uba(i);
                if (i == 2) {
                    i2 = ord.j7;
                } else {
                    i2 = ord.v8;
                }
                ubaVar.b(ord.u0(i2, this.h0));
                this.h.j(ubaVar);
                if (i == 2) {
                    i3 = 2131744799;
                } else {
                    i3 = 2131745424;
                }
                this.u0 = qo6.M0(i3, null);
                this.r0 = true;
            }
        }
        if (!z5 && dm3.f(emojiStatus) == 0) {
            this.h.i(null);
            this.t0 = null;
        } else {
            if ((this.h.getRightDrawable() instanceof on) && (((on) this.h.getRightDrawable()).a instanceof pn)) {
                ((pn) ((on) this.h.getRightDrawable()).a).o(this.h);
            }
            if (dm3.f(emojiStatus) != 0) {
                this.j0.j(dm3.f(emojiStatus), z6);
            } else if (z5) {
                Drawable mutate3 = org.telegram.messenger.a.b.getDrawable(2131232322).mutate();
                this.v0 = mutate3;
                qsd.x(this, mutate3, ord.ii, this.h0, PorterDuff.Mode.MULTIPLY);
                this.j0.g(this.v0, z6);
            } else {
                this.j0.g(null, z6);
            }
            this.j0.k(Integer.valueOf(ord.u0(ord.ii, this.h0)));
            this.h.i(this.j0);
            this.r0 = false;
            this.t0 = qo6.M0(2131754797, null);
        }
        a aVar = this.D0;
        if (aVar != null) {
            aVar.q(z6);
        }
    }

    public final void i(int i, int i2) {
        dv1 dv1Var = this.h;
        qsd.q(dv1Var);
        dv1 dv1Var2 = this.r;
        qsd.q(dv1Var2);
        dv1Var.setTextColor(i);
        dv1Var2.setTextColor(i2);
        dv1Var2.setTag(Integer.valueOf(i2));
    }

    public final void j(Drawable drawable, Drawable drawable2) {
        dv1 dv1Var = this.h;
        dv1Var.setLeftDrawable(drawable);
        if (!this.r0 && !this.s0) {
            if (drawable2 != null) {
                this.u0 = qo6.M0(2131747466, null);
            } else {
                this.u0 = null;
            }
            dv1Var.j(drawable2);
        }
        a aVar = this.D0;
        if (aVar != null) {
            aVar.q(true);
        }
    }

    public final void k(TLRPC.User user, boolean z) {
        je0 je0Var = this.M;
        je0Var.q(user);
        boolean B = zfe.B(user);
        sb2 sb2Var = this.e;
        if (B) {
            je0Var.f(12);
            je0Var.p = 0.8f;
            if (sb2Var != null) {
                sb2Var.m(null, null, je0Var, user);
            }
        } else if (zfe.u(user)) {
            je0Var.f(21);
            je0Var.p = 0.8f;
            if (sb2Var != null) {
                sb2Var.m(null, null, je0Var, user);
            }
        } else if (zfe.D(user) && !z) {
            je0Var.f(1);
            je0Var.p = 0.8f;
            if (sb2Var != null) {
                sb2Var.m(null, null, je0Var, user);
            }
        } else {
            je0Var.p = 1.0f;
            if (sb2Var != null) {
                sb2Var.g(user, je0Var);
            }
        }
    }

    public final void l() {
        String str;
        int i = this.c0;
        if (i == 2) {
            str = qo6.M0(2131742657, null);
        } else if (i == 1) {
            str = qo6.M0(2131751732, null);
        } else if (i == 5) {
            str = qo6.M0(2131743259, null);
        } else if (i == 4) {
            str = qo6.M0(2131751730, null);
        } else {
            str = null;
        }
        krd krdVar = this.h0;
        ip ipVar = this.s;
        dv1 dv1Var = this.r;
        if (str == null) {
            CharSequence charSequence = this.d0;
            if (charSequence != null) {
                if (dv1Var != null) {
                    dv1Var.k(charSequence);
                    this.d0 = null;
                    Integer num = this.f0;
                    if (num != null) {
                        dv1Var.setTextColor(num.intValue());
                    } else {
                        int i2 = this.e0;
                        if (i2 >= 0) {
                            qsd.W(dv1Var, i2, krdVar);
                            dv1Var.setTag(Integer.valueOf(this.e0));
                        }
                    }
                } else if (ipVar != null) {
                    ipVar.c(charSequence, !qo6.a0, true);
                    this.d0 = null;
                    Integer num2 = this.f0;
                    if (num2 != null) {
                        ipVar.setTextColor(num2.intValue());
                    } else {
                        int i3 = this.e0;
                        if (i3 >= 0) {
                            qsd.U(ipVar, i3, krdVar);
                            ipVar.setTag(Integer.valueOf(this.e0));
                        }
                    }
                }
            }
        } else if (dv1Var != null) {
            if (this.d0 == null) {
                this.d0 = dv1Var.getText();
            }
            dv1Var.k(str);
            Integer num3 = this.f0;
            if (num3 != null) {
                dv1Var.setTextColor(num3.intValue());
            } else {
                int i4 = ord.v8;
                qsd.W(dv1Var, i4, krdVar);
                dv1Var.setTag(Integer.valueOf(i4));
            }
        } else if (ipVar != null) {
            if (this.d0 == null) {
                this.d0 = ipVar.getText();
            }
            ipVar.c(str, !qo6.a0, true);
            Integer num4 = this.f0;
            if (num4 != null) {
                ipVar.setTextColor(num4.intValue());
            } else {
                int i5 = ord.v8;
                qsd.U(ipVar, i5, krdVar);
                ipVar.setTag(Integer.valueOf(i5));
            }
        }
        a aVar = this.D0;
        if (aVar != null) {
            aVar.q(true);
        }
    }

    public final void m() {
        TLRPC.UserStatus userStatus;
        boolean z;
        rx1 rx1Var = this.K;
        if (rx1Var != null) {
            this.b0 = 0;
            TLRPC.ChatFull chatFull = rx1Var.y8;
            if (chatFull != null) {
                int i = this.N;
                int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                if (!(chatFull instanceof TLRPC.TL_chatFull) && (!((z = chatFull instanceof TLRPC.TL_channelFull)) || chatFull.participants_count > 200 || chatFull.participants == null)) {
                    if (z && chatFull.participants_count > 200) {
                        this.b0 = chatFull.online_count;
                        return;
                    }
                    return;
                }
                for (int i2 = 0; i2 < chatFull.participants.participants.size(); i2++) {
                    TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(chatFull.participants.participants.get(i2).user_id));
                    if (b2 != null && (userStatus = b2.status) != null && ((userStatus.expires > currentTime || b2.id == mfe.h(i).e()) && b2.status.expires > 10000)) {
                        this.b0++;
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
        krd krdVar = this.h0;
        boolean[] zArr2 = this.V;
        ip ipVar = this.s;
        dv1 dv1Var = this.r;
        dv1 dv1Var2 = this.h;
        int i10 = this.N;
        rx1 rx1Var = this.K;
        if (rx1Var != null) {
            if (rx1Var.k4 == 6) {
                String str = rx1Var.i4.link;
                l71[] l71VarArr = l71.e;
                if (str.startsWith("https://")) {
                    str = str.substring(8);
                }
                setSubtitle(str);
                return;
            }
            TLRPC.User j = rx1Var.j();
            TLRPC.Chat chat = rx1Var.e;
            if (zfe.D(j) && rx1Var.k4 == 0 && rx1Var.getMessagesController().J1().c() >= 3 && (this.y0 || kq7.g1().getInt("savedmsgschatshint", 0) < 3)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (((zfe.D(j) && !z2) || zfe.B(j) || ((j != null && j.id == 489000) || ((i = rx1Var.k4) != 0 && i != 8))) && rx1Var.k4 != 3) {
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
                if (!this.y0) {
                    kq7.g1().edit().putInt("savedmsgschatshint", kq7.g1().getInt("savedmsgschatshint", i9) + 1).apply();
                    this.y0 = true;
                }
            }
            CharSequence G1 = kq7.w1(i10).G1(rx1Var.a(), rx1Var.w4, false);
            CharSequence charSequence = "";
            if (G1 != null) {
                G1 = TextUtils.replace(G1, new String[]{"..."}, new String[]{""});
            }
            Property property = View.ALPHA;
            Property property2 = View.TRANSLATION_Y;
            boolean z5 = z2;
            if (G1 != null && G1.length() != 0 && (!yg2.T(chat) || chat.megagroup)) {
                if (rx1Var.u8() && dv1Var2.getTag() != null) {
                    dv1Var2.setTag(null);
                    getSubtitleTextView().setVisibility(0);
                    AnimatorSet animatorSet = this.U;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        this.U = null;
                    }
                    if (z) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        this.U = animatorSet2;
                        animatorSet2.playTogether(ObjectAnimator.ofFloat(dv1Var2, property2, 0.0f), ObjectAnimator.ofFloat(getSubtitleTextView(), property, 1.0f));
                        this.U.addListener(new vb2(this, (byte) 1));
                        this.U.setDuration(180L);
                        this.U.start();
                    } else {
                        dv1Var2.setTranslationY(0.0f);
                        getSubtitleTextView().setAlpha(1.0f);
                    }
                }
                Integer H1 = kq7.w1(i10).H1(rx1Var.a(), rx1Var.w4);
                if (H1 != null && H1.intValue() == 5) {
                    charSequence = p24.m(G1, getSubtitlePaint().getFontMetricsInt(), false, null, 0);
                } else {
                    charSequence = G1;
                }
                setTypingAnimation(true);
                z4 = true;
            } else if (rx1Var.u8() && !rx1Var.B4) {
                if (dv1Var2.getTag() == null) {
                    dv1Var2.setTag(1);
                    AnimatorSet animatorSet3 = this.U;
                    if (animatorSet3 != null) {
                        animatorSet3.cancel();
                        this.U = null;
                    }
                    if (z) {
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        this.U = animatorSet4;
                        animatorSet4.playTogether(ObjectAnimator.ofFloat(dv1Var2, property2, an.M(9.7f)), ObjectAnimator.ofFloat(getSubtitleTextView(), property, 0.0f));
                        this.U.addListener(new vb2(this, (byte) 0));
                        this.U.setDuration(180L);
                        this.U.start();
                        return;
                    }
                    dv1Var2.setTranslationY(an.M(9.7f));
                    getSubtitleTextView().setAlpha(0.0f);
                    getSubtitleTextView().setVisibility(4);
                    return;
                }
                return;
            } else {
                setTypingAnimation(false);
                int i11 = rx1Var.k4;
                if (i11 == 8) {
                    if (rx1Var.m4) {
                        charSequence = qo6.M0(2131752143, null);
                        z4 = false;
                    } else {
                        if (rx1Var.c() == 0) {
                            u2e u2eVar = rx1Var.getMessagesController().m4;
                            long j2 = -rx1Var.a();
                            if (u2eVar.f(j2) && (m = u2eVar.m(j2)) != null) {
                                i7 = m.size();
                            } else {
                                i7 = 0;
                            }
                            if (i7 > 0) {
                                G = qo6.H(',', "Chats", i7);
                            } else {
                                G = qo6.M0(2131752143, null);
                            }
                        } else {
                            TLRPC.TL_forumTopic g = kq7.w1(i10).m4.g(chat.id, rx1Var.c());
                            if (g != null) {
                                i6 = g.totalMessagesCount;
                            } else {
                                i6 = 0;
                            }
                            if (i6 > 0) {
                                G = qo6.G(i6, "messages", Integer.valueOf(i6));
                            } else {
                                G = qo6.a0(null, null, 2131743461, jx4.i(i10, chat, false));
                            }
                        }
                        charSequence = G;
                        z4 = false;
                    }
                } else {
                    if (i11 == 3) {
                        iba J1 = rx1Var.getMessagesController().J1();
                        long o7 = rx1Var.o7();
                        ArrayList arrayList = J1.j;
                        int i12 = 0;
                        while (true) {
                            if (i12 < arrayList.size()) {
                                hba hbaVar = (hba) arrayList.get(i12);
                                if (hbaVar.a == o7) {
                                    i5 = hbaVar.e;
                                    break;
                                }
                                i12++;
                            } else {
                                i5 = 0;
                                break;
                            }
                        }
                        charSequence = qo6.G(Math.max(1, i5), "SavedMessagesCount", new Object[0]);
                    } else {
                        if (rx1Var.B4 && chat != null) {
                            TLRPC.TL_forumTopic g2 = kq7.w1(i10).m4.g(chat.id, rx1Var.c());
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
                                G = qo6.G(i4, "messages", objArr);
                            } else {
                                Object[] objArr2 = new Object[i3];
                                objArr2[0] = chat.title;
                                G = qo6.a0(null, null, 2131743461, objArr2);
                            }
                        } else if (chat != null) {
                            TLRPC.ChatFull chatFull = rx1Var.y8;
                            int i13 = this.b0;
                            if (yg2.T(chat)) {
                                if (chatFull != null && (i2 = chatFull.participants_count) != 0) {
                                    if (chat.megagroup) {
                                        if (i13 > 1) {
                                            G = qz6.n(qo6.G(i2, "Members", new Object[0]), ", ", qo6.G(Math.min(i13, chatFull.participants_count), "OnlineCount", new Object[0]));
                                        } else {
                                            G = qo6.G(i2, "Members", new Object[0]);
                                        }
                                    } else {
                                        int[] iArr = new int[1];
                                        boolean E1 = an.E1();
                                        int i14 = chatFull.participants_count;
                                        if (E1) {
                                            iArr[0] = i14;
                                            S = String.valueOf(i14);
                                        } else {
                                            S = qo6.S(iArr, i14);
                                        }
                                        if (chat.megagroup) {
                                            G = qo6.G(iArr[0], "Members", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                        } else {
                                            G = qo6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S);
                                        }
                                    }
                                } else if (chat.megagroup) {
                                    if (chatFull == null) {
                                        G = qo6.M0(2131748418, null).toLowerCase();
                                    } else if (chat.has_geo) {
                                        G = qo6.M0(2131748281, null).toLowerCase();
                                    } else if (yg2.t0(chat)) {
                                        G = qo6.M0(2131748277, null).toLowerCase();
                                    } else {
                                        G = qo6.M0(2131748280, null).toLowerCase();
                                    }
                                } else if (yg2.t0(chat)) {
                                    G = qo6.M0(2131752247, null).toLowerCase();
                                } else {
                                    G = qo6.M0(2131752258, null).toLowerCase();
                                }
                            } else if (yg2.k0(chat)) {
                                G = qo6.M0(2131742175, null);
                            } else if (yg2.l0(chat)) {
                                G = qo6.M0(2131742181, null);
                            } else {
                                int i15 = chat.participants_count;
                                if (chatFull != null && (chatParticipants = chatFull.participants) != null) {
                                    i15 = chatParticipants.participants.size();
                                }
                                if (i13 > 1 && i15 != 0) {
                                    G = qz6.n(qo6.G(i15, "Members", new Object[0]), ", ", qo6.G(i13, "OnlineCount", new Object[0]));
                                } else {
                                    G = qo6.G(i15, "Members", new Object[0]);
                                }
                            }
                        } else {
                            if (j != null) {
                                TLRPC.User b2 = kq7.w1(i10).b2(Long.valueOf(j.id));
                                if (b2 != null) {
                                    j = b2;
                                }
                                if (!zfe.B(j)) {
                                    long j3 = j.id;
                                    if (j3 != 489000) {
                                        if (j3 == mfe.h(i10).e()) {
                                            charSequence = z5 ? an.I2(qo6.M0(2131745454, null), false) : qo6.M0(2131752112, null);
                                        } else {
                                            long j4 = j.id;
                                            if (j4 != 333000 && j4 != 777000 && j4 != 42777) {
                                                if (kq7.O2(j)) {
                                                    charSequence = qo6.M0(2131743774, null);
                                                } else if (j.bot) {
                                                    int i16 = j.bot_active_users;
                                                    charSequence = i16 != 0 ? qo6.H(',', "BotUsers", i16) : zfe.e(j);
                                                } else {
                                                    zArr2[0] = false;
                                                    if (this.i0) {
                                                        zArr = this.W;
                                                    } else {
                                                        zArr = null;
                                                    }
                                                    charSequence = qo6.d0(i10, j, zArr2, zArr);
                                                    z4 = zArr2[0];
                                                }
                                            } else {
                                                z3 = false;
                                                charSequence = qo6.M0(2131745117, null);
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
                i8 = ord.ja;
            } else {
                i8 = ord.v8;
            }
            this.e0 = i8;
            if (this.d0 == null) {
                if (dv1Var != null) {
                    dv1Var.k(charSequence);
                    Integer num = this.f0;
                    if (num == null) {
                        qsd.W(dv1Var, this.e0, krdVar);
                        dv1Var.setTag(Integer.valueOf(this.e0));
                    } else {
                        dv1Var.setTextColor(num.intValue());
                    }
                } else {
                    ipVar.c(charSequence, z, true);
                    Integer num2 = this.f0;
                    if (num2 == null) {
                        qsd.U(ipVar, this.e0, krdVar);
                        ipVar.setTag(Integer.valueOf(this.e0));
                    } else {
                        ipVar.setTextColor(num2.intValue());
                    }
                }
            } else {
                this.d0 = charSequence;
            }
            a aVar = this.D0;
            if (aVar != null) {
                aVar.q(z);
            }
        }
    }

    public boolean o() {
        return false;
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        rx1 rx1Var = this.K;
        if (rx1Var != null) {
            int i = this.N;
            e38.f(i).b(this, e38.V1);
            e38.e().b(this, e38.r4);
            if (rx1Var.k4 == 3) {
                e38.f(i).b(this, e38.m3);
            }
            this.c0 = ConnectionsManager.getInstance(i).getConnectionState();
            l();
        }
        nn nnVar = this.j0;
        if (nnVar != null) {
            nnVar.a();
        }
        nn nnVar2 = this.k0;
        if (nnVar2 != null) {
            nnVar2.a();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rx1 rx1Var = this.K;
        if (rx1Var != null) {
            int i = this.N;
            e38.f(i).n(this, e38.V1);
            e38.e().n(this, e38.r4);
            if (rx1Var.k4 == 3) {
                e38.f(i).n(this, e38.m3);
            }
        }
        nn nnVar = this.j0;
        if (nnVar != null) {
            nnVar.b();
        }
        nn nnVar2 = this.k0;
        if (nnVar2 != null) {
            nnVar2.b();
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        sb.append(this.h.getText());
        if (this.t0 != null) {
            sb.append(", ");
            sb.append(this.t0);
        }
        if (this.u0 != null) {
            sb.append(", ");
            sb.append(this.u0);
        }
        sb.append("\n");
        dv1 dv1Var = this.r;
        if (dv1Var != null) {
            sb.append(dv1Var.getText());
        } else {
            ip ipVar = this.s;
            if (ipVar != null) {
                sb.append(ipVar.getText());
            }
        }
        accessibilityNodeInfo.setContentDescription(sb);
        if (accessibilityNodeInfo.isClickable()) {
            accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, qo6.M0(2131747351, null)));
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        float f;
        float f2;
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        sb2 sb2Var = this.e;
        int measuredHeight = ((currentActionBarHeight - sb2Var.getMeasuredHeight()) - 2) / 2;
        if (this.O) {
            i5 = an.m;
        } else {
            i5 = 0;
        }
        int i6 = measuredHeight + i5;
        if (this.p0) {
            f = 23.66f;
        } else {
            f = 24.0f;
        }
        int M = an.M(f) + i6;
        int i7 = this.P + 1;
        int i8 = i6 + 1;
        sb2Var.layout(i7, i8, sb2Var.getMeasuredWidth() + i7, sb2Var.getMeasuredHeight() + i8);
        int i9 = this.P;
        int visibility = sb2Var.getVisibility();
        boolean z2 = this.p0;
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
        int M2 = i9 + an.M(f2) + this.Q;
        i5b i5bVar = (i5b) this.n.get();
        int visibility2 = getSubtitleTextView().getVisibility();
        dv1 dv1Var = this.h;
        if (visibility2 != 8) {
            dv1Var.layout(M2, (an.M(1.66f) + i6) - dv1Var.getPaddingTop(), dv1Var.getMeasuredWidth() + M2, dv1Var.getPaddingBottom() + ((an.M(1.66f) + (dv1Var.getTextHeight() + i6)) - dv1Var.getPaddingTop()));
            if (i5bVar != null) {
                i5bVar.layout(M2, an.M(1.66f) + i6, i5bVar.getMeasuredWidth() + M2, an.M(1.66f) + i5bVar.getTextHeight() + i6);
            }
        } else {
            dv1Var.layout(M2, (an.M(11.0f) + i6) - dv1Var.getPaddingTop(), dv1Var.getMeasuredWidth() + M2, dv1Var.getPaddingBottom() + ((an.M(11.0f) + (dv1Var.getTextHeight() + i6)) - dv1Var.getPaddingTop()));
            if (i5bVar != null) {
                i5bVar.layout(M2, an.M(10.0f) + i6, i5bVar.getMeasuredWidth() + M2, an.M(10.0f) + i5bVar.getTextHeight() + i6);
            }
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.layout(an.M(29.0f) + this.P, an.M(27.33f) + i6, imageView.getMeasuredWidth() + an.M(29.0f) + this.P, imageView.getMeasuredHeight() + an.M(27.33f) + i6);
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.layout(an.M(19.333f) + this.P, i6 - an.M(8.0f), imageView2.getMeasuredWidth() + an.M(19.333f) + this.P, imageView2.getMeasuredHeight() + (i6 - an.M(8.0f)));
        }
        ImageView imageView3 = this.H;
        if (imageView3 != null) {
            imageView3.layout(an.M(28.0f) + this.P, an.M(24.0f) + i6, imageView3.getMeasuredWidth() + an.M(28.0f) + this.P, imageView3.getMeasuredHeight() + an.M(24.0f) + i6);
        }
        ImageView imageView4 = this.I;
        if (imageView4 != null) {
            imageView4.layout(an.M(28.0f) + this.P, an.M(24.0f) + i6, imageView4.getMeasuredWidth() + an.M(28.0f) + this.P, imageView4.getMeasuredHeight() + an.M(24.0f) + i6);
        }
        dv1 dv1Var2 = this.r;
        if (dv1Var2 != null) {
            dv1Var2.layout(M2, M, dv1Var2.getMeasuredWidth() + M2, dv1Var2.getTextHeight() + M);
        } else {
            ip ipVar = this.s;
            if (ipVar != null) {
                ipVar.layout(M2, M, ipVar.getMeasuredWidth() + M2, ipVar.getTextHeight() + M);
            }
        }
        i5b i5bVar2 = (i5b) this.w.get();
        if (i5bVar2 != null) {
            i5bVar2.layout(M2, M, i5bVar2.getMeasuredWidth() + M2, i5bVar2.getTextHeight() + M);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        float f;
        float f2;
        int size = View.MeasureSpec.getSize(i);
        sb2 sb2Var = this.e;
        int i4 = 0;
        if (sb2Var.getVisibility() == 0) {
            i3 = 54;
        } else {
            i3 = 0;
        }
        int M = size - an.M(i3 + 16);
        float f3 = this.d;
        sb2Var.measure(View.MeasureSpec.makeMeasureSpec(an.M(f3) - 2, 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(f3) - 2, 1073741824));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(an.M(32.0f), Integer.MIN_VALUE);
        dv1 dv1Var = this.h;
        dv1Var.measure(makeMeasureSpec, makeMeasureSpec2);
        ip ipVar = this.s;
        dv1 dv1Var2 = this.r;
        if (dv1Var2 != null) {
            dv1Var2.measure(View.MeasureSpec.makeMeasureSpec(M, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), Integer.MIN_VALUE));
        } else if (ipVar != null) {
            ipVar.measure(View.MeasureSpec.makeMeasureSpec(M, 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), Integer.MIN_VALUE));
        }
        ImageView imageView = this.y;
        if (imageView != null) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(an.M(14.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(14.0f), 1073741824));
        }
        ImageView imageView2 = this.x;
        if (imageView2 != null) {
            imageView2.measure(View.MeasureSpec.makeMeasureSpec(an.M(34.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(34.0f), 1073741824));
        }
        ImageView imageView3 = this.H;
        if (imageView3 != null) {
            imageView3.measure(View.MeasureSpec.makeMeasureSpec(an.M(20.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), 1073741824));
        }
        ImageView imageView4 = this.I;
        if (imageView4 != null) {
            imageView4.measure(View.MeasureSpec.makeMeasureSpec(an.M(20.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(20.0f), 1073741824));
        }
        setMeasuredDimension(size, View.MeasureSpec.getSize(i2));
        int i5 = this.S;
        AtomicReference atomicReference = this.n;
        if (i5 != -1 && i5 != size && i5 > size) {
            this.T = i5;
            View view = (i5b) atomicReference.get();
            if (view != null) {
                removeView(view);
            }
            i5b i5bVar = new i5b(getContext());
            atomicReference.set(i5bVar);
            int i6 = ord.u8;
            krd krdVar = this.h0;
            qsd.W(i5bVar, i6, krdVar);
            if (this.p0) {
                f = 17.5f;
            } else {
                f = 18.0f;
            }
            i5bVar.setTextSizePx(an.M(f));
            i5bVar.setGravity(3);
            i5bVar.setTypeface(an.o());
            i5bVar.setLeftDrawableTopPadding(-an.M(1.3f));
            i5bVar.i(dv1Var.getRightDrawable());
            i5bVar.j(dv1Var.getRightDrawable2());
            i5bVar.setRightDrawableOutside(dv1Var.getRightDrawableOutside());
            i5bVar.setLeftDrawable(dv1Var.getLeftDrawable());
            i5bVar.l(dv1Var.getText(), false);
            ViewPropertyAnimator duration = i5bVar.animate().alpha(0.0f).setDuration(350L);
            d93 d93Var = d93.h;
            duration.setInterpolator(d93Var).withEndAction(new ob2(this, (byte) 0)).start();
            addView(i5bVar);
            AtomicReference atomicReference2 = this.w;
            View view2 = (i5b) atomicReference2.get();
            if (view2 != null) {
                removeView(view2);
            }
            i5b i5bVar2 = new i5b(getContext());
            atomicReference2.set(i5bVar2);
            int i7 = ord.v8;
            qsd.W(i5bVar2, i7, krdVar);
            i5bVar2.setTag(Integer.valueOf(i7));
            if (this.p0) {
                f2 = 13.5f;
            } else {
                f2 = 14.0f;
            }
            i5bVar2.setTextSizePx(an.M(f2));
            i5bVar2.setGravity(3);
            if (dv1Var2 != null) {
                i5bVar2.l(dv1Var2.getText(), false);
            } else if (ipVar != null) {
                i5bVar2.l(ipVar.getText(), false);
            }
            i5bVar2.animate().alpha(0.0f).setDuration(350L).setInterpolator(d93Var).withEndAction(new ob2(this, (byte) 1)).start();
            addView(i5bVar2);
            setClipChildren(false);
        }
        i5b i5bVar3 = (i5b) atomicReference.get();
        if (i5bVar3 != null) {
            int i8 = this.T;
            if (sb2Var.getVisibility() == 0) {
                i4 = 54;
            }
            i5bVar3.measure(g19.g(i4 + 16, i8, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(an.M(24.0f), Integer.MIN_VALUE));
        }
        this.S = size;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        p71 p71Var = this.l0;
        ob2 ob2Var = this.m0;
        if (action == 0 && a()) {
            this.n0 = true;
            p71Var.c(true);
            an.r(ob2Var);
            an.i3(ob2Var, ViewConfiguration.getLongPressTimeout());
            return true;
        }
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && this.n0) {
            p71Var.c(false);
            this.n0 = false;
            if (isClickable() && motionEvent.getAction() == 1) {
                e(false, false);
            }
            an.r(ob2Var);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setActionBar(a aVar) {
        this.D0 = aVar;
    }

    public void setChatAvatar(TLRPC.Chat chat) {
        float f;
        je0 je0Var = this.M;
        je0Var.p(chat);
        sb2 sb2Var = this.e;
        if (sb2Var != null) {
            sb2Var.g(chat, je0Var);
            if (yg2.c0(chat)) {
                if (chat != null && kq7.w1(mfe.w0).S1().J(-chat.id)) {
                    f = 11.0f;
                } else {
                    f = 16.0f;
                }
            } else {
                f = 21.0f;
            }
            sb2Var.setRoundRadius(an.M(f));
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
        this.P = i;
    }

    public void setOccupyStatusBar(boolean z) {
        this.O = z;
    }

    public void setOverrideSubtitleColor(Integer num) {
        this.f0 = num;
    }

    @Override
    public void setPressed(boolean z) {
        super.setPressed(z);
        this.l0.c(z);
    }

    public void setRightAvatarPadding(int i) {
        this.Q = i;
    }

    public void setStoriesForceState(Integer num) {
        this.c = num;
    }

    public void setSubtitle(CharSequence charSequence) {
        if (this.d0 == null) {
            dv1 dv1Var = this.r;
            if (dv1Var != null) {
                dv1Var.k(charSequence);
            } else {
                ip ipVar = this.s;
                if (ipVar != null) {
                    ipVar.setText(charSequence);
                }
            }
        } else {
            this.d0 = charSequence;
        }
        a aVar = this.D0;
        if (aVar != null) {
            aVar.q(true);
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
        llb llbVar = this.R;
        krd krdVar = this.h0;
        if (llbVar != null) {
            llbVar.b(ord.u0(ord.ja, krdVar));
        }
        Drawable drawable = this.v0;
        if (drawable != null) {
            int u0 = ord.u0(ord.ii, krdVar);
            PorterDuffColorFilter porterDuffColorFilter = this.z0;
            if (porterDuffColorFilter == null || u0 != this.B0) {
                this.B0 = u0;
                porterDuffColorFilter = new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY);
                this.z0 = porterDuffColorFilter;
            }
            drawable.setColorFilter(porterDuffColorFilter);
        }
        nn nnVar = this.k0;
        if (nnVar != null) {
            nnVar.k(Integer.valueOf(ord.u0(ord.ii, krdVar)));
        }
        nn nnVar2 = this.j0;
        if (nnVar2 != null) {
            nnVar2.k(Integer.valueOf(ord.u0(ord.ii, krdVar)));
        }
        Drawable drawable2 = this.w0;
        if (drawable2 != null) {
            int u02 = ord.u0(ord.ii, krdVar);
            PorterDuffColorFilter porterDuffColorFilter2 = this.z0;
            if (porterDuffColorFilter2 == null || u02 != this.B0) {
                this.B0 = u02;
                porterDuffColorFilter2 = new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY);
                this.z0 = porterDuffColorFilter2;
            }
            drawable2.setColorFilter(porterDuffColorFilter2);
        }
        if (this.x0 != null) {
            int u03 = ord.u0(ord.ji, krdVar);
            PorterDuffColorFilter porterDuffColorFilter3 = this.A0;
            if (porterDuffColorFilter3 == null || u03 != this.C0) {
                this.C0 = u03;
                porterDuffColorFilter3 = new PorterDuffColorFilter(u03, PorterDuff.Mode.MULTIPLY);
                this.A0 = porterDuffColorFilter3;
            }
            this.x0.setColorFilter(porterDuffColorFilter3);
        }
        dv1 dv1Var = this.h;
        if (dv1Var != null) {
            try {
                if (dv1Var.getRightDrawable2() instanceof uba) {
                    uba ubaVar = (uba) dv1Var.getRightDrawable2();
                    if (ubaVar.f == 2) {
                        i = ord.j7;
                    } else {
                        i = ord.v8;
                    }
                    ubaVar.b(ord.u0(i, krdVar));
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
        invalidate();
    }

    public void f() {
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override
    public final void e0(float f, int i) {
    }
}
