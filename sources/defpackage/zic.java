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
public final class zic extends FrameLayout implements bwb {
    public final ewb a;
    public final lf0 b;
    public final ng0 c;
    public final kua d;
    public final ImageView e;
    public final zc0 f;
    public String h;
    public int n;
    public final int r;
    public int s;
    public int w;
    public final boolean x;

    public zic(Context context, ewb ewbVar) {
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
        this.r = djc.t0;
        this.x = true;
        this.a = ewbVar;
        this.s = jwb.w0(jwb.y6, ewbVar);
        this.w = jwb.w0(jwb.n6, ewbVar);
        this.f = new zc0((ewb) null);
        lf0 lf0Var = new lf0(context);
        this.b = lf0Var;
        lf0Var.setRoundRadius(am.M(24.0f));
        boolean z = jh6.a0;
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
        addView(lf0Var, b1f.d(48, 48.0f, i6, f, 11.0f, f2, 0.0f));
        ng0 ng0Var = new ng0(context, (byte) 5);
        this.c = ng0Var;
        ru7.i(ng0Var);
        hxb.W(ng0Var, jwb.G6, ewbVar);
        ng0Var.setTextSize(17);
        if (jh6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        ng0Var.setGravity(i2 | 48);
        boolean z2 = jh6.a0;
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
        addView(ng0Var, b1f.d(-1, 20.0f, i7, f3, 14.5f, f4, 0.0f));
        kua kuaVar = new kua(context);
        this.d = kuaVar;
        kuaVar.setTextSize(14);
        if (jh6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        kuaVar.setGravity(i4 | 48);
        boolean z3 = jh6.a0;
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
        addView(kuaVar, b1f.d(-1, 20.0f, i8, f5, 37.5f, f6, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        hxb.s(imageView, jwb.m6, ewbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setVisibility(8);
        boolean z4 = jh6.a0;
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
        addView(imageView, b1f.d(-2, -2.0f, i9, f7, 0.0f, f8, 0.0f));
    }

    public final void a(String str, TLObject tLObject) {
        TLRPC.Chat chat;
        TLRPC.User user;
        String str2;
        TLRPC.UserStatus userStatus;
        float f;
        lf0 lf0Var = this.b;
        kua kuaVar = this.d;
        ng0 ng0Var = this.c;
        if (tLObject == null && str == null) {
            this.h = null;
            ng0Var.k("");
            kuaVar.l("", false);
            lf0Var.setImageDrawable(null);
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
        zc0 zc0Var = this.f;
        if (user != null) {
            zc0Var.q(user);
        } else if (chat != null) {
            zc0Var.p(chat);
        } else {
            zc0Var.j(this.n, "#", null, null);
        }
        if (user != null) {
            str2 = rjc.r(user);
        } else {
            str2 = chat.title;
        }
        ng0Var.k(str2);
        if (this.h != null) {
            kuaVar.setTextColor(this.s);
            kuaVar.l(this.h, false);
            if (lf0Var != null) {
                lf0Var.g(user, zc0Var);
            }
        } else if (user != null) {
            if (user.bot) {
                kuaVar.setTextColor(this.s);
                if (user.bot_chat_history) {
                    kuaVar.l(jh6.M0(2131752921, null), false);
                } else {
                    kuaVar.l(jh6.M0(2131752922, null), false);
                }
            } else {
                long j = user.id;
                int i = this.r;
                if (j != djc.h(i).e() && (((userStatus = user.status) == null || userStatus.expires <= ConnectionsManager.getInstance(i).getCurrentTime()) && !li7.s1(i).c0.containsKey(Long.valueOf(user.id)))) {
                    kuaVar.setTextColor(this.s);
                    kuaVar.l(jh6.d0(i, user, null, null), false);
                } else {
                    kuaVar.setTextColor(this.w);
                    kuaVar.l(jh6.M0(2131747484, null), false);
                }
            }
            lf0Var.g(user, zc0Var);
        } else if (chat != null) {
            kuaVar.setTextColor(this.s);
            if (ve2.T(chat) && !chat.megagroup) {
                int i2 = chat.participants_count;
                if (i2 != 0) {
                    kuaVar.l(jh6.G(i2, "Subscribers", new Object[0]), false);
                } else if (!ve2.t0(chat)) {
                    kuaVar.l(jh6.M0(2131752293, null), false);
                } else {
                    kuaVar.l(jh6.M0(2131752282, null), false);
                }
            } else {
                int i3 = chat.participants_count;
                if (i3 != 0) {
                    kuaVar.l(jh6.G(i3, "Members", new Object[0]), false);
                } else if (chat.has_geo) {
                    kuaVar.l(jh6.M0(2131748369, null), false);
                } else if (!ve2.t0(chat)) {
                    kuaVar.l(jh6.M0(2131748368, null), false);
                } else {
                    kuaVar.l(jh6.M0(2131748365, null), false);
                }
            }
            lf0Var.g(chat, zc0Var);
        } else {
            lf0Var.setImageDrawable(zc0Var);
        }
        if (chat != null && chat.forum) {
            f = 14.0f;
        } else {
            f = 24.0f;
        }
        lf0Var.setRoundRadius(am.M(f));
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(70.0f), 1073741824));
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
            ewb ewbVar = this.a;
            if (this.x) {
                this.s = jwb.w0(jwb.y6, ewbVar);
                this.w = jwb.w0(jwb.n6, ewbVar);
            }
            kua kuaVar = this.d;
            if (kuaVar != null) {
                int textColor = kuaVar.getTextColor();
                if (textColor == i4 && i4 != (i2 = this.w)) {
                    kuaVar.setTextColor(i2);
                } else if (textColor == i3 && i3 != (i = this.s)) {
                    kuaVar.setTextColor(i);
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setCheckDisabled(boolean z) {
    }
}
