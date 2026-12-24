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
public final class yac extends e {
    public zv1 E;
    public int F;
    public qo G;
    public long a;
    public long b;
    public long c;
    public jxb d;
    public EditTextBoldCursor e;
    public xac f;
    public mf0[] h;
    public String n;
    public boolean r;
    public jp2 s;
    public vl9 w;
    public TLRPC.TL_forumTopic x;
    public ms4 y;

    public static yac f0(long j, long j2) {
        Bundle k = j47.k(j, "chat_id");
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
            aVar.setTitle(wi6.M0(2131751172, null));
        } else {
            aVar.setTitle(wi6.M0(2131747913, null));
        }
        this.actionBar.setBackButtonImage(2131231248);
        this.actionBar.setActionBarMenuOnItemClick(new uac(this));
        TLRPC.TL_forumTopic tL_forumTopic2 = this.x;
        a aVar2 = this.actionBar;
        if (tL_forumTopic2 == null) {
            aVar2.w().d(1, wi6.M0(2131751709, null));
        } else {
            aVar2.w().a(2, 2131231250);
        }
        a aVar3 = this.actionBar;
        int i = p0c.U6;
        r1c.h(i, getResourceProvider(), aVar3);
        this.actionBar.setCastShadows(false);
        oya oyaVar = new oya(context, null);
        this.fragmentView = oyaVar;
        r1c.h(i, getResourceProvider(), oyaVar);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        oyaVar.addView(linearLayout);
        jm5 jm5Var = new jm5(context);
        TLRPC.TL_forumTopic tL_forumTopic3 = this.x;
        if (tL_forumTopic3 != null && tL_forumTopic3.id == 1) {
            jm5Var.setText(wi6.M0(2131751705, null));
        } else {
            jm5Var.setText(wi6.M0(2131751657, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.e = editTextBoldCursor;
        editTextBoldCursor.setHintText(wi6.M0(2131751069, null));
        r1c.A(this.e, p0c.Ge, getResourceProvider());
        r1c.X(this.e, p0c.Fe, getResourceProvider());
        this.e.setPadding(bm.M(0.0f), this.e.getPaddingTop(), bm.M(0.0f), this.e.getPaddingBottom());
        this.e.setBackground(null);
        this.e.setSingleLine(true);
        EditTextBoldCursor editTextBoldCursor2 = this.e;
        editTextBoldCursor2.setInputType(editTextBoldCursor2.getInputType() | 16384);
        frameLayout.addView(this.e, o6f.d(-1, -1.0f, 0, 51.0f, 4.0f, 21.0f, 4.0f));
        this.e.addTextChangedListener(new fn6(this, (byte) 21));
        wac wacVar = new wac(context, (byte) 0);
        wacVar.setOnClickListener(new View.OnClickListener(this) {
            public final yac b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                jxb jxbVar;
                byte b = r2;
                yac yacVar = this.b;
                switch (b) {
                    case 0:
                        if (yacVar.b == 0 && yacVar.x == null) {
                            ms4 ms4Var = yacVar.y;
                            int i2 = ms4Var.e + 1;
                            ms4Var.e = i2;
                            int[] iArr = ms4.k;
                            if (i2 > 5) {
                                ms4Var.e = 0;
                                i2 = 0;
                            }
                            int[] iArr2 = ms4Var.h;
                            int i3 = iArr[i2];
                            ms4Var.i = i3;
                            ms4Var.h = (int[]) ms4.l.get(i3);
                            if (p0c.I.o()) {
                                ms4Var.h = new int[]{fp2.f(0.2f, ms4Var.h[0], -1), fp2.f(0.2f, ms4Var.h[1], -1)};
                            }
                            ms4Var.invalidateSelf();
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat.addUpdateListener(new fl(ms4Var, iArr2, (byte) 18));
                            ofFloat.setDuration(200L);
                            ofFloat.start();
                            yacVar.F = iArr[ms4Var.e];
                            return;
                        }
                        return;
                    default:
                        yacVar.d.setChecked(!jxbVar.d.h);
                        return;
                }
            }
        });
        for (int i2 = 0; i2 < 2; i2++) {
            mf0 mf0Var = new mf0(context);
            mf0VarArr[i2] = mf0Var;
            wacVar.addView(mf0Var, o6f.e(28, 28, 17));
        }
        frameLayout.addView(wacVar, o6f.d(40, 40.0f, 16, 10.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.addView(jm5Var);
        linearLayout2.addView(frameLayout);
        int M = bm.M(16.0f);
        int i3 = p0c.X5;
        Drawable b0 = p0c.b0(M, getThemedColor(i3));
        n1c M2 = r1c.M(i3);
        k0c resourceProvider = getResourceProvider();
        linearLayout2.setBackground(b0);
        r1c.j(linearLayout2, b0, M2, null, resourceProvider);
        linearLayout.addView(linearLayout2, o6f.t(-1, -2, 48, 9, 1, 9, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        TLRPC.TL_forumTopic tL_forumTopic4 = this.x;
        if (tL_forumTopic4 != null && tL_forumTopic4.id == 1) {
            ImageView k = ho4.k(context, 2131232158);
            r1c.s(k, p0c.ld, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            wacVar.addView(k, o6f.e(22, 22, 17));
            frameLayout2.addView(new View(context), o6f.c(8.0f, -1));
            FrameLayout frameLayout3 = new FrameLayout(context);
            InsetDrawable b02 = p0c.b0(bm.M(16.0f), getThemedColor(i3));
            n1c M3 = r1c.M(i3);
            k0c resourceProvider2 = getResourceProvider();
            frameLayout3.setBackground(b02);
            r1c.j(frameLayout3, b02, M3, null, resourceProvider2);
            jxb jxbVar = new jxb(context);
            this.d = jxbVar;
            jxbVar.getCheckBox().setDrawIconType(0);
            this.d.d(wi6.M0(2131751171, null), !this.x.hidden, false, false);
            jxb jxbVar2 = this.d;
            int themedColor = getThemedColor(i3);
            int i4 = p0c.c6;
            r1c.R(jxbVar2, p0c.X(themedColor, getThemedColor(i4), 16, 16), r1c.M(i3), r1c.M(i4), getResourceProvider());
            this.d.setOnClickListener(new View.OnClickListener(this) {
                public final yac b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    jxb jxbVar3;
                    byte b = r2;
                    yac yacVar = this.b;
                    switch (b) {
                        case 0:
                            if (yacVar.b == 0 && yacVar.x == null) {
                                ms4 ms4Var = yacVar.y;
                                int i22 = ms4Var.e + 1;
                                ms4Var.e = i22;
                                int[] iArr = ms4.k;
                                if (i22 > 5) {
                                    ms4Var.e = 0;
                                    i22 = 0;
                                }
                                int[] iArr2 = ms4Var.h;
                                int i32 = iArr[i22];
                                ms4Var.i = i32;
                                ms4Var.h = (int[]) ms4.l.get(i32);
                                if (p0c.I.o()) {
                                    ms4Var.h = new int[]{fp2.f(0.2f, ms4Var.h[0], -1), fp2.f(0.2f, ms4Var.h[1], -1)};
                                }
                                ms4Var.invalidateSelf();
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                ofFloat.addUpdateListener(new fl(ms4Var, iArr2, (byte) 18));
                                ofFloat.setDuration(200L);
                                ofFloat.start();
                                yacVar.F = iArr[ms4Var.e];
                                return;
                            }
                            return;
                        default:
                            yacVar.d.setChecked(!jxbVar3.d.h);
                            return;
                    }
                }
            });
            frameLayout3.addView(this.d, o6f.e(-1, 50, 119));
            frameLayout2.addView(frameLayout3, o6f.d(-1, 56.0f, 48, 9.0f, 8.0f, 9.0f, 0.0f));
            wxb wxbVar = new wxb(context);
            wxbVar.setText(wi6.M0(2131751170, null));
            frameLayout2.addView(wxbVar, o6f.d(-1, -2.0f, 48, 0.0f, 58.0f, 0.0f, 0.0f));
        } else {
            xac xacVar = new xac(this, this, getParentActivity());
            this.f = xacVar;
            xacVar.setAnimationsEnabled(this.fragmentBeginToShow);
            this.f.setClipChildren(false);
            frameLayout2.addView(this.f, o6f.d(-1, -1.0f, 0, 12.0f, 12.0f, 12.0f, 12.0f));
            jp2 d = ps4.d(this.F, "");
            this.y = (ms4) d.a;
            this.w = new vl9(context);
            jp2 jp2Var = new jp2(d, this.w, 0, 0);
            jp2Var.x = true;
            this.f.setForumIconDrawable(jp2Var);
            this.s = jp2Var;
            vl9 vl9Var = this.w;
            mf0 mf0Var2 = mf0VarArr[0];
            ArrayList arrayList = vl9Var.n;
            if (!arrayList.contains(mf0Var2)) {
                arrayList.add(mf0Var2);
            }
            vl9 vl9Var2 = this.w;
            mf0 mf0Var3 = mf0VarArr[1];
            ArrayList arrayList2 = vl9Var2.n;
            if (!arrayList2.contains(mf0Var3)) {
                arrayList2.add(mf0Var3);
            }
            mf0VarArr[0].setImageDrawable(this.s);
            bm.X3(mf0VarArr[0], true, 1.0f, true, false);
            bm.X3(mf0VarArr[1], false, 1.0f, true, false);
            this.y.d.add(mf0VarArr[0]);
            this.y.d.add(mf0VarArr[1]);
        }
        linearLayout.addView(frameLayout2, o6f.c(-1.0f, -1));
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
                        j41.b0(this).r(e, bm.W2(wi6.M0(2131743341, null)), wi6.M0(2131746627, null), new tac(this, (byte) 0)).j();
                        return;
                    }
                    return;
                }
                this.b = longValue;
                if (longValue != 0) {
                    qm qmVar = new qm(10, this.currentAccount, longValue);
                    qmVar.setColorFilter(p0c.p3);
                    mf0VarArr[1].setAnimatedEmojiDrawable(qmVar);
                    mf0VarArr[1].setImageDrawable(null);
                } else {
                    w96 w96Var = new w96(1, null);
                    w96Var.a(this.n);
                    this.w.b(w96Var, false);
                    mf0VarArr[1].setImageDrawable(this.s);
                    mf0VarArr[1].setAnimatedEmojiDrawable(null);
                }
                mf0 mf0Var = mf0VarArr[0];
                mf0 mf0Var2 = mf0VarArr[1];
                mf0VarArr[0] = mf0Var2;
                mf0VarArr[1] = mf0Var;
                bm.X3(mf0Var2, true, 0.5f, true, true);
                bm.X3(mf0VarArr[1], false, 0.5f, true, true);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        this.a = -this.arguments.getLong("chat_id");
        long j = this.arguments.getLong("topic_id", 0L);
        this.c = j;
        if (j != 0) {
            TLRPC.TL_forumTopic g = getMessagesController().j4.g(-this.a, this.c);
            this.x = g;
            if (g == null) {
                return false;
            }
            this.F = g.icon_color;
        } else {
            this.F = ms4.k[Math.abs(Utilities.b.nextInt() % 6)];
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onResume() {
        super.onResume();
        this.e.requestFocus();
        bm.I3(this.e);
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (!z && this.r) {
            removeSelfFromStack();
        }
        this.G.e();
        xac xacVar = this.f;
        if (xacVar != null) {
            xacVar.setAnimationsEnabled(this.fragmentBeginToShow);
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
