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
public final class y7c extends e {
    public gw1 E;
    public int F;
    public qo G;
    public long a;
    public long b;
    public long c;
    public sub d;
    public EditTextBoldCursor e;
    public x7c f;
    public mf0[] h;
    public String n;
    public boolean r;
    public lp2 s;
    public uj9 w;
    public TLRPC.TL_forumTopic x;
    public js4 y;

    public static y7c g0(long j, long j2) {
        Bundle k = a37.k(j, "chat_id");
        k.putLong("topic_id", j2);
        ?? eVar = new e(k);
        eVar.h = new mf0[2];
        eVar.n = "";
        eVar.G = new qo((int[]) null);
        return eVar;
    }

    @Override
    public final View createView(Context context) {
        mf0[] mf0VarArr = this.h;
        TLRPC.TL_forumTopic tL_forumTopic = this.x;
        a aVar = this.actionBar;
        if (tL_forumTopic != null) {
            aVar.setTitle(fi6.M0(2131751175, null));
        } else {
            aVar.setTitle(fi6.M0(2131747962, null));
        }
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setActionBarMenuOnItemClick(new u7c(this));
        TLRPC.TL_forumTopic tL_forumTopic2 = this.x;
        a aVar2 = this.actionBar;
        if (tL_forumTopic2 == null) {
            aVar2.x().d(1, fi6.M0(2131751712, null));
        } else {
            aVar2.x().a(2, 2131231248);
        }
        a aVar3 = this.actionBar;
        int i = vxb.U6;
        xyb.h(i, getResourceProvider(), aVar3);
        this.actionBar.setCastShadows(false);
        jwa jwaVar = new jwa(context, null);
        this.fragmentView = jwaVar;
        xyb.h(i, getResourceProvider(), jwaVar);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        jwaVar.addView(linearLayout);
        tl5 tl5Var = new tl5(context);
        TLRPC.TL_forumTopic tL_forumTopic3 = this.x;
        if (tL_forumTopic3 != null && tL_forumTopic3.id == 1) {
            tl5Var.setText(fi6.M0(2131751708, null));
        } else {
            tl5Var.setText(fi6.M0(2131751660, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.e = editTextBoldCursor;
        editTextBoldCursor.setHintText(fi6.M0(2131751072, null));
        xyb.A(this.e, vxb.Ge, getResourceProvider());
        xyb.X(this.e, vxb.Fe, getResourceProvider());
        this.e.setPadding(bm.M(0.0f), this.e.getPaddingTop(), bm.M(0.0f), this.e.getPaddingBottom());
        this.e.setBackground(null);
        this.e.setSingleLine(true);
        EditTextBoldCursor editTextBoldCursor2 = this.e;
        editTextBoldCursor2.setInputType(editTextBoldCursor2.getInputType() | 16384);
        frameLayout.addView(this.e, x2f.d(-1, -1.0f, 0, 51.0f, 4.0f, 21.0f, 4.0f));
        this.e.addTextChangedListener(new nm6(this, (byte) 21));
        w7c w7cVar = new w7c(context, (byte) 0);
        w7cVar.setOnClickListener(new View.OnClickListener(this) {
            public final y7c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                sub subVar;
                byte b = r2;
                y7c y7cVar = this.b;
                switch (b) {
                    case 0:
                        if (y7cVar.b == 0 && y7cVar.x == null) {
                            js4 js4Var = y7cVar.y;
                            int i2 = js4Var.e + 1;
                            js4Var.e = i2;
                            int[] iArr = js4.k;
                            if (i2 > 5) {
                                js4Var.e = 0;
                                i2 = 0;
                            }
                            int[] iArr2 = js4Var.h;
                            int i3 = iArr[i2];
                            js4Var.i = i3;
                            js4Var.h = (int[]) js4.l.get(i3);
                            if (vxb.I.o()) {
                                js4Var.h = new int[]{hp2.f(0.2f, js4Var.h[0], -1), hp2.f(0.2f, js4Var.h[1], -1)};
                            }
                            js4Var.invalidateSelf();
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat.addUpdateListener(new fl(js4Var, iArr2, (byte) 18));
                            ofFloat.setDuration(200L);
                            ofFloat.start();
                            y7cVar.F = iArr[js4Var.e];
                            return;
                        }
                        return;
                    default:
                        y7cVar.d.setChecked(!subVar.d.h);
                        return;
                }
            }
        });
        for (int i2 = 0; i2 < 2; i2++) {
            mf0 mf0Var = new mf0(context);
            mf0VarArr[i2] = mf0Var;
            w7cVar.addView(mf0Var, x2f.e(28, 28, 17));
        }
        frameLayout.addView(w7cVar, x2f.d(40, 40.0f, 16, 10.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.addView(tl5Var);
        linearLayout2.addView(frameLayout);
        int M = bm.M(16.0f);
        int i3 = vxb.X5;
        Drawable a0 = vxb.a0(M, getThemedColor(i3));
        tyb M2 = xyb.M(i3);
        rxb resourceProvider = getResourceProvider();
        linearLayout2.setBackground(a0);
        xyb.j(linearLayout2, a0, M2, null, resourceProvider);
        linearLayout.addView(linearLayout2, x2f.t(-1, -2, 48, 9, 1, 9, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        TLRPC.TL_forumTopic tL_forumTopic4 = this.x;
        if (tL_forumTopic4 != null && tL_forumTopic4.id == 1) {
            ImageView k = go4.k(context, 2131232154);
            xyb.s(k, vxb.ld, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            w7cVar.addView(k, x2f.e(22, 22, 17));
            frameLayout2.addView(new View(context), x2f.c(8.0f, -1));
            FrameLayout frameLayout3 = new FrameLayout(context);
            InsetDrawable a02 = vxb.a0(bm.M(16.0f), getThemedColor(i3));
            tyb M3 = xyb.M(i3);
            rxb resourceProvider2 = getResourceProvider();
            frameLayout3.setBackground(a02);
            xyb.j(frameLayout3, a02, M3, null, resourceProvider2);
            sub subVar = new sub(context);
            this.d = subVar;
            subVar.getCheckBox().setDrawIconType(0);
            this.d.d(fi6.M0(2131751174, null), !this.x.hidden, false, false);
            sub subVar2 = this.d;
            int themedColor = getThemedColor(i3);
            int i4 = vxb.c6;
            xyb.R(subVar2, vxb.W(themedColor, getThemedColor(i4), 16, 16), xyb.M(i3), xyb.M(i4), getResourceProvider());
            this.d.setOnClickListener(new View.OnClickListener(this) {
                public final y7c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    sub subVar3;
                    byte b = r2;
                    y7c y7cVar = this.b;
                    switch (b) {
                        case 0:
                            if (y7cVar.b == 0 && y7cVar.x == null) {
                                js4 js4Var = y7cVar.y;
                                int i22 = js4Var.e + 1;
                                js4Var.e = i22;
                                int[] iArr = js4.k;
                                if (i22 > 5) {
                                    js4Var.e = 0;
                                    i22 = 0;
                                }
                                int[] iArr2 = js4Var.h;
                                int i32 = iArr[i22];
                                js4Var.i = i32;
                                js4Var.h = (int[]) js4.l.get(i32);
                                if (vxb.I.o()) {
                                    js4Var.h = new int[]{hp2.f(0.2f, js4Var.h[0], -1), hp2.f(0.2f, js4Var.h[1], -1)};
                                }
                                js4Var.invalidateSelf();
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                ofFloat.addUpdateListener(new fl(js4Var, iArr2, (byte) 18));
                                ofFloat.setDuration(200L);
                                ofFloat.start();
                                y7cVar.F = iArr[js4Var.e];
                                return;
                            }
                            return;
                        default:
                            y7cVar.d.setChecked(!subVar3.d.h);
                            return;
                    }
                }
            });
            frameLayout3.addView(this.d, x2f.e(-1, 50, 119));
            frameLayout2.addView(frameLayout3, x2f.d(-1, 56.0f, 48, 9.0f, 8.0f, 9.0f, 0.0f));
            fvb fvbVar = new fvb(context);
            fvbVar.setText(fi6.M0(2131751173, null));
            frameLayout2.addView(fvbVar, x2f.d(-1, -2.0f, 48, 0.0f, 58.0f, 0.0f, 0.0f));
        } else {
            x7c x7cVar = new x7c(this, this, getParentActivity());
            this.f = x7cVar;
            x7cVar.setAnimationsEnabled(this.fragmentBeginToShow);
            this.f.setClipChildren(false);
            frameLayout2.addView(this.f, x2f.d(-1, -1.0f, 0, 12.0f, 12.0f, 12.0f, 12.0f));
            lp2 d = ms4.d(this.F, "");
            this.y = (js4) d.a;
            this.w = new uj9(context);
            lp2 lp2Var = new lp2(d, this.w, 0, 0);
            lp2Var.x = true;
            this.f.setForumIconDrawable(lp2Var);
            this.s = lp2Var;
            uj9 uj9Var = this.w;
            mf0 mf0Var2 = mf0VarArr[0];
            ArrayList arrayList = uj9Var.n;
            if (!arrayList.contains(mf0Var2)) {
                arrayList.add(mf0Var2);
            }
            uj9 uj9Var2 = this.w;
            mf0 mf0Var3 = mf0VarArr[1];
            ArrayList arrayList2 = uj9Var2.n;
            if (!arrayList2.contains(mf0Var3)) {
                arrayList2.add(mf0Var3);
            }
            mf0VarArr[0].setImageDrawable(this.s);
            bm.W3(mf0VarArr[0], true, 1.0f, true, false);
            bm.W3(mf0VarArr[1], false, 1.0f, true, false);
            this.y.d.add(mf0VarArr[0]);
            this.y.d.add(mf0VarArr[1]);
        }
        linearLayout.addView(frameLayout2, x2f.c(-1.0f, -1));
        TLRPC.TL_forumTopic tL_forumTopic5 = this.x;
        if (tL_forumTopic5 != null) {
            this.e.setText(tL_forumTopic5.title);
            h0(Long.valueOf(this.x.icon_emoji_id), true);
        } else {
            h0(0L, true);
        }
        return this.fragmentView;
    }

    public final void h0(Long l, boolean z) {
        long longValue;
        mf0[] mf0VarArr = this.h;
        if (this.f != null && this.w != null) {
            if (l == null) {
                longValue = 0;
            } else {
                longValue = l.longValue();
            }
            this.f.setSelected(Long.valueOf(longValue));
            if (this.b != longValue) {
                if (!z && longValue != 0 && !getUserConfig().p()) {
                    TLRPC.Document e = qm.e(this.currentAccount, l.longValue());
                    if (e != null) {
                        m41.b0(this).r(e, bm.V2(fi6.M0(2131743422, null)), fi6.M0(2131746677, null), new t7c(this, (byte) 0)).j();
                        return;
                    }
                    return;
                }
                this.b = longValue;
                if (longValue != 0) {
                    qm qmVar = new qm(10, this.currentAccount, longValue);
                    qmVar.setColorFilter(vxb.p3);
                    mf0VarArr[1].setAnimatedEmojiDrawable(qmVar);
                    mf0VarArr[1].setImageDrawable(null);
                } else {
                    f96 f96Var = new f96(1, null);
                    f96Var.a(this.n);
                    this.w.b(f96Var, false);
                    mf0VarArr[1].setImageDrawable(this.s);
                    mf0VarArr[1].setAnimatedEmojiDrawable(null);
                }
                mf0 mf0Var = mf0VarArr[0];
                mf0 mf0Var2 = mf0VarArr[1];
                mf0VarArr[0] = mf0Var2;
                mf0VarArr[1] = mf0Var;
                bm.W3(mf0Var2, true, 0.5f, true, true);
                bm.W3(mf0VarArr[1], false, 0.5f, true, true);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        this.a = -this.arguments.getLong("chat_id");
        long j = this.arguments.getLong("topic_id", 0L);
        this.c = j;
        if (j != 0) {
            TLRPC.TL_forumTopic f = getMessagesController().j4.f(-this.a, this.c);
            this.x = f;
            if (f == null) {
                return false;
            }
            this.F = f.icon_color;
        } else {
            this.F = js4.k[Math.abs(Utilities.b.nextInt() % 6)];
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onResume() {
        super.onResume();
        this.e.requestFocus();
        bm.H3(this.e);
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (!z && this.r) {
            removeSelfFromStack();
        }
        this.G.e();
        x7c x7cVar = this.f;
        if (x7cVar != null) {
            x7cVar.setAnimationsEnabled(this.fragmentBeginToShow);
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
