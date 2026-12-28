package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class we8 extends g9 {
    public boolean c;
    public final x73 d;
    public final qkb e;
    public final boolean f;
    public final boolean h;
    public final boolean n;
    public final Context r;
    public final ze8 s;
    public final boolean[] w;
    public final bf8 x;

    public we8(bf8 bf8Var, Context context, x73 x73Var, x73 x73Var2, qkb qkbVar, boolean z, boolean z2, boolean z3, Context context2, ze8 ze8Var, boolean[] zArr) {
        super(context, x73Var, true);
        this.x = bf8Var;
        this.d = x73Var2;
        this.e = qkbVar;
        this.f = z;
        this.h = z2;
        this.n = z3;
        this.r = context2;
        this.s = ze8Var;
        this.w = zArr;
    }

    @Override
    public final void k(org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.we8.k(org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout):void");
    }

    @Override
    public final void l() {
        if (!this.c && !this.w[0]) {
            nm.h3(new ne8(this, (byte) 3));
        }
        bf8 bf8Var = this.x;
        bf8Var.X0 = null;
        bf8Var.W0 = null;
    }

    public final void t(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z) {
        af8 af8Var;
        boolean z2 = this.f;
        bf8 bf8Var = this.x;
        if (z2 && ((af8Var = bf8Var.s1) == null || af8Var.b == null)) {
            Context context = bf8Var.getContext();
            tr8 swipeBack = actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack();
            final dy3 dy3Var = new dy3(this, actionBarPopupWindow$ActionBarPopupWindowLayout, false, (byte) 24);
            w37 w37Var = new w37((byte) 28);
            a8[] a8VarArr = new a8[5];
            w37Var.d = a8VarArr;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, null, context);
            w37Var.b = actionBarPopupWindow$ActionBarPopupWindowLayout2;
            actionBarPopupWindow$ActionBarPopupWindowLayout2.setFitItems(true);
            a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232072, ki6.M0(2131753710, null), false, null);
            c.setOnClickListener(new z80(swipeBack, (byte) 3));
            c.d(-328966, -328966);
            c.setSelectorColor(268435455);
            View a6Var = new a6(context, (byte) 10);
            a6Var.setMinimumWidth(nm.M(196.0f));
            a6Var.setBackgroundColor(-15198184);
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(a6Var);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) a6Var.getLayoutParams();
            if (ki6.a0) {
                layoutParams.gravity = 5;
            }
            layoutParams.width = -1;
            layoutParams.height = nm.M(8.0f);
            a6Var.setLayoutParams(layoutParams);
            v7 v7Var = new v7(context, null);
            w37Var.c = v7Var;
            v7Var.setMinimumWidth(nm.M(196.0f));
            v7Var.setDrawShadow(false);
            v7Var.setBackgroundColor(-14540254);
            v7Var.setTextColor(-1);
            v7Var.setOnValueChange(new fa2(dy3Var, (byte) 6));
            actionBarPopupWindow$ActionBarPopupWindowLayout2.a(v7Var, nqh.o(-1, 44));
            View a6Var2 = new a6(context, (byte) 11);
            a6Var2.setMinimumWidth(nm.M(196.0f));
            a6Var2.setBackgroundColor(-15198184);
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(a6Var2);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) a6Var2.getLayoutParams();
            if (ki6.a0) {
                layoutParams2.gravity = 5;
            }
            layoutParams2.width = -1;
            layoutParams2.height = nm.M(8.0f);
            a6Var2.setLayoutParams(layoutParams2);
            a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232384, ki6.M0(2131744716, null), false, null);
            c2.d(-328966, -328966);
            c2.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    dy3 dy3Var2 = dy3Var;
                    switch (b) {
                        case 0:
                            dy3Var2.y(true, true, 0.2f);
                            return;
                        case 1:
                            dy3Var2.y(true, true, 0.5f);
                            return;
                        case 2:
                            dy3Var2.y(true, true, 1.0f);
                            return;
                        case 3:
                            dy3Var2.y(true, true, 1.5f);
                            return;
                        default:
                            dy3Var2.y(true, true, 2.0f);
                            return;
                    }
                }
            });
            c2.setSelectorColor(268435455);
            a8VarArr[0] = c2;
            a8 c3 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232388, ki6.M0(2131744719, null), false, null);
            c3.d(-328966, -328966);
            c3.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    dy3 dy3Var2 = dy3Var;
                    switch (b) {
                        case 0:
                            dy3Var2.y(true, true, 0.2f);
                            return;
                        case 1:
                            dy3Var2.y(true, true, 0.5f);
                            return;
                        case 2:
                            dy3Var2.y(true, true, 1.0f);
                            return;
                        case 3:
                            dy3Var2.y(true, true, 1.5f);
                            return;
                        default:
                            dy3Var2.y(true, true, 2.0f);
                            return;
                    }
                }
            });
            c3.setSelectorColor(268435455);
            a8VarArr[1] = c3;
            a8 c4 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232387, ki6.M0(2131744720, null), false, null);
            c4.d(-328966, -328966);
            c4.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    dy3 dy3Var2 = dy3Var;
                    switch (b) {
                        case 0:
                            dy3Var2.y(true, true, 0.2f);
                            return;
                        case 1:
                            dy3Var2.y(true, true, 0.5f);
                            return;
                        case 2:
                            dy3Var2.y(true, true, 1.0f);
                            return;
                        case 3:
                            dy3Var2.y(true, true, 1.5f);
                            return;
                        default:
                            dy3Var2.y(true, true, 2.0f);
                            return;
                    }
                }
            });
            c4.setSelectorColor(268435455);
            a8VarArr[2] = c4;
            a8 c5 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232385, ki6.M0(2131744723, null), false, null);
            c5.d(-328966, -328966);
            c5.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    dy3 dy3Var2 = dy3Var;
                    switch (b) {
                        case 0:
                            dy3Var2.y(true, true, 0.2f);
                            return;
                        case 1:
                            dy3Var2.y(true, true, 0.5f);
                            return;
                        case 2:
                            dy3Var2.y(true, true, 1.0f);
                            return;
                        case 3:
                            dy3Var2.y(true, true, 1.5f);
                            return;
                        default:
                            dy3Var2.y(true, true, 2.0f);
                            return;
                    }
                }
            });
            c5.setSelectorColor(268435455);
            a8VarArr[3] = c5;
            a8 c6 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232389, ki6.M0(2131744717, null), false, null);
            c6.d(-328966, -328966);
            c6.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    dy3 dy3Var2 = dy3Var;
                    switch (b) {
                        case 0:
                            dy3Var2.y(true, true, 0.2f);
                            return;
                        case 1:
                            dy3Var2.y(true, true, 0.5f);
                            return;
                        case 2:
                            dy3Var2.y(true, true, 1.0f);
                            return;
                        case 3:
                            dy3Var2.y(true, true, 1.5f);
                            return;
                        default:
                            dy3Var2.y(true, true, 2.0f);
                            return;
                    }
                }
            });
            c6.setSelectorColor(268435455);
            a8VarArr[4] = c6;
            bf8Var.g3 = w37Var;
            w37Var.u0(true, qkb.E1);
            Context context2 = bf8Var.getContext();
            x73 x73Var = this.d;
            a8 a8Var = new a8(0, x73Var, context2, false, false);
            bf8Var.h3 = a8Var;
            a8Var.k(ki6.M0(2131744724, null), 2131232383, null);
            bf8Var.a1(true);
            bf8Var.h3.setMinimumWidth(nm.M(196.0f));
            bf8Var.h3.setRightIcon(2131232074);
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(bf8Var.h3);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) bf8Var.h3.getLayoutParams();
            if (ki6.a0) {
                layoutParams3.gravity = 5;
            }
            layoutParams3.width = -1;
            layoutParams3.height = nm.M(48.0f);
            bf8Var.h3.setLayoutParams(layoutParams3);
            int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b((ActionBarPopupWindow$ActionBarPopupWindowLayout) bf8Var.g3.b);
            a8 a8Var2 = bf8Var.h3;
            a8Var2.T = new qe8(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 0);
            a8Var2.setOnClickListener(new re8(this, (byte) 2));
            actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
            if (z) {
                j8 j8Var = new j8(aje.B8, x73Var, bf8Var.getContext());
                j8Var.setTag(2131296439, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var, nqh.o(-1, 8));
                return;
            }
            return;
        }
        bf8Var.g3 = null;
        bf8Var.h3 = null;
    }

    public final void u(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, TL_stories.StoryItem storyItem) {
        tub O0;
        bf8 bf8Var = this.x;
        if (bf8Var.h1 && storyItem != null && !(storyItem.media instanceof TLRPC.TL_messageMediaVideoStream) && (O0 = gj7.w1(bf8Var.g2).O0(Long.valueOf(-bf8Var.f1))) != null) {
            vub P0 = gj7.w1(bf8Var.g2).P0(O0.id);
            if (P0 == null) {
                P0 = xl7.b0(bf8Var.g2).I0(O0.id, true, new CountDownLatch(1), false, false, 0);
            }
            if (P0 != null && P0.can_view_stats) {
                r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232393, ki6.M0(2131742988, null), false, this.d).setOnClickListener(new th(this, storyItem, this.e, O0, (byte) 14));
            }
        }
    }
}
