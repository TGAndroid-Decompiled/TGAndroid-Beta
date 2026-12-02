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
    public bw1 E;
    public int F;
    public bo G;
    public long a;
    public long b;
    public long c;
    public tqb d;
    public EditTextBoldCursor e;
    public v3c f;
    public af0[] h;
    public String n;
    public boolean r;
    public po2 s;
    public ig9 w;
    public TLRPC.TL_forumTopic x;
    public hr4 y;

    public static w3c f0(long j, long j2) {
        Bundle k = ny6.k(j, "chat_id");
        k.putLong("topic_id", j2);
        ?? eVar = new e(k);
        eVar.h = new af0[2];
        eVar.n = "";
        eVar.G = new bo((int[]) null);
        return eVar;
    }

    @Override
    public final View createView(Context context) {
        af0[] af0VarArr = this.h;
        TLRPC.TL_forumTopic tL_forumTopic = this.x;
        a aVar = this.actionBar;
        if (tL_forumTopic != null) {
            aVar.setTitle(pf6.M0(2131751173, null));
        } else {
            aVar.setTitle(pf6.M0(2131747994, null));
        }
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setActionBarMenuOnItemClick(new s3c(this));
        TLRPC.TL_forumTopic tL_forumTopic2 = this.x;
        a aVar2 = this.actionBar;
        if (tL_forumTopic2 == null) {
            aVar2.w().e(1, pf6.M0(2131751710, null));
        } else {
            aVar2.w().a(2, 2131231248);
        }
        a aVar3 = this.actionBar;
        int i = xtb.a7;
        vub.h(i, getResourceProvider(), aVar3);
        this.actionBar.setCastShadows(false);
        psa psaVar = new psa(context, null);
        this.fragmentView = psaVar;
        vub.h(i, getResourceProvider(), psaVar);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        psaVar.addView(linearLayout);
        gj5 gj5Var = new gj5(context);
        TLRPC.TL_forumTopic tL_forumTopic3 = this.x;
        if (tL_forumTopic3 != null && tL_forumTopic3.id == 1) {
            gj5Var.setText(pf6.M0(2131751706, null));
        } else {
            gj5Var.setText(pf6.M0(2131751658, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.e = editTextBoldCursor;
        editTextBoldCursor.setHintText(pf6.M0(2131751070, null));
        vub.A(this.e, xtb.Me, getResourceProvider());
        vub.X(this.e, xtb.Le, getResourceProvider());
        this.e.setPadding(ol.M(0.0f), this.e.getPaddingTop(), ol.M(0.0f), this.e.getPaddingBottom());
        this.e.setBackground(null);
        this.e.setSingleLine(true);
        EditTextBoldCursor editTextBoldCursor2 = this.e;
        editTextBoldCursor2.setInputType(editTextBoldCursor2.getInputType() | 16384);
        frameLayout.addView(this.e, tye.d(-1, -1.0f, 0, 51.0f, 4.0f, 21.0f, 4.0f));
        this.e.addTextChangedListener(new pl6(this, (byte) 19));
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
                            hr4 hr4Var = w3cVar.y;
                            int i2 = hr4Var.e + 1;
                            hr4Var.e = i2;
                            int[] iArr = hr4.k;
                            if (i2 > 5) {
                                hr4Var.e = 0;
                                i2 = 0;
                            }
                            int[] iArr2 = hr4Var.h;
                            int i3 = iArr[i2];
                            hr4Var.i = i3;
                            hr4Var.h = (int[]) hr4.l.get(i3);
                            if (xtb.I.o()) {
                                hr4Var.h = new int[]{lo2.f(0.2f, hr4Var.h[0], -1), lo2.f(0.2f, hr4Var.h[1], -1)};
                            }
                            hr4Var.invalidateSelf();
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat.addUpdateListener(new sk(hr4Var, iArr2, (byte) 16));
                            ofFloat.setDuration(200L);
                            ofFloat.start();
                            w3cVar.F = iArr[hr4Var.e];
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
            af0 af0Var = new af0(context);
            af0VarArr[i2] = af0Var;
            u3cVar.addView(af0Var, tye.e(28, 28, 17));
        }
        frameLayout.addView(u3cVar, tye.d(40, 40.0f, 16, 10.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.addView(gj5Var);
        linearLayout2.addView(frameLayout);
        int M = ol.M(16.0f);
        int i3 = xtb.d6;
        Drawable d0 = xtb.d0(M, getThemedColor(i3));
        rub M2 = vub.M(i3);
        stb resourceProvider = getResourceProvider();
        linearLayout2.setBackground(d0);
        vub.j(linearLayout2, d0, M2, null, resourceProvider);
        linearLayout.addView(linearLayout2, tye.t(-1, -2, 48, 9, 1, 9, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        TLRPC.TL_forumTopic tL_forumTopic4 = this.x;
        if (tL_forumTopic4 != null && tL_forumTopic4.id == 1) {
            ImageView k = jg4.k(context, 2131232152);
            vub.s(k, xtb.rd, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            u3cVar.addView(k, tye.e(22, 22, 17));
            frameLayout2.addView(new View(context), tye.c(8.0f, -1));
            FrameLayout frameLayout3 = new FrameLayout(context);
            InsetDrawable d02 = xtb.d0(ol.M(16.0f), getThemedColor(i3));
            rub M3 = vub.M(i3);
            stb resourceProvider2 = getResourceProvider();
            frameLayout3.setBackground(d02);
            vub.j(frameLayout3, d02, M3, null, resourceProvider2);
            tqb tqbVar = new tqb(context);
            this.d = tqbVar;
            tqbVar.getCheckBox().setDrawIconType(0);
            this.d.d(pf6.M0(2131751172, null), !this.x.hidden, false, false);
            tqb tqbVar2 = this.d;
            int themedColor = getThemedColor(i3);
            int i4 = xtb.i6;
            vub.R(tqbVar2, xtb.Z(themedColor, getThemedColor(i4), 16, 16), vub.M(i3), vub.M(i4), getResourceProvider());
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
                                hr4 hr4Var = w3cVar.y;
                                int i22 = hr4Var.e + 1;
                                hr4Var.e = i22;
                                int[] iArr = hr4.k;
                                if (i22 > 5) {
                                    hr4Var.e = 0;
                                    i22 = 0;
                                }
                                int[] iArr2 = hr4Var.h;
                                int i32 = iArr[i22];
                                hr4Var.i = i32;
                                hr4Var.h = (int[]) hr4.l.get(i32);
                                if (xtb.I.o()) {
                                    hr4Var.h = new int[]{lo2.f(0.2f, hr4Var.h[0], -1), lo2.f(0.2f, hr4Var.h[1], -1)};
                                }
                                hr4Var.invalidateSelf();
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                ofFloat.addUpdateListener(new sk(hr4Var, iArr2, (byte) 16));
                                ofFloat.setDuration(200L);
                                ofFloat.start();
                                w3cVar.F = iArr[hr4Var.e];
                                return;
                            }
                            return;
                        default:
                            w3cVar.d.setChecked(!tqbVar3.d.h);
                            return;
                    }
                }
            });
            frameLayout3.addView(this.d, tye.e(-1, 50, 119));
            frameLayout2.addView(frameLayout3, tye.d(-1, 56.0f, 48, 9.0f, 8.0f, 9.0f, 0.0f));
            grb grbVar = new grb(context);
            grbVar.setText(pf6.M0(2131751171, null));
            frameLayout2.addView(grbVar, tye.d(-1, -2.0f, 48, 0.0f, 58.0f, 0.0f, 0.0f));
        } else {
            v3c v3cVar = new v3c(this, this, getParentActivity());
            this.f = v3cVar;
            v3cVar.setAnimationsEnabled(this.fragmentBeginToShow);
            this.f.setClipChildren(false);
            frameLayout2.addView(this.f, tye.d(-1, -1.0f, 0, 12.0f, 12.0f, 12.0f, 12.0f));
            po2 e = kr4.e(this.F, "");
            this.y = (hr4) e.a;
            this.w = new ig9(context);
            po2 po2Var = new po2(e, this.w, 0, 0);
            po2Var.x = true;
            this.f.setForumIconDrawable(po2Var);
            this.s = po2Var;
            ig9 ig9Var = this.w;
            af0 af0Var2 = af0VarArr[0];
            ArrayList arrayList = ig9Var.n;
            if (!arrayList.contains(af0Var2)) {
                arrayList.add(af0Var2);
            }
            ig9 ig9Var2 = this.w;
            af0 af0Var3 = af0VarArr[1];
            ArrayList arrayList2 = ig9Var2.n;
            if (!arrayList2.contains(af0Var3)) {
                arrayList2.add(af0Var3);
            }
            af0VarArr[0].setImageDrawable(this.s);
            ol.U3(af0VarArr[0], true, 1.0f, true, false);
            ol.U3(af0VarArr[1], false, 1.0f, true, false);
            this.y.d.add(af0VarArr[0]);
            this.y.d.add(af0VarArr[1]);
        }
        linearLayout.addView(frameLayout2, tye.c(-1.0f, -1));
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
        af0[] af0VarArr = this.h;
        if (this.f != null && this.w != null) {
            if (l == null) {
                longValue = 0;
            } else {
                longValue = l.longValue();
            }
            this.f.setSelected(Long.valueOf(longValue));
            if (this.b != longValue) {
                if (!z && longValue != 0 && !getUserConfig().p()) {
                    TLRPC.Document e = dm.e(this.currentAccount, l.longValue());
                    if (e != null) {
                        b41.b0(this).r(e, ol.T2(pf6.M0(2131743505, null)), pf6.M0(2131746749, null), new r3c(this, (byte) 0)).j();
                        return;
                    }
                    return;
                }
                this.b = longValue;
                if (longValue != 0) {
                    dm dmVar = new dm(10, this.currentAccount, longValue);
                    dmVar.setColorFilter(xtb.v3);
                    af0VarArr[1].setAnimatedEmojiDrawable(dmVar);
                    af0VarArr[1].setImageDrawable(null);
                } else {
                    p66 p66Var = new p66(1, null);
                    p66Var.a(this.n);
                    this.w.b(p66Var, false);
                    af0VarArr[1].setImageDrawable(this.s);
                    af0VarArr[1].setAnimatedEmojiDrawable(null);
                }
                af0 af0Var = af0VarArr[0];
                af0 af0Var2 = af0VarArr[1];
                af0VarArr[0] = af0Var2;
                af0VarArr[1] = af0Var;
                ol.U3(af0Var2, true, 0.5f, true, true);
                ol.U3(af0VarArr[1], false, 0.5f, true, true);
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
            this.F = hr4.k[Math.abs(Utilities.b.nextInt() % 6)];
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onResume() {
        super.onResume();
        this.e.requestFocus();
        ol.F3(this.e);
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
