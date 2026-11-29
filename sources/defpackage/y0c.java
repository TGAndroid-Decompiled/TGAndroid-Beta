package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class y0c extends e {
    public zv1 E;
    public int F;
    public qo G;
    public long a;
    public long b;
    public long c;
    public wnb d;
    public EditTextBoldCursor e;
    public x0c f;
    public df0[] h;
    public String n;
    public boolean r;
    public go2 s;
    public qd9 w;
    public TLRPC.TL_forumTopic x;
    public rp4 y;

    public static y0c f0(long j, long j2) {
        Bundle k = ow6.k(j, "chat_id");
        k.putLong("topic_id", j2);
        ?? eVar = new e(k);
        eVar.h = new df0[2];
        eVar.n = "";
        eVar.G = new qo((int[]) null);
        return eVar;
    }

    @Override
    public final View createView(Context context) {
        df0[] df0VarArr = this.h;
        TLRPC.TL_forumTopic tL_forumTopic = this.x;
        a aVar = this.actionBar;
        if (tL_forumTopic != null) {
            aVar.setTitle(nd6.M0(2131751149, null));
        } else {
            aVar.setTitle(nd6.M0(2131747973, null));
        }
        this.actionBar.setBackButtonImage(2131231244);
        this.actionBar.setActionBarMenuOnItemClick(new u0c(this));
        TLRPC.TL_forumTopic tL_forumTopic2 = this.x;
        a aVar2 = this.actionBar;
        if (tL_forumTopic2 == null) {
            aVar2.u().e(1, nd6.M0(2131751686, null));
        } else {
            aVar2.u().a(2, 2131231246);
        }
        a aVar3 = this.actionBar;
        int i = brb.a7;
        asb.h(i, getResourceProvider(), aVar3);
        this.actionBar.setCastShadows(false);
        rpa rpaVar = new rpa(context, null);
        this.fragmentView = rpaVar;
        asb.h(i, getResourceProvider(), rpaVar);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        rpaVar.addView(linearLayout);
        fh5 fh5Var = new fh5(context);
        TLRPC.TL_forumTopic tL_forumTopic3 = this.x;
        if (tL_forumTopic3 != null && tL_forumTopic3.id == 1) {
            fh5Var.setText(nd6.M0(2131751682, null));
        } else {
            fh5Var.setText(nd6.M0(2131751634, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.e = editTextBoldCursor;
        editTextBoldCursor.setHintText(nd6.M0(2131751046, null));
        asb.A(this.e, brb.Me, getResourceProvider());
        asb.X(this.e, brb.Le, getResourceProvider());
        this.e.setPadding(hm.L(0.0f), this.e.getPaddingTop(), hm.L(0.0f), this.e.getPaddingBottom());
        this.e.setBackground(null);
        this.e.setSingleLine(true);
        EditTextBoldCursor editTextBoldCursor2 = this.e;
        editTextBoldCursor2.setInputType(editTextBoldCursor2.getInputType() | 16384);
        frameLayout.addView(this.e, dve.d(-1, -1.0f, 0, 51.0f, 4.0f, 21.0f, 4.0f));
        this.e.addTextChangedListener(new ti6(this, (byte) 20));
        w0c w0cVar = new w0c(context, (byte) 0);
        w0cVar.setOnClickListener(new View.OnClickListener(this) {
            public final y0c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                wnb wnbVar;
                byte b = r2;
                y0c y0cVar = this.b;
                switch (b) {
                    case 0:
                        if (y0cVar.b == 0 && y0cVar.x == null) {
                            rp4 rp4Var = y0cVar.y;
                            int i2 = rp4Var.e + 1;
                            rp4Var.e = i2;
                            int[] iArr = rp4.k;
                            if (i2 > 5) {
                                rp4Var.e = 0;
                                i2 = 0;
                            }
                            int[] iArr2 = rp4Var.h;
                            int i3 = iArr[i2];
                            rp4Var.i = i3;
                            rp4Var.h = (int[]) rp4.l.get(i3);
                            if (brb.I.o()) {
                                rp4Var.h = new int[]{co2.f(0.2f, rp4Var.h[0], -1), co2.f(0.2f, rp4Var.h[1], -1)};
                            }
                            rp4Var.invalidateSelf();
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat.addUpdateListener(new ll(rp4Var, iArr2, (byte) 15));
                            ofFloat.setDuration(200L);
                            ofFloat.start();
                            y0cVar.F = iArr[rp4Var.e];
                            return;
                        }
                        return;
                    default:
                        y0cVar.d.setChecked(!wnbVar.d.h);
                        return;
                }
            }
        });
        for (int i2 = 0; i2 < 2; i2++) {
            df0 df0Var = new df0(context);
            df0VarArr[i2] = df0Var;
            w0cVar.addView(df0Var, dve.e(28, 28, 17));
        }
        frameLayout.addView(w0cVar, dve.d(40, 40.0f, 16, 10.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.addView(fh5Var);
        linearLayout2.addView(frameLayout);
        int L = hm.L(16.0f);
        int i3 = brb.d6;
        Drawable d0 = brb.d0(L, getThemedColor(i3));
        wrb M = asb.M(i3);
        wqb resourceProvider = getResourceProvider();
        linearLayout2.setBackground(d0);
        asb.j(linearLayout2, d0, M, null, resourceProvider);
        linearLayout.addView(linearLayout2, dve.t(-1, -2, 48, 9, 1, 9, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        TLRPC.TL_forumTopic tL_forumTopic4 = this.x;
        if (tL_forumTopic4 != null && tL_forumTopic4.id == 1) {
            ImageView k = te4.k(context, 2131232150);
            asb.s(k, brb.rd, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            w0cVar.addView(k, dve.e(22, 22, 17));
            frameLayout2.addView(new View(context), dve.c(8.0f, -1));
            FrameLayout frameLayout3 = new FrameLayout(context);
            InsetDrawable d02 = brb.d0(hm.L(16.0f), getThemedColor(i3));
            wrb M2 = asb.M(i3);
            wqb resourceProvider2 = getResourceProvider();
            frameLayout3.setBackground(d02);
            asb.j(frameLayout3, d02, M2, null, resourceProvider2);
            wnb wnbVar = new wnb(context);
            this.d = wnbVar;
            wnbVar.getCheckBox().setDrawIconType(0);
            this.d.d(nd6.M0(2131751148, null), !this.x.hidden, false, false);
            wnb wnbVar2 = this.d;
            int themedColor = getThemedColor(i3);
            int i4 = brb.i6;
            asb.R(wnbVar2, brb.Z(themedColor, getThemedColor(i4), 16, 16), asb.M(i3), asb.M(i4), getResourceProvider());
            this.d.setOnClickListener(new View.OnClickListener(this) {
                public final y0c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    wnb wnbVar3;
                    byte b = r2;
                    y0c y0cVar = this.b;
                    switch (b) {
                        case 0:
                            if (y0cVar.b == 0 && y0cVar.x == null) {
                                rp4 rp4Var = y0cVar.y;
                                int i22 = rp4Var.e + 1;
                                rp4Var.e = i22;
                                int[] iArr = rp4.k;
                                if (i22 > 5) {
                                    rp4Var.e = 0;
                                    i22 = 0;
                                }
                                int[] iArr2 = rp4Var.h;
                                int i32 = iArr[i22];
                                rp4Var.i = i32;
                                rp4Var.h = (int[]) rp4.l.get(i32);
                                if (brb.I.o()) {
                                    rp4Var.h = new int[]{co2.f(0.2f, rp4Var.h[0], -1), co2.f(0.2f, rp4Var.h[1], -1)};
                                }
                                rp4Var.invalidateSelf();
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                ofFloat.addUpdateListener(new ll(rp4Var, iArr2, (byte) 15));
                                ofFloat.setDuration(200L);
                                ofFloat.start();
                                y0cVar.F = iArr[rp4Var.e];
                                return;
                            }
                            return;
                        default:
                            y0cVar.d.setChecked(!wnbVar3.d.h);
                            return;
                    }
                }
            });
            frameLayout3.addView(this.d, dve.e(-1, 50, 119));
            frameLayout2.addView(frameLayout3, dve.d(-1, 56.0f, 48, 9.0f, 8.0f, 9.0f, 0.0f));
            job jobVar = new job(context);
            jobVar.setText(nd6.M0(2131751147, null));
            frameLayout2.addView(jobVar, dve.d(-1, -2.0f, 48, 0.0f, 58.0f, 0.0f, 0.0f));
        } else {
            x0c x0cVar = new x0c(this, this, getParentActivity());
            this.f = x0cVar;
            x0cVar.setAnimationsEnabled(this.fragmentBeginToShow);
            this.f.setClipChildren(false);
            frameLayout2.addView(this.f, dve.d(-1, -1.0f, 0, 12.0f, 12.0f, 12.0f, 12.0f));
            go2 e = up4.e(this.F, "");
            this.y = (rp4) e.a;
            this.w = new qd9(context);
            go2 go2Var = new go2(e, this.w, 0, 0);
            go2Var.x = true;
            this.f.setForumIconDrawable(go2Var);
            this.s = go2Var;
            qd9 qd9Var = this.w;
            df0 df0Var2 = df0VarArr[0];
            ArrayList arrayList = qd9Var.n;
            if (!arrayList.contains(df0Var2)) {
                arrayList.add(df0Var2);
            }
            qd9 qd9Var2 = this.w;
            df0 df0Var3 = df0VarArr[1];
            ArrayList arrayList2 = qd9Var2.n;
            if (!arrayList2.contains(df0Var3)) {
                arrayList2.add(df0Var3);
            }
            df0VarArr[0].setImageDrawable(this.s);
            hm.T3(df0VarArr[0], true, 1.0f, true, false);
            hm.T3(df0VarArr[1], false, 1.0f, true, false);
            this.y.d.add(df0VarArr[0]);
            this.y.d.add(df0VarArr[1]);
        }
        linearLayout.addView(frameLayout2, dve.c(-1.0f, -1));
        TLRPC.TL_forumTopic tL_forumTopic5 = this.x;
        if (tL_forumTopic5 != null) {
            this.e.setText(tL_forumTopic5.title);
            g0(Long.valueOf(this.x.icon_emoji_id), true);
        } else {
            g0(0L, true);
        }
        return this.fragmentView;
    }

    public final void g0(Long l, boolean z) {
        long longValue;
        df0[] df0VarArr = this.h;
        if (this.f != null && this.w != null) {
            if (l == null) {
                longValue = 0;
            } else {
                longValue = l.longValue();
            }
            this.f.setSelected(Long.valueOf(longValue));
            if (this.b != longValue) {
                if (!z && longValue != 0 && !getUserConfig().p()) {
                    TLRPC.Document e = wm.e(this.currentAccount, l.longValue());
                    if (e != null) {
                        d41.b0(this).r(e, hm.S2(nd6.M0(2131743487, null)), nd6.M0(2131746730, null), new t0c(this, (byte) 0)).j();
                        return;
                    }
                    return;
                }
                this.b = longValue;
                if (longValue != 0) {
                    wm wmVar = new wm(10, this.currentAccount, longValue);
                    wmVar.setColorFilter(brb.v3);
                    df0VarArr[1].setAnimatedEmojiDrawable(wmVar);
                    df0VarArr[1].setImageDrawable(null);
                } else {
                    p46 p46Var = new p46(1, null);
                    p46Var.a(this.n);
                    this.w.b(p46Var, false);
                    df0VarArr[1].setImageDrawable(this.s);
                    df0VarArr[1].setAnimatedEmojiDrawable(null);
                }
                df0 df0Var = df0VarArr[0];
                df0 df0Var2 = df0VarArr[1];
                df0VarArr[0] = df0Var2;
                df0VarArr[1] = df0Var;
                hm.T3(df0Var2, true, 0.5f, true, true);
                hm.T3(df0VarArr[1], false, 0.5f, true, true);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        this.a = -this.arguments.getLong("chat_id");
        long j = this.arguments.getLong("topic_id", 0L);
        this.c = j;
        if (j != 0) {
            TLRPC.TL_forumTopic f = getMessagesController().h4.f(-this.a, this.c);
            this.x = f;
            if (f == null) {
                return false;
            }
            this.F = f.icon_color;
        } else {
            this.F = rp4.k[Math.abs(Utilities.b.nextInt() % 6)];
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onResume() {
        super.onResume();
        this.e.requestFocus();
        hm.E3(this.e);
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (!z && this.r) {
            removeSelfFromStack();
        }
        this.G.e();
        x0c x0cVar = this.f;
        if (x0cVar != null) {
            x0cVar.setAnimationsEnabled(this.fragmentBeginToShow);
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        if (z) {
            this.G.d();
        }
    }
}
