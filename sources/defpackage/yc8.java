package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class yc8 extends h9 {
    public boolean c;
    public final b83 d;
    public final dkb e;
    public final boolean f;
    public final boolean h;
    public final boolean n;
    public final Context r;
    public final bd8 s;
    public final boolean[] w;
    public final dd8 x;

    public yc8(dd8 dd8Var, Context context, b83 b83Var, b83 b83Var2, dkb dkbVar, boolean z, boolean z2, boolean z3, Context context2, bd8 bd8Var, boolean[] zArr) {
        super(context, b83Var, true);
        this.x = dd8Var;
        this.d = b83Var2;
        this.e = dkbVar;
        this.f = z;
        this.h = z2;
        this.n = z3;
        this.r = context2;
        this.s = bd8Var;
        this.w = zArr;
    }

    @Override
    public final void j(org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc8.j(org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout):void");
    }

    @Override
    public final void k() {
        if (!this.c && !this.w[0]) {
            ul.e3(new pc8(this, (byte) 3));
        }
        dd8 dd8Var = this.x;
        dd8Var.T0 = null;
        dd8Var.S0 = null;
    }

    public final void r(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z) {
        cd8 cd8Var;
        boolean z2 = this.f;
        dd8 dd8Var = this.x;
        if (z2 && ((cd8Var = dd8Var.o1) == null || cd8Var.b == null)) {
            Context context = dd8Var.getContext();
            cq8 swipeBack = actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack();
            final et4 et4Var = new et4(this, actionBarPopupWindow$ActionBarPopupWindowLayout, false, (byte) 16);
            f27 f27Var = new f27((byte) 22);
            c8[] c8VarArr = new c8[5];
            f27Var.d = c8VarArr;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, null, context);
            f27Var.b = actionBarPopupWindow$ActionBarPopupWindowLayout2;
            actionBarPopupWindow$ActionBarPopupWindowLayout2.setFitItems(true);
            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232065, fg6.M0(2131753741, null), false, null);
            c.setOnClickListener(new a80(swipeBack, (byte) 3));
            c.d(-328966, -328966);
            c.setSelectorColor(268435455);
            View b6Var = new b6(context, (byte) 8);
            b6Var.setMinimumWidth(ul.M(196.0f));
            b6Var.setBackgroundColor(-15198184);
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) b6Var.getLayoutParams();
            if (fg6.a0) {
                layoutParams.gravity = 5;
            }
            layoutParams.width = -1;
            layoutParams.height = ul.M(8.0f);
            b6Var.setLayoutParams(layoutParams);
            x7 x7Var = new x7(context, null);
            f27Var.c = x7Var;
            x7Var.setMinimumWidth(ul.M(196.0f));
            x7Var.setDrawShadow(false);
            x7Var.setBackgroundColor(-14540254);
            x7Var.setTextColor(-1);
            x7Var.setOnValueChange(new ga2(et4Var, (byte) 6));
            actionBarPopupWindow$ActionBarPopupWindowLayout2.a(x7Var, n0f.o(-1, 44));
            View b6Var2 = new b6(context, (byte) 9);
            b6Var2.setMinimumWidth(ul.M(196.0f));
            b6Var2.setBackgroundColor(-15198184);
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var2);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) b6Var2.getLayoutParams();
            if (fg6.a0) {
                layoutParams2.gravity = 5;
            }
            layoutParams2.width = -1;
            layoutParams2.height = ul.M(8.0f);
            b6Var2.setLayoutParams(layoutParams2);
            c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232377, fg6.M0(2131744862, null), false, null);
            c2.d(-328966, -328966);
            c2.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    et4 et4Var2 = et4Var;
                    switch (b) {
                        case 0:
                            et4Var2.I(true, true, 0.2f);
                            return;
                        case 1:
                            et4Var2.I(true, true, 0.5f);
                            return;
                        case 2:
                            et4Var2.I(true, true, 1.0f);
                            return;
                        case 3:
                            et4Var2.I(true, true, 1.5f);
                            return;
                        default:
                            et4Var2.I(true, true, 2.0f);
                            return;
                    }
                }
            });
            c2.setSelectorColor(268435455);
            c8VarArr[0] = c2;
            c8 c3 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232381, fg6.M0(2131744865, null), false, null);
            c3.d(-328966, -328966);
            c3.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    et4 et4Var2 = et4Var;
                    switch (b) {
                        case 0:
                            et4Var2.I(true, true, 0.2f);
                            return;
                        case 1:
                            et4Var2.I(true, true, 0.5f);
                            return;
                        case 2:
                            et4Var2.I(true, true, 1.0f);
                            return;
                        case 3:
                            et4Var2.I(true, true, 1.5f);
                            return;
                        default:
                            et4Var2.I(true, true, 2.0f);
                            return;
                    }
                }
            });
            c3.setSelectorColor(268435455);
            c8VarArr[1] = c3;
            c8 c4 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232380, fg6.M0(2131744866, null), false, null);
            c4.d(-328966, -328966);
            c4.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    et4 et4Var2 = et4Var;
                    switch (b) {
                        case 0:
                            et4Var2.I(true, true, 0.2f);
                            return;
                        case 1:
                            et4Var2.I(true, true, 0.5f);
                            return;
                        case 2:
                            et4Var2.I(true, true, 1.0f);
                            return;
                        case 3:
                            et4Var2.I(true, true, 1.5f);
                            return;
                        default:
                            et4Var2.I(true, true, 2.0f);
                            return;
                    }
                }
            });
            c4.setSelectorColor(268435455);
            c8VarArr[2] = c4;
            c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232378, fg6.M0(2131744869, null), false, null);
            c5.d(-328966, -328966);
            c5.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    et4 et4Var2 = et4Var;
                    switch (b) {
                        case 0:
                            et4Var2.I(true, true, 0.2f);
                            return;
                        case 1:
                            et4Var2.I(true, true, 0.5f);
                            return;
                        case 2:
                            et4Var2.I(true, true, 1.0f);
                            return;
                        case 3:
                            et4Var2.I(true, true, 1.5f);
                            return;
                        default:
                            et4Var2.I(true, true, 2.0f);
                            return;
                    }
                }
            });
            c5.setSelectorColor(268435455);
            c8VarArr[3] = c5;
            c8 c6 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232382, fg6.M0(2131744863, null), false, null);
            c6.d(-328966, -328966);
            c6.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    et4 et4Var2 = et4Var;
                    switch (b) {
                        case 0:
                            et4Var2.I(true, true, 0.2f);
                            return;
                        case 1:
                            et4Var2.I(true, true, 0.5f);
                            return;
                        case 2:
                            et4Var2.I(true, true, 1.0f);
                            return;
                        case 3:
                            et4Var2.I(true, true, 1.5f);
                            return;
                        default:
                            et4Var2.I(true, true, 2.0f);
                            return;
                    }
                }
            });
            c6.setSelectorColor(268435455);
            c8VarArr[4] = c6;
            dd8Var.c3 = f27Var;
            f27Var.D0(true, dkb.B1);
            Context context2 = dd8Var.getContext();
            b83 b83Var = this.d;
            c8 c8Var = new c8(0, b83Var, context2, false, false);
            dd8Var.d3 = c8Var;
            c8Var.k(fg6.M0(2131744870, null), 2131232376, null);
            dd8Var.a1(true);
            dd8Var.d3.setMinimumWidth(ul.M(196.0f));
            dd8Var.d3.setRightIcon(2131232067);
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(dd8Var.d3);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) dd8Var.d3.getLayoutParams();
            if (fg6.a0) {
                layoutParams3.gravity = 5;
            }
            layoutParams3.width = -1;
            layoutParams3.height = ul.M(48.0f);
            dd8Var.d3.setLayoutParams(layoutParams3);
            int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b((ActionBarPopupWindow$ActionBarPopupWindowLayout) dd8Var.c3.b);
            c8 c8Var2 = dd8Var.d3;
            c8Var2.Q = new sc8(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 0);
            c8Var2.setOnClickListener(new tc8(this, (byte) 2));
            actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
            if (z) {
                l8 l8Var = new l8(svb.H8, b83Var, dd8Var.getContext());
                l8Var.setTag(2131296439, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, n0f.o(-1, 8));
                return;
            }
            return;
        }
        dd8Var.c3 = null;
        dd8Var.d3 = null;
    }

    public final void s(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, TL_stories.StoryItem storyItem) {
        TLRPC.Chat M0;
        dd8 dd8Var = this.x;
        if (dd8Var.d1 && storyItem != null && !(storyItem.media instanceof TLRPC.TL_messageMediaVideoStream) && (M0 = qh7.s1(dd8Var.c2).M0(Long.valueOf(-dd8Var.b1))) != null) {
            TLRPC.ChatFull N0 = qh7.s1(dd8Var.c2).N0(M0.id);
            if (N0 == null) {
                N0 = gk7.a0(dd8Var.c2).F0(M0.id, true, new CountDownLatch(1), false, false, 0);
            }
            if (N0 != null && N0.can_view_stats) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232386, fg6.M0(2131743136, null), false, this.d).setOnClickListener(new qg(this, storyItem, this.e, M0, (byte) 14));
            }
        }
    }
}
