package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class x9b implements View.OnClickListener {
    public final byte a;
    public final nab b;

    public x9b(nab nabVar, byte b) {
        this.a = b;
        this.b = nabVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        TLRPC.StickerSet stickerSet;
        int i;
        bra braVar;
        byte b = this.a;
        nab nabVar = this.b;
        switch (b) {
            case 0:
                nabVar.dismiss();
                return;
            case 1:
                hw6 d0 = hw6.d0(nabVar.a);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = nabVar.I1;
                if (tL_messages_stickerSet != null && d0.D0(tL_messages_stickerSet.set.id, true)) {
                    z = false;
                } else {
                    z = true;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = nabVar.I1;
                if (tL_messages_stickerSet2 != null && (stickerSet = tL_messages_stickerSet2.set) != null && stickerSet.creator && nabVar.o1 == null) {
                    nabVar.n1.e(3, 2131232801, pf6.M0(2131744494, null));
                    nabVar.n1.e(4, 2131232124, pf6.M0(2131751221, null));
                    if (z) {
                        nabVar.o1 = nabVar.n1.e(5, 2131232116, pf6.M0(2131751555, null));
                    } else {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, nabVar.H0, nabVar.getContext());
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
                        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232065, pf6.M0(2131753741, null), false, nabVar.H0).setOnClickListener(new x9b(nabVar, (byte) 4));
                        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, pf6.M0(2131744504, null), false, nabVar.H0);
                        int i2 = xtb.q7;
                        nabVar.Q(i2);
                        c.c(i2, i2);
                        c.h(0.1f, i2);
                        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, pf6.M0(2131744497, null), false, nabVar.H0).setOnClickListener(new x9b(nabVar, (byte) 5));
                        c.setOnClickListener(new x9b(nabVar, (byte) 6));
                        nabVar.o1 = nabVar.n1.i(2131232116, null, pf6.M0(2131751555, null), actionBarPopupWindow$ActionBarPopupWindowLayout);
                    }
                    nabVar.n1.a(-1);
                    o77 o77Var = new o77(nabVar.a, 4, nabVar.H0, nabVar.getContext(), new ArrayList());
                    o77Var.setOnClickListener(new x9b(nabVar, (byte) 7));
                    o77Var.setTag(2131296439, 1);
                    r7 r7Var = nabVar.n1;
                    r7Var.q();
                    r7Var.b.a(o77Var, new LinearLayout.LayoutParams(-1, -2));
                    int v0 = xtb.v0(xtb.q7, nabVar.H0);
                    nabVar.o1.d(v0, v0);
                    nabVar.o1.setSelectorColor(xtb.p1(0.1f, v0));
                    if (nabVar.o1.getRightIcon() != null) {
                        nabVar.o1.getRightIcon().setColorFilter(v0);
                    }
                }
                if (nabVar.n1.getPopupLayout() != null) {
                    nabVar.n1.getPopupLayout().requestLayout();
                }
                nabVar.n1.U(null, null);
                return;
            case 2:
                nabVar.D0();
                return;
            case 3:
                if (nabVar.O1 != null) {
                    nabVar.H0(nabVar.K1);
                    nabVar.D0();
                    nabVar.K1 = null;
                    return;
                }
                nabVar.R1.e(nabVar.J1, null, nabVar.I1, null, nabVar.Y1, true, 0, 0);
                nabVar.dismiss();
                return;
            case 4:
                nabVar.n1.getPopupLayout().getSwipeBack().b(true);
                return;
            case 5:
                nabVar.n1.p();
                nabVar.dismiss();
                hw6.d0(nabVar.a).i2(nabVar.getContext(), nabVar.I1, 1, nabVar.B1, true, true);
                return;
            case 6:
                nabVar.n1.p();
                sab.b(nabVar.I1.set, nabVar.H0, nabVar.getContext(), new z9b(nabVar, (byte) 4));
                return;
            case 7:
                nabVar.n1.p();
                nabVar.dismiss();
                ol.e3(new z9b(nabVar, (byte) 3), 200L);
                return;
            case 8:
                e eVar = nabVar.B1;
                if (eVar != null) {
                    new dq8(eVar, 11, false).show();
                    return;
                } else if (nabVar.getContext() instanceof LaunchActivity) {
                    ((LaunchActivity) nabVar.getContext()).t0(new PremiumPreviewFragment(0, null));
                    return;
                } else {
                    return;
                }
            case 9:
                ch5 ch5Var = nabVar.T1;
                hh5 hh5Var = ch5Var.c;
                v86 v86Var = hh5Var.h;
                boolean z2 = hh5Var.O;
                int K0 = v86Var.K0();
                wb9 wb9Var = (wb9) hh5Var.d.L(K0);
                if (wb9Var != null) {
                    i = wb9Var.a.getTop();
                } else {
                    i = Integer.MAX_VALUE;
                }
                int i3 = hh5Var.n;
                if (ch5Var.a) {
                    hh5Var.r = null;
                    hh5Var.s = true;
                } else {
                    hh5Var.r = ch5Var.b;
                    hh5Var.s = false;
                }
                if (z2) {
                    ol.e3(new rc5(ch5Var, (byte) 8), 350L);
                }
                hh5Var.m0();
                hh5Var.k0(hh5Var.r, true);
                if (i3 != -1) {
                    if (!hh5Var.N) {
                        for (int i4 = 0; i4 < hh5Var.d.getChildCount(); i4++) {
                            View childAt = hh5Var.d.getChildAt(i4);
                            if (hh5Var.d.U(childAt).b() == hh5Var.F + i3) {
                                ((k9b) childAt).b(false, true);
                            }
                        }
                    }
                    hh5Var.e.g(i3);
                }
                if (hh5Var.n != -1) {
                    if (!hh5Var.N) {
                        for (int i5 = 0; i5 < hh5Var.d.getChildCount(); i5++) {
                            View childAt2 = hh5Var.d.getChildAt(i5);
                            if (hh5Var.d.U(childAt2).b() == hh5Var.F + hh5Var.n) {
                                ((k9b) childAt2).b(true, true);
                            }
                        }
                    }
                    hh5Var.e.g(hh5Var.n);
                }
                if (i != Integer.MAX_VALUE && !z2) {
                    hh5Var.h.g1(K0 + 1, i);
                }
                if (hh5Var.N) {
                    hh5Var.M.P("", false);
                    braVar = ((e) hh5Var).simpleActionBar;
                    braVar.w(true);
                }
                nabVar.dismiss();
                return;
            case 10:
                nabVar.dismiss();
                lab labVar = nabVar.S1;
                if (labVar != null) {
                    labVar.a();
                }
                if (nabVar.L1 != null) {
                    Runnable runnable = (Runnable) hw6.d0(nabVar.a).U.f(nabVar.L1.id);
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    TLRPC.TL_messages_installStickerSet tL_messages_installStickerSet = new TLRPC.TL_messages_installStickerSet();
                    tL_messages_installStickerSet.stickerset = nabVar.L1;
                    ConnectionsManager.getInstance(nabVar.a).sendRequest(tL_messages_installStickerSet, new iv9(nabVar, (byte) 7));
                    return;
                }
                return;
            case 11:
                if (nabVar.H1) {
                    nabVar.A0();
                    return;
                } else {
                    nabVar.C0();
                    return;
                }
            case 12:
                nabVar.dismiss();
                hw6.d0(nabVar.a).i2(nabVar.getContext(), nabVar.I1, 1, nabVar.B1, true, nabVar.Z1);
                return;
            case 13:
                nabVar.dismiss();
                hw6.d0(nabVar.a).i2(nabVar.getContext(), nabVar.I1, 0, nabVar.B1, true, nabVar.Z1);
                return;
            default:
                nab nabVar2 = this.b;
                Context context = nabVar2.getContext();
                int[] iArr = {0};
                FrameLayout frameLayout = new FrameLayout(context);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                String M0 = pf6.M0(2131748985, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                alertDialog$Builder.j(pf6.M0(2131747968, null), new dx9((byte) 26));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                linearLayout.addView(frameLayout, tye.t(-1, 36, 51, 24, 6, 24, 0));
                TextView textView = new TextView(context);
                TextView textView2 = new TextView(context);
                textView2.setTextSize(1, 16.0f);
                vub.X(textView2, xtb.t5, nabVar2.H0);
                textView2.setMaxLines(1);
                textView2.setLines(1);
                textView2.setText("t.me/addstickers/");
                textView2.setInputType(16385);
                textView2.setGravity(51);
                textView2.setSingleLine(true);
                textView2.setVisibility(4);
                textView2.setImeOptions(6);
                textView2.setPadding(0, ol.M(4.0f), 0, 0);
                frameLayout.addView(textView2, tye.e(-2, 36, 51));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                editTextBoldCursor.setBackground(null);
                vub.F(editTextBoldCursor, xtb.u5, xtb.v5, xtb.q7, null);
                editTextBoldCursor.setTextSize(1, 16.0f);
                vub.X(editTextBoldCursor, xtb.j5, nabVar2.H0);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setLines(1);
                editTextBoldCursor.setInputType(16385);
                editTextBoldCursor.setGravity(51);
                editTextBoldCursor.setSingleLine(true);
                editTextBoldCursor.setImeOptions(5);
                vub.l(editTextBoldCursor, 30, xtb.G6, nabVar2.H0);
                editTextBoldCursor.setCursorSize(ol.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setPadding(0, ol.M(4.0f), 0, 0);
                editTextBoldCursor.addTextChangedListener(new d58(nabVar2, iArr, textView, editTextBoldCursor));
                frameLayout.addView(editTextBoldCursor, tye.e(-1, 36, 51));
                editTextBoldCursor.setOnEditorActionListener(new xg4(alertDialog$Builder, (byte) 3));
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                alertDialog$Builder.g(pf6.M0(2131752562, null), new wg4(editTextBoldCursor, (byte) 5));
                textView.setText(ol.T2(pf6.M0(2131748984, null)));
                textView.setTextSize(1, 14.0f);
                textView.setPadding(ol.M(23.0f), ol.M(12.0f), ol.M(23.0f), ol.M(6.0f));
                vub.X(textView, xtb.q5, nabVar2.H0);
                linearLayout.addView(textView, tye.o(-1, -2));
                pdVar.setOnShowListener(new yg4(editTextBoldCursor, (byte) 3));
                pdVar.show();
                editTextBoldCursor.requestFocus();
                pdVar.c(-1).setOnClickListener(new eg(nabVar2, iArr, editTextBoldCursor, textView, textView2, alertDialog$Builder, (byte) 4));
                return;
        }
    }
}
