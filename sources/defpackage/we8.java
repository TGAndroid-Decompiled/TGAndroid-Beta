package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class we8 extends i9 {
    public boolean c;
    public final s83 d;
    public final gmb e;
    public final boolean f;
    public final boolean h;
    public final boolean n;
    public final Context r;
    public final ze8 s;
    public final boolean[] w;
    public final bf8 x;

    public we8(bf8 bf8Var, Context context, s83 s83Var, s83 s83Var2, gmb gmbVar, boolean z, boolean z2, boolean z3, Context context2, ze8 ze8Var, boolean[] zArr) {
        super(context, s83Var, true);
        this.x = bf8Var;
        this.d = s83Var2;
        this.e = gmbVar;
        this.f = z;
        this.h = z2;
        this.n = z3;
        this.r = context2;
        this.s = ze8Var;
        this.w = zArr;
    }

    @Override
    public final void j(org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.we8.j(org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout):void");
    }

    @Override
    public final void k() {
        if (!this.c && !this.w[0]) {
            bm.f3(new ne8(this, (byte) 3));
        }
        bf8 bf8Var = this.x;
        bf8Var.U0 = null;
        bf8Var.T0 = null;
    }

    public final void r(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z) {
        af8 af8Var;
        boolean z2 = this.f;
        bf8 bf8Var = this.x;
        if (z2 && ((af8Var = bf8Var.p1) == null || af8Var.b == null)) {
            Context context = bf8Var.getContext();
            xr8 swipeBack = actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack();
            final vt4 vt4Var = new vt4(this, actionBarPopupWindow$ActionBarPopupWindowLayout, false, (byte) 16);
            s37 s37Var = new s37((byte) 22);
            c8[] c8VarArr = new c8[5];
            s37Var.d = c8VarArr;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, null, context);
            s37Var.b = actionBarPopupWindow$ActionBarPopupWindowLayout2;
            actionBarPopupWindow$ActionBarPopupWindowLayout2.setFitItems(true);
            c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232067, fi6.M0(2131753742, null), false, null);
            c.setOnClickListener(new g80(swipeBack, (byte) 3));
            c.d(-328966, -328966);
            c.setSelectorColor(268435455);
            View b6Var = new b6(context, (byte) 8);
            b6Var.setMinimumWidth(bm.M(196.0f));
            b6Var.setBackgroundColor(-15198184);
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) b6Var.getLayoutParams();
            if (fi6.a0) {
                layoutParams.gravity = 5;
            }
            layoutParams.width = -1;
            layoutParams.height = bm.M(8.0f);
            b6Var.setLayoutParams(layoutParams);
            x7 x7Var = new x7(context, null);
            s37Var.c = x7Var;
            x7Var.setMinimumWidth(bm.M(196.0f));
            x7Var.setDrawShadow(false);
            x7Var.setBackgroundColor(-14540254);
            x7Var.setTextColor(-1);
            x7Var.setOnValueChange(new la2(vt4Var, (byte) 6));
            actionBarPopupWindow$ActionBarPopupWindowLayout2.a(x7Var, x2f.o(-1, 44));
            View b6Var2 = new b6(context, (byte) 9);
            b6Var2.setMinimumWidth(bm.M(196.0f));
            b6Var2.setBackgroundColor(-15198184);
            actionBarPopupWindow$ActionBarPopupWindowLayout2.addView(b6Var2);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) b6Var2.getLayoutParams();
            if (fi6.a0) {
                layoutParams2.gravity = 5;
            }
            layoutParams2.width = -1;
            layoutParams2.height = bm.M(8.0f);
            b6Var2.setLayoutParams(layoutParams2);
            c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232379, fi6.M0(2131744823, null), false, null);
            c2.d(-328966, -328966);
            c2.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    vt4 vt4Var2 = vt4Var;
                    switch (b) {
                        case 0:
                            vt4Var2.T(true, true, 0.2f);
                            return;
                        case 1:
                            vt4Var2.T(true, true, 0.5f);
                            return;
                        case 2:
                            vt4Var2.T(true, true, 1.0f);
                            return;
                        case 3:
                            vt4Var2.T(true, true, 1.5f);
                            return;
                        default:
                            vt4Var2.T(true, true, 2.0f);
                            return;
                    }
                }
            });
            c2.setSelectorColor(268435455);
            c8VarArr[0] = c2;
            c8 c3 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232383, fi6.M0(2131744826, null), false, null);
            c3.d(-328966, -328966);
            c3.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    vt4 vt4Var2 = vt4Var;
                    switch (b) {
                        case 0:
                            vt4Var2.T(true, true, 0.2f);
                            return;
                        case 1:
                            vt4Var2.T(true, true, 0.5f);
                            return;
                        case 2:
                            vt4Var2.T(true, true, 1.0f);
                            return;
                        case 3:
                            vt4Var2.T(true, true, 1.5f);
                            return;
                        default:
                            vt4Var2.T(true, true, 2.0f);
                            return;
                    }
                }
            });
            c3.setSelectorColor(268435455);
            c8VarArr[1] = c3;
            c8 c4 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232382, fi6.M0(2131744827, null), false, null);
            c4.d(-328966, -328966);
            c4.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    vt4 vt4Var2 = vt4Var;
                    switch (b) {
                        case 0:
                            vt4Var2.T(true, true, 0.2f);
                            return;
                        case 1:
                            vt4Var2.T(true, true, 0.5f);
                            return;
                        case 2:
                            vt4Var2.T(true, true, 1.0f);
                            return;
                        case 3:
                            vt4Var2.T(true, true, 1.5f);
                            return;
                        default:
                            vt4Var2.T(true, true, 2.0f);
                            return;
                    }
                }
            });
            c4.setSelectorColor(268435455);
            c8VarArr[2] = c4;
            c8 c5 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232380, fi6.M0(2131744830, null), false, null);
            c5.d(-328966, -328966);
            c5.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    vt4 vt4Var2 = vt4Var;
                    switch (b) {
                        case 0:
                            vt4Var2.T(true, true, 0.2f);
                            return;
                        case 1:
                            vt4Var2.T(true, true, 0.5f);
                            return;
                        case 2:
                            vt4Var2.T(true, true, 1.0f);
                            return;
                        case 3:
                            vt4Var2.T(true, true, 1.5f);
                            return;
                        default:
                            vt4Var2.T(true, true, 2.0f);
                            return;
                    }
                }
            });
            c5.setSelectorColor(268435455);
            c8VarArr[3] = c5;
            c8 c6 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout2, 2131232384, fi6.M0(2131744824, null), false, null);
            c6.d(-328966, -328966);
            c6.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    vt4 vt4Var2 = vt4Var;
                    switch (b) {
                        case 0:
                            vt4Var2.T(true, true, 0.2f);
                            return;
                        case 1:
                            vt4Var2.T(true, true, 0.5f);
                            return;
                        case 2:
                            vt4Var2.T(true, true, 1.0f);
                            return;
                        case 3:
                            vt4Var2.T(true, true, 1.5f);
                            return;
                        default:
                            vt4Var2.T(true, true, 2.0f);
                            return;
                    }
                }
            });
            c6.setSelectorColor(268435455);
            c8VarArr[4] = c6;
            bf8Var.d3 = s37Var;
            s37Var.x0(true, gmb.B1);
            Context context2 = bf8Var.getContext();
            s83 s83Var = this.d;
            c8 c8Var = new c8(0, s83Var, context2, false, false);
            bf8Var.e3 = c8Var;
            c8Var.k(fi6.M0(2131744831, null), 2131232378, null);
            bf8Var.a1(true);
            bf8Var.e3.setMinimumWidth(bm.M(196.0f));
            bf8Var.e3.setRightIcon(2131232069);
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(bf8Var.e3);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) bf8Var.e3.getLayoutParams();
            if (fi6.a0) {
                layoutParams3.gravity = 5;
            }
            layoutParams3.width = -1;
            layoutParams3.height = bm.M(48.0f);
            bf8Var.e3.setLayoutParams(layoutParams3);
            int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b((ActionBarPopupWindow$ActionBarPopupWindowLayout) bf8Var.d3.b);
            c8 c8Var2 = bf8Var.e3;
            c8Var2.Q = new qe8(actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 0);
            c8Var2.setOnClickListener(new re8(this, (byte) 2));
            actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
            if (z) {
                l8 l8Var = new l8(vxb.B8, s83Var, bf8Var.getContext());
                l8Var.setTag(2131296439, 1);
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, x2f.o(-1, 8));
                return;
            }
            return;
        }
        bf8Var.d3 = null;
        bf8Var.e3 = null;
    }

    public final void s(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, TL_stories.StoryItem storyItem) {
        TLRPC.Chat M0;
        bf8 bf8Var = this.x;
        if (bf8Var.e1 && storyItem != null && !(storyItem.media instanceof TLRPC.TL_messageMediaVideoStream) && (M0 = ij7.s1(bf8Var.d2).M0(Long.valueOf(-bf8Var.c1))) != null) {
            TLRPC.ChatFull N0 = ij7.s1(bf8Var.d2).N0(M0.id);
            if (N0 == null) {
                N0 = wl7.a0(bf8Var.d2).G0(M0.id, true, new CountDownLatch(1), false, false, 0);
            }
            if (N0 != null && N0.can_view_stats) {
                t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232388, fi6.M0(2131743097, null), false, this.d).setOnClickListener(new wg(this, storyItem, this.e, M0, (byte) 14));
            }
        }
    }
}
