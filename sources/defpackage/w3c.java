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
public final class w3c extends e {
    public cw1 E;
    public int F;
    public co G;
    public long a;
    public long b;
    public long c;
    public tqb d;
    public EditTextBoldCursor e;
    public v3c f;
    public bf0[] h;
    public String n;
    public boolean r;
    public qo2 s;
    public ig9 w;
    public TLRPC.TL_forumTopic x;
    public ir4 y;

    public static w3c f0(long j, long j2) {
        Bundle k = x07.k(j, "chat_id");
        k.putLong("topic_id", j2);
        ?? eVar = new e(k);
        eVar.h = new bf0[2];
        eVar.n = "";
        eVar.G = new co((int[]) null);
        return eVar;
    }

    @Override
    public final View createView(Context context) {
        bf0[] bf0VarArr = this.h;
        TLRPC.TL_forumTopic tL_forumTopic = this.x;
        a aVar = this.actionBar;
        if (tL_forumTopic != null) {
            aVar.setTitle(qf6.M0(2131751173, null));
        } else {
            aVar.setTitle(qf6.M0(2131747994, null));
        }
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setActionBarMenuOnItemClick(new s3c(this));
        TLRPC.TL_forumTopic tL_forumTopic2 = this.x;
        a aVar2 = this.actionBar;
        if (tL_forumTopic2 == null) {
            aVar2.w().e(1, qf6.M0(2131751710, null));
        } else {
            aVar2.w().a(2, 2131231248);
        }
        a aVar3 = this.actionBar;
        int i = wtb.a7;
        uub.h(i, getResourceProvider(), aVar3);
        this.actionBar.setCastShadows(false);
        psa psaVar = new psa(context, null);
        this.fragmentView = psaVar;
        uub.h(i, getResourceProvider(), psaVar);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        psaVar.addView(linearLayout);
        hj5 hj5Var = new hj5(context);
        TLRPC.TL_forumTopic tL_forumTopic3 = this.x;
        if (tL_forumTopic3 != null && tL_forumTopic3.id == 1) {
            hj5Var.setText(qf6.M0(2131751706, null));
        } else {
            hj5Var.setText(qf6.M0(2131751658, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.e = editTextBoldCursor;
        editTextBoldCursor.setHintText(qf6.M0(2131751070, null));
        uub.A(this.e, wtb.Me, getResourceProvider());
        uub.X(this.e, wtb.Le, getResourceProvider());
        this.e.setPadding(pl.M(0.0f), this.e.getPaddingTop(), pl.M(0.0f), this.e.getPaddingBottom());
        this.e.setBackground(null);
        this.e.setSingleLine(true);
        EditTextBoldCursor editTextBoldCursor2 = this.e;
        editTextBoldCursor2.setInputType(editTextBoldCursor2.getInputType() | 16384);
        frameLayout.addView(this.e, sye.d(-1, -1.0f, 0, 51.0f, 4.0f, 21.0f, 4.0f));
        this.e.addTextChangedListener(new ql6(this, (byte) 19));
        u3c u3cVar = new u3c(context, (byte) 0);
        u3cVar.setOnClickListener(new View.OnClickListener(this) {
            public final w3c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                tqb tqbVar;
                byte b = r2;
                w3c w3cVar = this.b;
                switch (b) {
                    case 0:
                        if (w3cVar.b == 0 && w3cVar.x == null) {
                            ir4 ir4Var = w3cVar.y;
                            int i2 = ir4Var.e + 1;
                            ir4Var.e = i2;
                            int[] iArr = ir4.k;
                            if (i2 > 5) {
                                ir4Var.e = 0;
                                i2 = 0;
                            }
                            int[] iArr2 = ir4Var.h;
                            int i3 = iArr[i2];
                            ir4Var.i = i3;
                            ir4Var.h = (int[]) ir4.l.get(i3);
                            if (wtb.I.o()) {
                                ir4Var.h = new int[]{mo2.f(0.2f, ir4Var.h[0], -1), mo2.f(0.2f, ir4Var.h[1], -1)};
                            }
                            ir4Var.invalidateSelf();
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat.addUpdateListener(new tk(ir4Var, iArr2, (byte) 16));
                            ofFloat.setDuration(200L);
                            ofFloat.start();
                            w3cVar.F = iArr[ir4Var.e];
                            return;
                        }
                        return;
                    default:
                        w3cVar.d.setChecked(!tqbVar.d.h);
                        return;
                }
            }
        });
        for (int i2 = 0; i2 < 2; i2++) {
            bf0 bf0Var = new bf0(context);
            bf0VarArr[i2] = bf0Var;
            u3cVar.addView(bf0Var, sye.e(28, 28, 17));
        }
        frameLayout.addView(u3cVar, sye.d(40, 40.0f, 16, 10.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.addView(hj5Var);
        linearLayout2.addView(frameLayout);
        int M = pl.M(16.0f);
        int i3 = wtb.d6;
        Drawable d0 = wtb.d0(M, getThemedColor(i3));
        qub M2 = uub.M(i3);
        stb resourceProvider = getResourceProvider();
        linearLayout2.setBackground(d0);
        uub.j(linearLayout2, d0, M2, null, resourceProvider);
        linearLayout.addView(linearLayout2, sye.t(-1, -2, 48, 9, 1, 9, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        TLRPC.TL_forumTopic tL_forumTopic4 = this.x;
        if (tL_forumTopic4 != null && tL_forumTopic4.id == 1) {
            ImageView k = en4.k(context, 2131232152);
            uub.s(k, wtb.rd, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            u3cVar.addView(k, sye.e(22, 22, 17));
            frameLayout2.addView(new View(context), sye.c(8.0f, -1));
            FrameLayout frameLayout3 = new FrameLayout(context);
            InsetDrawable d02 = wtb.d0(pl.M(16.0f), getThemedColor(i3));
            qub M3 = uub.M(i3);
            stb resourceProvider2 = getResourceProvider();
            frameLayout3.setBackground(d02);
            uub.j(frameLayout3, d02, M3, null, resourceProvider2);
            tqb tqbVar = new tqb(context);
            this.d = tqbVar;
            tqbVar.getCheckBox().setDrawIconType(0);
            this.d.d(qf6.M0(2131751172, null), !this.x.hidden, false, false);
            tqb tqbVar2 = this.d;
            int themedColor = getThemedColor(i3);
            int i4 = wtb.i6;
            uub.R(tqbVar2, wtb.Z(themedColor, getThemedColor(i4), 16, 16), uub.M(i3), uub.M(i4), getResourceProvider());
            this.d.setOnClickListener(new View.OnClickListener(this) {
                public final w3c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    tqb tqbVar3;
                    byte b = r2;
                    w3c w3cVar = this.b;
                    switch (b) {
                        case 0:
                            if (w3cVar.b == 0 && w3cVar.x == null) {
                                ir4 ir4Var = w3cVar.y;
                                int i22 = ir4Var.e + 1;
                                ir4Var.e = i22;
                                int[] iArr = ir4.k;
                                if (i22 > 5) {
                                    ir4Var.e = 0;
                                    i22 = 0;
                                }
                                int[] iArr2 = ir4Var.h;
                                int i32 = iArr[i22];
                                ir4Var.i = i32;
                                ir4Var.h = (int[]) ir4.l.get(i32);
                                if (wtb.I.o()) {
                                    ir4Var.h = new int[]{mo2.f(0.2f, ir4Var.h[0], -1), mo2.f(0.2f, ir4Var.h[1], -1)};
                                }
                                ir4Var.invalidateSelf();
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                ofFloat.addUpdateListener(new tk(ir4Var, iArr2, (byte) 16));
                                ofFloat.setDuration(200L);
                                ofFloat.start();
                                w3cVar.F = iArr[ir4Var.e];
                                return;
                            }
                            return;
                        default:
                            w3cVar.d.setChecked(!tqbVar3.d.h);
                            return;
                    }
                }
            });
            frameLayout3.addView(this.d, sye.e(-1, 50, 119));
            frameLayout2.addView(frameLayout3, sye.d(-1, 56.0f, 48, 9.0f, 8.0f, 9.0f, 0.0f));
            grb grbVar = new grb(context);
            grbVar.setText(qf6.M0(2131751171, null));
            frameLayout2.addView(grbVar, sye.d(-1, -2.0f, 48, 0.0f, 58.0f, 0.0f, 0.0f));
        } else {
            v3c v3cVar = new v3c(this, this, getParentActivity());
            this.f = v3cVar;
            v3cVar.setAnimationsEnabled(this.fragmentBeginToShow);
            this.f.setClipChildren(false);
            frameLayout2.addView(this.f, sye.d(-1, -1.0f, 0, 12.0f, 12.0f, 12.0f, 12.0f));
            qo2 e = lr4.e(this.F, "");
            this.y = (ir4) e.a;
            this.w = new ig9(context);
            qo2 qo2Var = new qo2(e, this.w, 0, 0);
            qo2Var.x = true;
            this.f.setForumIconDrawable(qo2Var);
            this.s = qo2Var;
            ig9 ig9Var = this.w;
            bf0 bf0Var2 = bf0VarArr[0];
            ArrayList arrayList = ig9Var.n;
            if (!arrayList.contains(bf0Var2)) {
                arrayList.add(bf0Var2);
            }
            ig9 ig9Var2 = this.w;
            bf0 bf0Var3 = bf0VarArr[1];
            ArrayList arrayList2 = ig9Var2.n;
            if (!arrayList2.contains(bf0Var3)) {
                arrayList2.add(bf0Var3);
            }
            bf0VarArr[0].setImageDrawable(this.s);
            pl.V3(bf0VarArr[0], true, 1.0f, true, false);
            pl.V3(bf0VarArr[1], false, 1.0f, true, false);
            this.y.d.add(bf0VarArr[0]);
            this.y.d.add(bf0VarArr[1]);
        }
        linearLayout.addView(frameLayout2, sye.c(-1.0f, -1));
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
        bf0[] bf0VarArr = this.h;
        if (this.f != null && this.w != null) {
            if (l == null) {
                longValue = 0;
            } else {
                longValue = l.longValue();
            }
            this.f.setSelected(Long.valueOf(longValue));
            if (this.b != longValue) {
                if (!z && longValue != 0 && !getUserConfig().p()) {
                    TLRPC.Document e = em.e(this.currentAccount, l.longValue());
                    if (e != null) {
                        c41.b0(this).r(e, pl.U2(qf6.M0(2131743503, null)), qf6.M0(2131746749, null), new r3c(this, (byte) 0)).j();
                        return;
                    }
                    return;
                }
                this.b = longValue;
                if (longValue != 0) {
                    em emVar = new em(10, this.currentAccount, longValue);
                    emVar.setColorFilter(wtb.v3);
                    bf0VarArr[1].setAnimatedEmojiDrawable(emVar);
                    bf0VarArr[1].setImageDrawable(null);
                } else {
                    q66 q66Var = new q66(1, null);
                    q66Var.a(this.n);
                    this.w.b(q66Var, false);
                    bf0VarArr[1].setImageDrawable(this.s);
                    bf0VarArr[1].setAnimatedEmojiDrawable(null);
                }
                bf0 bf0Var = bf0VarArr[0];
                bf0 bf0Var2 = bf0VarArr[1];
                bf0VarArr[0] = bf0Var2;
                bf0VarArr[1] = bf0Var;
                pl.V3(bf0Var2, true, 0.5f, true, true);
                pl.V3(bf0VarArr[1], false, 0.5f, true, true);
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
            this.F = ir4.k[Math.abs(Utilities.b.nextInt() % 6)];
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onResume() {
        super.onResume();
        this.e.requestFocus();
        pl.G3(this.e);
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (!z && this.r) {
            removeSelfFromStack();
        }
        this.G.e();
        v3c v3cVar = this.f;
        if (v3cVar != null) {
            v3cVar.setAnimationsEnabled(this.fragmentBeginToShow);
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
