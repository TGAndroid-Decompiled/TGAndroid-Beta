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
public final class xfc extends FrameLayout implements vsb {
    public final ysb a;
    public final ne0 b;
    public final pf0 c;
    public final dra d;
    public final ImageView e;
    public final bc0 f;
    public String h;
    public int n;
    public final int r;
    public int s;
    public int w;
    public final boolean x;

    public xfc(Context context, ysb ysbVar) {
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
        this.r = bgc.t0;
        this.x = true;
        this.a = ysbVar;
        this.s = ctb.v0(ctb.y6, ysbVar);
        this.w = ctb.v0(ctb.n6, ysbVar);
        this.f = new bc0((ysb) null);
        ne0 ne0Var = new ne0(context);
        this.b = ne0Var;
        ne0Var.setRoundRadius(gl.M(24.0f));
        boolean z = ve6.a0;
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
        addView(ne0Var, uxe.d(48, 48.0f, i6, f, 11.0f, f2, 0.0f));
        pf0 pf0Var = new pf0(context, (byte) 5);
        this.c = pf0Var;
        nr7.i(pf0Var);
        aub.W(pf0Var, ctb.G6, ysbVar);
        pf0Var.setTextSize(17);
        if (ve6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        pf0Var.setGravity(i2 | 48);
        boolean z2 = ve6.a0;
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
        addView(pf0Var, uxe.d(-1, 20.0f, i7, f3, 14.5f, f4, 0.0f));
        dra draVar = new dra(context);
        this.d = draVar;
        draVar.setTextSize(14);
        if (ve6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        draVar.setGravity(i4 | 48);
        boolean z3 = ve6.a0;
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
        addView(draVar, uxe.d(-1, 20.0f, i8, f5, 37.5f, f6, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        aub.s(imageView, ctb.m6, ysbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setVisibility(8);
        boolean z4 = ve6.a0;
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
        addView(imageView, uxe.d(-2, -2.0f, i9, f7, 0.0f, f8, 0.0f));
    }

    public final void a(String str, TLObject tLObject) {
        TLRPC.Chat chat;
        TLRPC.User user;
        String str2;
        TLRPC.UserStatus userStatus;
        float f;
        ne0 ne0Var = this.b;
        dra draVar = this.d;
        pf0 pf0Var = this.c;
        if (tLObject == null && str == null) {
            this.h = null;
            pf0Var.k("");
            draVar.l("", false);
            ne0Var.setImageDrawable(null);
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
        bc0 bc0Var = this.f;
        if (user != null) {
            bc0Var.q(user);
        } else if (chat != null) {
            bc0Var.p(chat);
        } else {
            bc0Var.j(this.n, "#", null, null);
        }
        if (user != null) {
            str2 = ogc.r(user);
        } else {
            str2 = chat.title;
        }
        pf0Var.k(str2);
        if (this.h != null) {
            draVar.setTextColor(this.s);
            draVar.l(this.h, false);
            if (ne0Var != null) {
                ne0Var.g(user, bc0Var);
            }
        } else if (user != null) {
            if (user.bot) {
                draVar.setTextColor(this.s);
                if (user.bot_chat_history) {
                    draVar.l(ve6.M0(2131752919, null), false);
                } else {
                    draVar.l(ve6.M0(2131752920, null), false);
                }
            } else {
                long j = user.id;
                int i = this.r;
                if (j != bgc.h(i).e() && (((userStatus = user.status) == null || userStatus.expires <= ConnectionsManager.getInstance(i).getCurrentTime()) && !fg7.s1(i).a0.containsKey(Long.valueOf(user.id)))) {
                    draVar.setTextColor(this.s);
                    draVar.l(ve6.d0(i, user, null, null), false);
                } else {
                    draVar.setTextColor(this.w);
                    draVar.l(ve6.M0(2131747545, null), false);
                }
            }
            ne0Var.g(user, bc0Var);
        } else if (chat != null) {
            draVar.setTextColor(this.s);
            if (ae2.T(chat) && !chat.megagroup) {
                int i2 = chat.participants_count;
                if (i2 != 0) {
                    draVar.l(ve6.G(i2, "Subscribers", new Object[0]), false);
                } else if (!ae2.t0(chat)) {
                    draVar.l(ve6.M0(2131752291, null), false);
                } else {
                    draVar.l(ve6.M0(2131752280, null), false);
                }
            } else {
                int i3 = chat.participants_count;
                if (i3 != 0) {
                    draVar.l(ve6.G(i3, "Members", new Object[0]), false);
                } else if (chat.has_geo) {
                    draVar.l(ve6.M0(2131748388, null), false);
                } else if (!ae2.t0(chat)) {
                    draVar.l(ve6.M0(2131748387, null), false);
                } else {
                    draVar.l(ve6.M0(2131748384, null), false);
                }
            }
            ne0Var.g(chat, bc0Var);
        } else {
            ne0Var.setImageDrawable(bc0Var);
        }
        if (chat != null && chat.forum) {
            f = 14.0f;
        } else {
            f = 24.0f;
        }
        ne0Var.setRoundRadius(gl.M(f));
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(70.0f), 1073741824));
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
            ysb ysbVar = this.a;
            if (this.x) {
                this.s = ctb.v0(ctb.y6, ysbVar);
                this.w = ctb.v0(ctb.n6, ysbVar);
            }
            dra draVar = this.d;
            if (draVar != null) {
                int textColor = draVar.getTextColor();
                if (textColor == i4 && i4 != (i2 = this.w)) {
                    draVar.setTextColor(i2);
                } else if (textColor == i3 && i3 != (i = this.s)) {
                    draVar.setTextColor(i);
                }
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setCheckDisabled(boolean z) {
    }
}
