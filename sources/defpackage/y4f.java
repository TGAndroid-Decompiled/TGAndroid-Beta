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
public final class y4f extends e {
    public wu1 H;
    public int I;
    public ep J;
    public long a;
    public long b;
    public long c;
    public ure d;
    public EditTextBoldCursor e;
    public x4f f;
    public wf0[] h;
    public String n;
    public boolean r;
    public in2 s;
    public mf9 w;
    public fyb x;
    public uq4 y;

    public static int e0(y4f y4fVar) {
        return y4fVar.currentAccount;
    }

    public static int f0(y4f y4fVar) {
        return y4fVar.currentAccount;
    }

    public static int i0(y4f y4fVar) {
        return y4fVar.currentAccount;
    }

    public static y4f m0(long j, long j2) {
        Bundle i = dd8.i(j, "chat_id");
        i.putLong("topic_id", j2);
        ?? eVar = new e(i);
        eVar.h = new wf0[2];
        eVar.n = "";
        eVar.J = new ep((int[]) null);
        return eVar;
    }

    @Override
    public final View createView(Context context) {
        wf0[] wf0VarArr = this.h;
        fyb fybVar = this.x;
        a aVar = this.actionBar;
        if (fybVar != null) {
            aVar.setTitle(rf6.M0(2131751139, null));
        } else {
            aVar.setTitle(rf6.M0(2131747852, null));
        }
        this.actionBar.setBackButtonImage(2131231249);
        this.actionBar.setActionBarMenuOnItemClick(new u4f(this, (byte) 0));
        fyb fybVar2 = this.x;
        a aVar2 = this.actionBar;
        if (fybVar2 == null) {
            aVar2.y().d(1, rf6.M0(2131751676, null));
        } else {
            aVar2.y().a(2, 2131231251);
        }
        a aVar3 = this.actionBar;
        int i = ave.U6;
        bwe.h(i, getResourceProvider(), aVar3);
        this.actionBar.setCastShadows(false);
        cqa cqaVar = new cqa(context, null);
        this.fragmentView = cqaVar;
        bwe.h(i, getResourceProvider(), cqaVar);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        cqaVar.addView(linearLayout);
        xi5 xi5Var = new xi5(context);
        fyb fybVar3 = this.x;
        if (fybVar3 != null && fybVar3.id == 1) {
            xi5Var.setText(rf6.M0(2131751672, null));
        } else {
            xi5Var.setText(rf6.M0(2131751624, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.e = editTextBoldCursor;
        editTextBoldCursor.setHintText(rf6.M0(2131751036, null));
        bwe.A(this.e, ave.Ge, getResourceProvider());
        bwe.X(this.e, ave.Fe, getResourceProvider());
        this.e.setPadding(pm.M(0.0f), this.e.getPaddingTop(), pm.M(0.0f), this.e.getPaddingBottom());
        this.e.setBackground(null);
        this.e.setSingleLine(true);
        EditTextBoldCursor editTextBoldCursor2 = this.e;
        editTextBoldCursor2.setInputType(editTextBoldCursor2.getInputType() | 16384);
        frameLayout.addView(this.e, g2i.d(-1, -1.0f, 0, 51.0f, 4.0f, 21.0f, 4.0f));
        this.e.addTextChangedListener(new yhb(this, (byte) 3));
        w4f w4fVar = new w4f(context, (byte) 0);
        w4fVar.setOnClickListener(new View.OnClickListener(this) {
            public final y4f b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                ure ureVar;
                byte b = r2;
                y4f y4fVar = this.b;
                switch (b) {
                    case 0:
                        if (y4fVar.b == 0 && y4fVar.x == null) {
                            uq4 uq4Var = y4fVar.y;
                            int i2 = uq4Var.e + 1;
                            uq4Var.e = i2;
                            int[] iArr = uq4.k;
                            if (i2 > 5) {
                                uq4Var.e = 0;
                                i2 = 0;
                            }
                            int[] iArr2 = uq4Var.h;
                            int i3 = iArr[i2];
                            uq4Var.i = i3;
                            uq4Var.h = (int[]) uq4.l.get(i3);
                            if (ave.I.o()) {
                                uq4Var.h = new int[]{en2.f(0.2f, uq4Var.h[0], -1), en2.f(0.2f, uq4Var.h[1], -1)};
                            }
                            uq4Var.invalidateSelf();
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat.addUpdateListener(new tl(uq4Var, iArr2, (byte) 18));
                            ofFloat.setDuration(200L);
                            ofFloat.start();
                            y4fVar.I = iArr[uq4Var.e];
                            return;
                        }
                        return;
                    default:
                        y4fVar.d.setChecked(!ureVar.d.h);
                        return;
                }
            }
        });
        for (int i2 = 0; i2 < 2; i2++) {
            wf0 wf0Var = new wf0(context);
            wf0VarArr[i2] = wf0Var;
            w4fVar.addView(wf0Var, g2i.e(28, 28, 17));
        }
        frameLayout.addView(w4fVar, g2i.d(40, 40.0f, 16, 10.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.addView(xi5Var);
        linearLayout2.addView(frameLayout);
        int M = pm.M(16.0f);
        int i3 = ave.X5;
        Drawable b0 = ave.b0(M, getThemedColor(i3));
        xve M2 = bwe.M(i3);
        wue resourceProvider = getResourceProvider();
        linearLayout2.setBackground(b0);
        bwe.j(linearLayout2, b0, M2, null, resourceProvider);
        linearLayout.addView(linearLayout2, g2i.t(-1, -2, 48, 9, 1, 9, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        fyb fybVar4 = this.x;
        if (fybVar4 != null && fybVar4.id == 1) {
            ImageView m = of4.m(context, 2131232159);
            bwe.s(m, ave.ld, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            w4fVar.addView(m, g2i.e(22, 22, 17));
            frameLayout2.addView(new View(context), g2i.c(8.0f, -1));
            FrameLayout frameLayout3 = new FrameLayout(context);
            InsetDrawable b02 = ave.b0(pm.M(16.0f), getThemedColor(i3));
            xve M3 = bwe.M(i3);
            wue resourceProvider2 = getResourceProvider();
            frameLayout3.setBackground(b02);
            bwe.j(frameLayout3, b02, M3, null, resourceProvider2);
            ure ureVar = new ure(context);
            this.d = ureVar;
            ureVar.getCheckBox().setDrawIconType(0);
            this.d.d(rf6.M0(2131751138, null), !this.x.hidden, false, false);
            ure ureVar2 = this.d;
            int themedColor = getThemedColor(i3);
            int i4 = ave.c6;
            bwe.R(ureVar2, ave.X(themedColor, getThemedColor(i4), 16, 16), bwe.M(i3), bwe.M(i4), getResourceProvider());
            this.d.setOnClickListener(new View.OnClickListener(this) {
                public final y4f b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    ure ureVar3;
                    byte b = r2;
                    y4f y4fVar = this.b;
                    switch (b) {
                        case 0:
                            if (y4fVar.b == 0 && y4fVar.x == null) {
                                uq4 uq4Var = y4fVar.y;
                                int i22 = uq4Var.e + 1;
                                uq4Var.e = i22;
                                int[] iArr = uq4.k;
                                if (i22 > 5) {
                                    uq4Var.e = 0;
                                    i22 = 0;
                                }
                                int[] iArr2 = uq4Var.h;
                                int i32 = iArr[i22];
                                uq4Var.i = i32;
                                uq4Var.h = (int[]) uq4.l.get(i32);
                                if (ave.I.o()) {
                                    uq4Var.h = new int[]{en2.f(0.2f, uq4Var.h[0], -1), en2.f(0.2f, uq4Var.h[1], -1)};
                                }
                                uq4Var.invalidateSelf();
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                ofFloat.addUpdateListener(new tl(uq4Var, iArr2, (byte) 18));
                                ofFloat.setDuration(200L);
                                ofFloat.start();
                                y4fVar.I = iArr[uq4Var.e];
                                return;
                            }
                            return;
                        default:
                            y4fVar.d.setChecked(!ureVar3.d.h);
                            return;
                    }
                }
            });
            frameLayout3.addView(this.d, g2i.e(-1, 50, 119));
            frameLayout2.addView(frameLayout3, g2i.d(-1, 56.0f, 48, 9.0f, 8.0f, 9.0f, 0.0f));
            hse hseVar = new hse(context);
            hseVar.setText(rf6.M0(2131751137, null));
            frameLayout2.addView(hseVar, g2i.d(-1, -2.0f, 48, 0.0f, 58.0f, 0.0f, 0.0f));
        } else {
            x4f x4fVar = new x4f(this, this, getParentActivity());
            this.f = x4fVar;
            x4fVar.setAnimationsEnabled(this.fragmentBeginToShow);
            this.f.setClipChildren(false);
            frameLayout2.addView(this.f, g2i.d(-1, -1.0f, 0, 12.0f, 12.0f, 12.0f, 12.0f));
            in2 d = xq4.d(this.I, "");
            this.y = (uq4) d.a;
            this.w = new mf9(context);
            in2 in2Var = new in2(d, this.w, 0, 0);
            in2Var.x = true;
            this.f.setForumIconDrawable(in2Var);
            this.s = in2Var;
            mf9 mf9Var = this.w;
            wf0 wf0Var2 = wf0VarArr[0];
            ArrayList arrayList = mf9Var.n;
            if (!arrayList.contains(wf0Var2)) {
                arrayList.add(wf0Var2);
            }
            mf9 mf9Var2 = this.w;
            wf0 wf0Var3 = wf0VarArr[1];
            ArrayList arrayList2 = mf9Var2.n;
            if (!arrayList2.contains(wf0Var3)) {
                arrayList2.add(wf0Var3);
            }
            wf0VarArr[0].setImageDrawable(this.s);
            pm.Y3(wf0VarArr[0], true, 1.0f, true, false);
            pm.Y3(wf0VarArr[1], false, 1.0f, true, false);
            this.y.d.add(wf0VarArr[0]);
            this.y.d.add(wf0VarArr[1]);
        }
        linearLayout.addView(frameLayout2, g2i.c(-1.0f, -1));
        fyb fybVar5 = this.x;
        if (fybVar5 != null) {
            this.e.setText(fybVar5.title);
            n0(Long.valueOf(this.x.icon_emoji_id), true);
        } else {
            n0(0L, true);
        }
        return this.fragmentView;
    }

    public final void n0(Long l, boolean z) {
        long longValue;
        wf0[] wf0VarArr = this.h;
        if (this.f != null && this.w != null) {
            if (l == null) {
                longValue = 0;
            } else {
                longValue = l.longValue();
            }
            this.f.setSelected(Long.valueOf(longValue));
            if (this.b != longValue) {
                if (!z && longValue != 0 && !getUserConfig().p()) {
                    TLRPC.Document e = en.e(this.currentAccount, l.longValue());
                    if (e != null) {
                        j41.b0(this).r(e, pm.X2(rf6.M0(2131743277, null)), rf6.M0(2131746566, null), new s4f(this, (byte) 0)).j();
                        return;
                    }
                    return;
                }
                this.b = longValue;
                if (longValue != 0) {
                    en enVar = new en(10, this.currentAccount, longValue);
                    enVar.setColorFilter(ave.p3);
                    wf0VarArr[1].setAnimatedEmojiDrawable(enVar);
                    wf0VarArr[1].setImageDrawable(null);
                } else {
                    g66 g66Var = new g66(1, null);
                    g66Var.a(this.n);
                    this.w.b(g66Var, false);
                    wf0VarArr[1].setImageDrawable(this.s);
                    wf0VarArr[1].setAnimatedEmojiDrawable(null);
                }
                wf0 wf0Var = wf0VarArr[0];
                wf0 wf0Var2 = wf0VarArr[1];
                wf0VarArr[0] = wf0Var2;
                wf0VarArr[1] = wf0Var;
                pm.Y3(wf0Var2, true, 0.5f, true, true);
                pm.Y3(wf0VarArr[1], false, 0.5f, true, true);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        this.a = -this.arguments.getLong("chat_id");
        long j = this.arguments.getLong("topic_id", 0L);
        this.c = j;
        if (j != 0) {
            fyb g = getMessagesController().m4.g(-this.a, this.c);
            this.x = g;
            if (g == null) {
                return false;
            }
            this.I = g.icon_color;
        } else {
            this.I = uq4.k[Math.abs(Utilities.b.nextInt() % 6)];
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onResume() {
        super.onResume();
        this.e.requestFocus();
        pm.J3(this.e);
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (!z && this.r) {
            removeSelfFromStack();
        }
        this.J.e();
        x4f x4fVar = this.f;
        if (x4fVar != null) {
            x4fVar.setAnimationsEnabled(this.fragmentBeginToShow);
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        if (z) {
            this.J.d();
        }
    }
}
