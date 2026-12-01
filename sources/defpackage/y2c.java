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
public final class y2c extends e {
    public ov1 E;
    public int F;
    public on G;
    public long a;
    public long b;
    public long c;
    public vpb d;
    public EditTextBoldCursor e;
    public x2c f;
    public ne0[] h;
    public String n;
    public boolean r;
    public co2 s;
    public of9 w;
    public TLRPC.TL_forumTopic x;
    public nq4 y;

    public static y2c e0(long j, long j2) {
        Bundle k = rw6.k(j, "chat_id");
        k.putLong("topic_id", j2);
        ?? eVar = new e(k);
        eVar.h = new ne0[2];
        eVar.n = "";
        eVar.G = new on((int[]) null);
        return eVar;
    }

    @Override
    public final View createView(Context context) {
        ne0[] ne0VarArr = this.h;
        TLRPC.TL_forumTopic tL_forumTopic = this.x;
        a aVar = this.actionBar;
        if (tL_forumTopic != null) {
            aVar.setTitle(ue6.M0(2131751173, null));
        } else {
            aVar.setTitle(ue6.M0(2131747997, null));
        }
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setActionBarMenuOnItemClick(new u2c(this));
        TLRPC.TL_forumTopic tL_forumTopic2 = this.x;
        a aVar2 = this.actionBar;
        if (tL_forumTopic2 == null) {
            aVar2.x().e(1, ue6.M0(2131751710, null));
        } else {
            aVar2.x().a(2, 2131231248);
        }
        a aVar3 = this.actionBar;
        int i = zsb.a7;
        xtb.h(i, getResourceProvider(), aVar3);
        this.actionBar.setCastShadows(false);
        sra sraVar = new sra(context, null);
        this.fragmentView = sraVar;
        xtb.h(i, getResourceProvider(), sraVar);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        sraVar.addView(linearLayout);
        li5 li5Var = new li5(context);
        TLRPC.TL_forumTopic tL_forumTopic3 = this.x;
        if (tL_forumTopic3 != null && tL_forumTopic3.id == 1) {
            li5Var.setText(ue6.M0(2131751706, null));
        } else {
            li5Var.setText(ue6.M0(2131751658, null));
        }
        FrameLayout frameLayout = new FrameLayout(context);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.e = editTextBoldCursor;
        editTextBoldCursor.setHintText(ue6.M0(2131751070, null));
        xtb.A(this.e, zsb.Me, getResourceProvider());
        xtb.X(this.e, zsb.Le, getResourceProvider());
        this.e.setPadding(gl.M(0.0f), this.e.getPaddingTop(), gl.M(0.0f), this.e.getPaddingBottom());
        this.e.setBackground(null);
        this.e.setSingleLine(true);
        EditTextBoldCursor editTextBoldCursor2 = this.e;
        editTextBoldCursor2.setInputType(editTextBoldCursor2.getInputType() | 16384);
        frameLayout.addView(this.e, rxe.d(-1, -1.0f, 0, 51.0f, 4.0f, 21.0f, 4.0f));
        this.e.addTextChangedListener(new uk6(this, (byte) 19));
        w2c w2cVar = new w2c(context, (byte) 0);
        w2cVar.setOnClickListener(new View.OnClickListener(this) {
            public final y2c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                vpb vpbVar;
                byte b = r2;
                y2c y2cVar = this.b;
                switch (b) {
                    case 0:
                        if (y2cVar.b == 0 && y2cVar.x == null) {
                            nq4 nq4Var = y2cVar.y;
                            int i2 = nq4Var.e + 1;
                            nq4Var.e = i2;
                            int[] iArr = nq4.k;
                            if (i2 > 5) {
                                nq4Var.e = 0;
                                i2 = 0;
                            }
                            int[] iArr2 = nq4Var.h;
                            int i3 = iArr[i2];
                            nq4Var.i = i3;
                            nq4Var.h = (int[]) nq4.l.get(i3);
                            if (zsb.I.o()) {
                                nq4Var.h = new int[]{yn2.f(0.2f, nq4Var.h[0], -1), yn2.f(0.2f, nq4Var.h[1], -1)};
                            }
                            nq4Var.invalidateSelf();
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                            ofFloat.addUpdateListener(new kk(nq4Var, iArr2, (byte) 16));
                            ofFloat.setDuration(200L);
                            ofFloat.start();
                            y2cVar.F = iArr[nq4Var.e];
                            return;
                        }
                        return;
                    default:
                        y2cVar.d.setChecked(!vpbVar.d.h);
                        return;
                }
            }
        });
        for (int i2 = 0; i2 < 2; i2++) {
            ne0 ne0Var = new ne0(context);
            ne0VarArr[i2] = ne0Var;
            w2cVar.addView(ne0Var, rxe.e(28, 28, 17));
        }
        frameLayout.addView(w2cVar, rxe.d(40, 40.0f, 16, 10.0f, 0.0f, 0.0f, 0.0f));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.addView(li5Var);
        linearLayout2.addView(frameLayout);
        int M = gl.M(16.0f);
        int i3 = zsb.d6;
        Drawable d0 = zsb.d0(M, getThemedColor(i3));
        ttb M2 = xtb.M(i3);
        vsb resourceProvider = getResourceProvider();
        linearLayout2.setBackground(d0);
        xtb.j(linearLayout2, d0, M2, null, resourceProvider);
        linearLayout.addView(linearLayout2, rxe.t(-1, -2, 48, 9, 1, 9, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setClipChildren(false);
        TLRPC.TL_forumTopic tL_forumTopic4 = this.x;
        if (tL_forumTopic4 != null && tL_forumTopic4.id == 1) {
            ImageView k = nf4.k(context, 2131232152);
            xtb.s(k, zsb.rd, getResourceProvider(), PorterDuff.Mode.MULTIPLY);
            w2cVar.addView(k, rxe.e(22, 22, 17));
            frameLayout2.addView(new View(context), rxe.c(8.0f, -1));
            FrameLayout frameLayout3 = new FrameLayout(context);
            InsetDrawable d02 = zsb.d0(gl.M(16.0f), getThemedColor(i3));
            ttb M3 = xtb.M(i3);
            vsb resourceProvider2 = getResourceProvider();
            frameLayout3.setBackground(d02);
            xtb.j(frameLayout3, d02, M3, null, resourceProvider2);
            vpb vpbVar = new vpb(context);
            this.d = vpbVar;
            vpbVar.getCheckBox().setDrawIconType(0);
            this.d.d(ue6.M0(2131751172, null), !this.x.hidden, false, false);
            vpb vpbVar2 = this.d;
            int themedColor = getThemedColor(i3);
            int i4 = zsb.i6;
            xtb.R(vpbVar2, zsb.Z(themedColor, getThemedColor(i4), 16, 16), xtb.M(i3), xtb.M(i4), getResourceProvider());
            this.d.setOnClickListener(new View.OnClickListener(this) {
                public final y2c b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    vpb vpbVar3;
                    byte b = r2;
                    y2c y2cVar = this.b;
                    switch (b) {
                        case 0:
                            if (y2cVar.b == 0 && y2cVar.x == null) {
                                nq4 nq4Var = y2cVar.y;
                                int i22 = nq4Var.e + 1;
                                nq4Var.e = i22;
                                int[] iArr = nq4.k;
                                if (i22 > 5) {
                                    nq4Var.e = 0;
                                    i22 = 0;
                                }
                                int[] iArr2 = nq4Var.h;
                                int i32 = iArr[i22];
                                nq4Var.i = i32;
                                nq4Var.h = (int[]) nq4.l.get(i32);
                                if (zsb.I.o()) {
                                    nq4Var.h = new int[]{yn2.f(0.2f, nq4Var.h[0], -1), yn2.f(0.2f, nq4Var.h[1], -1)};
                                }
                                nq4Var.invalidateSelf();
                                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                ofFloat.addUpdateListener(new kk(nq4Var, iArr2, (byte) 16));
                                ofFloat.setDuration(200L);
                                ofFloat.start();
                                y2cVar.F = iArr[nq4Var.e];
                                return;
                            }
                            return;
                        default:
                            y2cVar.d.setChecked(!vpbVar3.d.h);
                            return;
                    }
                }
            });
            frameLayout3.addView(this.d, rxe.e(-1, 50, 119));
            frameLayout2.addView(frameLayout3, rxe.d(-1, 56.0f, 48, 9.0f, 8.0f, 9.0f, 0.0f));
            iqb iqbVar = new iqb(context);
            iqbVar.setText(ue6.M0(2131751171, null));
            frameLayout2.addView(iqbVar, rxe.d(-1, -2.0f, 48, 0.0f, 58.0f, 0.0f, 0.0f));
        } else {
            x2c x2cVar = new x2c(this, this, getParentActivity());
            this.f = x2cVar;
            x2cVar.setAnimationsEnabled(this.fragmentBeginToShow);
            this.f.setClipChildren(false);
            frameLayout2.addView(this.f, rxe.d(-1, -1.0f, 0, 12.0f, 12.0f, 12.0f, 12.0f));
            co2 e = qq4.e(this.F, "");
            this.y = (nq4) e.a;
            this.w = new of9(context);
            co2 co2Var = new co2(e, this.w, 0, 0);
            co2Var.x = true;
            this.f.setForumIconDrawable(co2Var);
            this.s = co2Var;
            of9 of9Var = this.w;
            ne0 ne0Var2 = ne0VarArr[0];
            ArrayList arrayList = of9Var.n;
            if (!arrayList.contains(ne0Var2)) {
                arrayList.add(ne0Var2);
            }
            of9 of9Var2 = this.w;
            ne0 ne0Var3 = ne0VarArr[1];
            ArrayList arrayList2 = of9Var2.n;
            if (!arrayList2.contains(ne0Var3)) {
                arrayList2.add(ne0Var3);
            }
            ne0VarArr[0].setImageDrawable(this.s);
            gl.U3(ne0VarArr[0], true, 1.0f, true, false);
            gl.U3(ne0VarArr[1], false, 1.0f, true, false);
            this.y.d.add(ne0VarArr[0]);
            this.y.d.add(ne0VarArr[1]);
        }
        linearLayout.addView(frameLayout2, rxe.c(-1.0f, -1));
        TLRPC.TL_forumTopic tL_forumTopic5 = this.x;
        if (tL_forumTopic5 != null) {
            this.e.setText(tL_forumTopic5.title);
            f0(Long.valueOf(this.x.icon_emoji_id), true);
        } else {
            f0(0L, true);
        }
        return this.fragmentView;
    }

