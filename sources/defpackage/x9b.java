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
                iw6 d0 = iw6.d0(nabVar.a);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = nabVar.I1;
                if (tL_messages_stickerSet != null && d0.D0(tL_messages_stickerSet.set.id, true)) {
                    z = false;
                } else {
                    z = true;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = nabVar.I1;
                if (tL_messages_stickerSet2 != null && (stickerSet = tL_messages_stickerSet2.set) != null && stickerSet.creator && nabVar.o1 == null) {
                    nabVar.n1.e(3, 2131232801, qf6.M0(2131744492, null));
                    nabVar.n1.e(4, 2131232124, qf6.M0(2131751221, null));
                    if (z) {
                        nabVar.o1 = nabVar.n1.e(5, 2131232116, qf6.M0(2131751555, null));
                    } else {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, nabVar.H0, nabVar.getContext());
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
                        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232065, qf6.M0(2131753741, null), false, nabVar.H0).setOnClickListener(new x9b(nabVar, (byte) 4));
                        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, qf6.M0(2131744502, null), false, nabVar.H0);
                        int i2 = wtb.q7;
                        nabVar.Q(i2);
                        c.c(i2, i2);
                        c.h(0.1f, i2);
                        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, qf6.M0(2131744495, null), false, nabVar.H0).setOnClickListener(new x9b(nabVar, (byte) 5));
                        c.setOnClickListener(new x9b(nabVar, (byte) 6));
                        nabVar.o1 = nabVar.n1.i(2131232116, null, qf6.M0(2131751555, null), actionBarPopupWindow$ActionBarPopupWindowLayout);
                    }
                    nabVar.n1.a(-1);
                    p77 p77Var = new p77(nabVar.a, 4, nabVar.H0, nabVar.getContext(), new ArrayList());
                    p77Var.setOnClickListener(new x9b(nabVar, (byte) 7));
                    p77Var.setTag(2131296439, 1);
                    r7 r7Var = nabVar.n1;
                    r7Var.q();
                    r7Var.b.a(p77Var, new LinearLayout.LayoutParams(-1, -2));
                    int v0 = wtb.v0(wtb.q7, nabVar.H0);
                    nabVar.o1.d(v0, v0);
                    nabVar.o1.setSelectorColor(wtb.p1(0.1f, v0));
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
                iw6.d0(nabVar.a).i2(nabVar.getContext(), nabVar.I1, 1, nabVar.B1, true, true);
                return;
            case 6:
                nabVar.n1.p();
                sab.b(nabVar.I1.set, nabVar.H0, nabVar.getContext(), new z9b(nabVar, (byte) 4));
                return;
            case 7:
                nabVar.n1.p();
                nabVar.dismiss();
                pl.f3(new z9b(nabVar, (byte) 3), 200L);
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
                dh5 dh5Var = nabVar.T1;
                ih5 ih5Var = dh5Var.c;
                w86 w86Var = ih5Var.h;
                boolean z2 = ih5Var.O;
                int K0 = w86Var.K0();
                wb9 wb9Var = (wb9) ih5Var.d.L(K0);
                if (wb9Var != null) {
                    i = wb9Var.a.getTop();
                } else {
                    i = Integer.MAX_VALUE;
                }
                int i3 = ih5Var.n;
                if (dh5Var.a) {
                    ih5Var.r = null;
                    ih5Var.s = true;
                } else {
                    ih5Var.r = dh5Var.b;
                    ih5Var.s = false;
                }
                if (z2) {
                    pl.f3(new sc5(dh5Var, (byte) 8), 350L);
                }
                ih5Var.m0();
                ih5Var.k0(ih5Var.r, true);
                if (i3 != -1) {
                    if (!ih5Var.N) {
                        for (int i4 = 0; i4 < ih5Var.d.getChildCount(); i4++) {
                            View childAt = ih5Var.d.getChildAt(i4);
                            if (ih5Var.d.U(childAt).b() == ih5Var.F + i3) {
                                ((k9b) childAt).b(false, true);
                            }
                        }
                    }
                    ih5Var.e.g(i3);
                }
                if (ih5Var.n != -1) {
                    if (!ih5Var.N) {
                        for (int i5 = 0; i5 < ih5Var.d.getChildCount(); i5++) {
                            View childAt2 = ih5Var.d.getChildAt(i5);
                            if (ih5Var.d.U(childAt2).b() == ih5Var.F + ih5Var.n) {
                                ((k9b) childAt2).b(true, true);
                            }
                        }
                    }
                    ih5Var.e.g(ih5Var.n);
                }
                if (i != Integer.MAX_VALUE && !z2) {
                    ih5Var.h.g1(K0 + 1, i);
                }
                if (ih5Var.N) {
                    ih5Var.M.P("", false);
                    braVar = ((e) ih5Var).simpleActionBar;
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
                    Runnable runnable = (Runnable) iw6.d0(nabVar.a).U.f(nabVar.L1.id);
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
                iw6.d0(nabVar.a).i2(nabVar.getContext(), nabVar.I1, 1, nabVar.B1, true, nabVar.Z1);
                return;
            case 13:
                nabVar.dismiss();
                iw6.d0(nabVar.a).i2(nabVar.getContext(), nabVar.I1, 0, nabVar.B1, true, nabVar.Z1);
                return;
            default:
                nab nabVar2 = this.b;
                Context context = nabVar2.getContext();
                int[] iArr = {0};
                FrameLayout frameLayout = new FrameLayout(context);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                String M0 = qf6.M0(2131748985, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                alertDialog$Builder.j(qf6.M0(2131747968, null), new dx9((byte) 26));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                linearLayout.addView(frameLayout, sye.t(-1, 36, 51, 24, 6, 24, 0));
                TextView textView = new TextView(context);
                TextView textView2 = new TextView(context);
                textView2.setTextSize(1, 16.0f);
                uub.X(textView2, wtb.t5, nabVar2.H0);
                textView2.setMaxLines(1);
                textView2.setLines(1);
                textView2.setText("t.me/addstickers/");
                textView2.setInputType(16385);
                textView2.setGravity(51);
                textView2.setSingleLine(true);
                textView2.setVisibility(4);
                textView2.setImeOptions(6);
                textView2.setPadding(0, pl.M(4.0f), 0, 0);
                frameLayout.addView(textView2, sye.e(-2, 36, 51));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                editTextBoldCursor.setBackground(null);
                uub.F(editTextBoldCursor, wtb.u5, wtb.v5, wtb.q7, null);
                editTextBoldCursor.setTextSize(1, 16.0f);
                uub.X(editTextBoldCursor, wtb.j5, nabVar2.H0);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setLines(1);
                editTextBoldCursor.setInputType(16385);
                editTextBoldCursor.setGravity(51);
                editTextBoldCursor.setSingleLine(true);
                editTextBoldCursor.setImeOptions(5);
                uub.l(editTextBoldCursor, 30, wtb.G6, nabVar2.H0);
                editTextBoldCursor.setCursorSize(pl.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setPadding(0, pl.M(4.0f), 0, 0);
                editTextBoldCursor.addTextChangedListener(new d58(nabVar2, iArr, textView, editTextBoldCursor));
                frameLayout.addView(editTextBoldCursor, sye.e(-1, 36, 51));
                editTextBoldCursor.setOnEditorActionListener(new xg4(alertDialog$Builder, (byte) 3));
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                alertDialog$Builder.g(qf6.M0(2131752562, null), new wg4(editTextBoldCursor, (byte) 5));
                textView.setText(pl.U2(qf6.M0(2131748984, null)));
                textView.setTextSize(1, 14.0f);
                textView.setPadding(pl.M(23.0f), pl.M(12.0f), pl.M(23.0f), pl.M(6.0f));
                uub.X(textView, wtb.q5, nabVar2.H0);
                linearLayout.addView(textView, sye.o(-1, -2));
                qdVar.setOnShowListener(new yg4(editTextBoldCursor, (byte) 3));
                qdVar.show();
                editTextBoldCursor.requestFocus();
                qdVar.c(-1).setOnClickListener(new fg(nabVar2, iArr, editTextBoldCursor, textView, textView2, alertDialog$Builder, (byte) 4));
                return;
        }
    }
}
