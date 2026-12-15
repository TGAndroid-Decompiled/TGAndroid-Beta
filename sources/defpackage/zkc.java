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
public final class zkc extends FrameLayout implements vxb {
    public final yxb a;
    public final mf0 b;
    public final og0 c;
    public final vva d;
    public final ImageView e;
    public final ad0 f;
    public String h;
    public int n;
    public final int r;
    public int s;
    public int w;
    public final boolean x;

    public zkc(Context context, yxb yxbVar) {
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
        this.r = dlc.t0;
        this.x = true;
        this.a = yxbVar;
        this.s = cyb.u0(cyb.s6, yxbVar);
        this.w = cyb.u0(cyb.h6, yxbVar);
        this.f = new ad0((yxb) null);
        mf0 mf0Var = new mf0(context);
        this.b = mf0Var;
        mf0Var.setRoundRadius(bm.M(24.0f));
        boolean z = hi6.a0;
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
        addView(mf0Var, h3f.d(48, 48.0f, i6, f, 11.0f, f2, 0.0f));
        og0 og0Var = new og0(context, (byte) 5);
        this.c = og0Var;
        rv7.i(og0Var);
        ezb.W(og0Var, cyb.A6, yxbVar);
        og0Var.setTextSize(17);
        if (hi6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        og0Var.setGravity(i2 | 48);
        boolean z2 = hi6.a0;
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
        addView(og0Var, h3f.d(-1, 20.0f, i7, f3, 14.5f, f4, 0.0f));
        vva vvaVar = new vva(context);
        this.d = vvaVar;
        vvaVar.setTextSize(14);
        if (hi6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        vvaVar.setGravity(i4 | 48);
        boolean z3 = hi6.a0;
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
        addView(vvaVar, h3f.d(-1, 20.0f, i8, f5, 37.5f, f6, 0.0f));
        ImageView imageView = new ImageView(context);
        this.e = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ezb.s(imageView, cyb.g6, yxbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setVisibility(8);
        boolean z4 = hi6.a0;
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
        addView(imageView, h3f.d(-2, -2.0f, i9, f7, 0.0f, f8, 0.0f));
    }

    public final void a(String str, TLObject tLObject) {
        TLRPC.Chat chat;
        TLRPC.User user;
        String str2;
        TLRPC.UserStatus userStatus;
        float f;
        mf0 mf0Var = this.b;
        vva vvaVar = this.d;
        og0 og0Var = this.c;
        if (tLObject == null && str == null) {
            this.h = null;
            og0Var.k("");
            vvaVar.l("", false);
            mf0Var.setImageDrawable(null);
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
        ad0 ad0Var = this.f;
        if (user != null) {
            ad0Var.q(user);
        } else if (chat != null) {
            ad0Var.p(chat);
        } else {
            ad0Var.j(this.n, "#", null, null);
        }
        if (user != null) {
            str2 = rlc.r(user);
        } else {
            str2 = chat.title;
        }
        og0Var.k(str2);
        if (this.h != null) {
            vvaVar.setTextColor(this.s);
            vvaVar.l(this.h, false);
            if (mf0Var != null) {
                mf0Var.g(user, ad0Var);
            }
        } else if (user != null) {
            if (user.bot) {
                vvaVar.setTextColor(this.s);
                if (user.bot_chat_history) {
                    vvaVar.l(hi6.M0(2131752921, null), false);
                } else {
                    vvaVar.l(hi6.M0(2131752922, null), false);
                }
            } else {
                long j = user.id;
                int i = this.r;
                if (j != dlc.h(i).e() && (((userStatus = user.status) == null || userStatus.expires <= ConnectionsManager.getInstance(i).getCurrentTime()) && !lj7.s1(i).c0.containsKey(Long.valueOf(user.id)))) {
                    vvaVar.setTextColor(this.s);
                    vvaVar.l(hi6.d0(i, user, null, null), false);
                } else {
                    vvaVar.setTextColor(this.w);
                    vvaVar.l(hi6.M0(2131747468, null), false);
                }
            }
            mf0Var.g(user, ad0Var);
        } else if (chat != null) {
            vvaVar.setTextColor(this.s);
            if (bf2.T(chat) && !chat.megagroup) {
                int i2 = chat.participants_count;
                if (i2 != 0) {
                    vvaVar.l(hi6.G(i2, "Subscribers", new Object[0]), false);
                } else if (!bf2.t0(chat)) {
                    vvaVar.l(hi6.M0(2131752293, null), false);
                } else {
                    vvaVar.l(hi6.M0(2131752282, null), false);
                }
            } else {
                int i3 = chat.participants_count;
                if (i3 != 0) {
                    vvaVar.l(hi6.G(i3, "Members", new Object[0]), false);
                } else if (chat.has_geo) {
                    vvaVar.l(hi6.M0(2131748360, null), false);
                } else if (!bf2.t0(chat)) {
                    vvaVar.l(hi6.M0(2131748359, null), false);
                } else {
                    vvaVar.l(hi6.M0(2131748356, null), false);
                }
            }
            mf0Var.g(chat, ad0Var);
        } else {
            mf0Var.setImageDrawable(ad0Var);
        }
        if (chat != null && chat.forum) {
            f = 14.0f;
        } else {
            f = 24.0f;
        }
        mf0Var.setRoundRadius(bm.M(f));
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(70.0f), 1073741824));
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
            yxb yxbVar = this.a;
            if (this.x) {
                this.s = cyb.u0(cyb.s6, yxbVar);
                this.w = cyb.u0(cyb.h6, yxbVar);
            }
            vva vvaVar = this.d;
            if (vvaVar != null) {
                int textColor = vvaVar.getTextColor();
                if (textColor == i4 && i4 != (i2 = this.w)) {
                    vvaVar.setTextColor(i2);
                } else if (textColor == i3 && i3 != (i = this.s)) {
                    vvaVar.setTextColor(i);
                }
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void setCheckDisabled(boolean z) {
    }
}
