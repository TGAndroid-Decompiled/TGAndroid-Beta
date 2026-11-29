package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class wdc extends FrameLayout implements tqb {
    public final wqb a;
    public final df0 b;
    public final fg0 c;
    public final yoa d;
    public final ImageView e;
    public final rc0 f;
    public String h;
    public int n;
    public final int r;
    public int s;
    public int w;
    public final boolean x;

    public wdc(Context context, wqb wqbVar) {
        super(context);
        int i;
        float f;
        float f2;
        int i2;
        int i3;
        float f3;
        float f4;
        int i4;
        int i5;
        float f5;
        float f6;
        float f7;
        float f8;
        this.r = aec.t0;
        this.x = true;
        this.a = wqbVar;
        this.s = brb.v0(brb.y6, wqbVar);
        this.w = brb.v0(brb.n6, wqbVar);
        this.f = new rc0((wqb) null);
        df0 df0Var = new df0(context);
        this.b = df0Var;
        df0Var.setRoundRadius(hm.L(24.0f));
        boolean z = nd6.a0;
        if (z) {
            i = 5;
        } else {
            i = 3;
        }
        int i6 = i | 48;
        if (z) {
            f = 0.0f;
        } else {
            f = 11.0f;
        }
        if (z) {
            f2 = 11.0f;
        } else {
            f2 = 0.0f;
        }
        addView(df0Var, dve.d(48, 48.0f, i6, f, 11.0f, f2, 0.0f));
        fg0 fg0Var = new fg0(context, (byte) 5);
        this.c = fg0Var;
        op7.i(fg0Var);
        asb.W(fg0Var, brb.G6, wqbVar);
        fg0Var.setTextSize(17);
        if (nd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        fg0Var.setGravity(i2 | 48);
        boolean z2 = nd6.a0;
        if (z2) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        int i7 = i3 | 48;
        if (z2) {
            f3 = 28.0f;
        } else {
            f3 = 72.0f;
        }
        if (z2) {
            f4 = 72.0f;
        } else {
            f4 = 28.0f;
        }
        addView(fg0Var, dve.d(-1, 20.0f, i7, f3, 14.5f, f4, 0.0f));
        yoa yoaVar = new yoa(context);
        this.d = yoaVar;
        yoaVar.setTextSize(14);
        if (nd6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        yoaVar.setGravity(i4 | 48);
        boolean z3 = nd6.a0;
        if (z3) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        int i8 = i5 | 48;
        if (z3) {
            f5 = 28.0f;
        } else {
            f5 = 72.0f;
        }
        if (z3) {
            f6 = 72.0f;
        } else {
            f6 = 28.0f;
        }
        addView(yoaVar, dve.d(-1, 20.0f, i8, f5, 37.5f, f6, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        asb.s(imageView, brb.m6, wqbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setVisibility(8);
        boolean z4 = nd6.a0;
        int i9 = (z4 ? 5 : 3) | 16;
        if (z4) {
            f7 = 0.0f;
        } else {
            f7 = 16.0f;
        }
        if (z4) {
            f8 = 16.0f;
        } else {
            f8 = 0.0f;
        }
        addView(imageView, dve.d(-2, -2.0f, i9, f7, 0.0f, f8, 0.0f));
    }

    public final void a(String str, TLObject tLObject) {
        TLRPC.Chat chat;
        TLRPC.User user;
        String str2;
        TLRPC.UserStatus userStatus;
        float f;
        df0 df0Var = this.b;
        yoa yoaVar = this.d;
        fg0 fg0Var = this.c;
        if (tLObject == null && str == null) {
            this.h = null;
            fg0Var.k("");
            yoaVar.l("", false);
            df0Var.setImageDrawable(null);
            return;
        }
        this.h = str;
        if (tLObject instanceof TLRPC.User) {
            user = (TLRPC.User) tLObject;
            chat = null;
        } else if (tLObject instanceof TLRPC.Chat) {
            chat = (TLRPC.Chat) tLObject;
            user = null;
        } else {
            chat = null;
            user = null;
        }
        rc0 rc0Var = this.f;
        if (user != null) {
            rc0Var.q(user);
        } else if (chat != null) {
            rc0Var.p(chat);
        } else {
            rc0Var.j(this.n, "#", null, null);
        }
        if (user != null) {
            str2 = nec.r(user);
        } else {
            str2 = chat.title;
        }
        fg0Var.k(str2);
        if (this.h != null) {
            yoaVar.setTextColor(this.s);
            yoaVar.l(this.h, false);
            if (df0Var != null) {
                df0Var.g(user, rc0Var);
            }
        } else if (user != null) {
            if (user.bot) {
                yoaVar.setTextColor(this.s);
                if (user.bot_chat_history) {
                    yoaVar.l(nd6.M0(2131752895, null), false);
                } else {
                    yoaVar.l(nd6.M0(2131752896, null), false);
                }
            } else {
                long j = user.id;
                int i = this.r;
                if (j != aec.h(i).e() && (((userStatus = user.status) == null || userStatus.expires <= ConnectionsManager.getInstance(i).getCurrentTime()) && !ye7.t1(i).a0.containsKey(Long.valueOf(user.id)))) {
                    yoaVar.setTextColor(this.s);
                    yoaVar.l(nd6.d0(i, user, null, null), false);
                } else {
                    yoaVar.setTextColor(this.w);
                    yoaVar.l(nd6.M0(2131747521, null), false);
                }
            }
            df0Var.g(user, rc0Var);
        } else if (chat != null) {
            yoaVar.setTextColor(this.s);
            if (de2.T(chat) && !chat.megagroup) {
                int i2 = chat.participants_count;
                if (i2 != 0) {
                    yoaVar.l(nd6.G(i2, "Subscribers", new Object[0]), false);
                } else if (!de2.t0(chat)) {
                    yoaVar.l(nd6.M0(2131752267, null), false);
                } else {
                    yoaVar.l(nd6.M0(2131752256, null), false);
                }
            } else {
                int i3 = chat.participants_count;
                if (i3 != 0) {
                    yoaVar.l(nd6.G(i3, "Members", new Object[0]), false);
                } else if (chat.has_geo) {
                    yoaVar.l(nd6.M0(2131748364, null), false);
                } else if (!de2.t0(chat)) {
                    yoaVar.l(nd6.M0(2131748363, null), false);
                } else {
                    yoaVar.l(nd6.M0(2131748360, null), false);
                }
            }
            df0Var.g(chat, rc0Var);
        } else {
            df0Var.setImageDrawable(rc0Var);
        }
        if (chat != null && chat.forum) {
            f = 14.0f;
        } else {
            f = 24.0f;
        }
        df0Var.setRoundRadius(hm.L(f));
        ImageView imageView = this.e;
        if (imageView.getVisibility() == 0) {
            imageView.setVisibility(8);
            imageView.setImageResource(0);
            return;
        }
        imageView.getVisibility();
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(70.0f), 1073741824));
    }

    public void setCurrentId(int i) {
        this.n = i;
    }

    public void setNameTypeface(Typeface typeface) {
        this.c.setTypeface(typeface);
    }

    @Override
    public final void updateColors() {
        int i;
        int i2;
        try {
            int i3 = this.s;
            int i4 = this.w;
            wqb wqbVar = this.a;
            if (this.x) {
                this.s = brb.v0(brb.y6, wqbVar);
                this.w = brb.v0(brb.n6, wqbVar);
            }
            yoa yoaVar = this.d;
            if (yoaVar != null) {
                int textColor = yoaVar.getTextColor();
                if (textColor == i4 && i4 != (i2 = this.w)) {
                    yoaVar.setTextColor(i2);
                } else if (textColor == i3 && i3 != (i = this.s)) {
                    yoaVar.setTextColor(i);
                }
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setCheckDisabled(boolean z) {
    }
}