    public final void f0(Long l, boolean z) {
        long longValue;
        ne0[] ne0VarArr = this.h;
        if (this.f != null && this.w != null) {
            if (l == null) {
                longValue = 0;
            } else {
                longValue = l.longValue();
            }
            this.f.setSelected(Long.valueOf(longValue));
            if (this.b != longValue) {
                if (!z && longValue != 0 && !getUserConfig().p()) {
                    TLRPC.Document e = vl.e(this.currentAccount, l.longValue());
                    if (e != null) {
                        p31.b0(this).r(e, gl.T2(ue6.M0(2131743511, null)), ue6.M0(2131746754, null), new t2c(this, (byte) 0)).j();
                        return;
                    }
                    return;
                }
                this.b = longValue;
                if (longValue != 0) {
                    vl vlVar = new vl(10, this.currentAccount, longValue);
                    vlVar.setColorFilter(zsb.v3);
                    ne0VarArr[1].setAnimatedEmojiDrawable(vlVar);
                    ne0VarArr[1].setImageDrawable(null);
                } else {
                    u56 u56Var = new u56(1, null);
                    u56Var.a(this.n);
                    this.w.b(u56Var, false);
                    ne0VarArr[1].setImageDrawable(this.s);
                    ne0VarArr[1].setAnimatedEmojiDrawable(null);
                }
                ne0 ne0Var = ne0VarArr[0];
                ne0 ne0Var2 = ne0VarArr[1];
                ne0VarArr[0] = ne0Var2;
                ne0VarArr[1] = ne0Var;
                gl.U3(ne0Var2, true, 0.5f, true, true);
                gl.U3(ne0VarArr[1], false, 0.5f, true, true);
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
            this.F = nq4.k[Math.abs(Utilities.b.nextInt() % 6)];
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onResume() {
        super.onResume();
        this.e.requestFocus();
        gl.F3(this.e);
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (!z && this.r) {
            removeSelfFromStack();
        }
        this.G.e();
        x2c x2cVar = this.f;
        if (x2cVar != null) {
            x2cVar.setAnimationsEnabled(this.fragmentBeginToShow);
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
