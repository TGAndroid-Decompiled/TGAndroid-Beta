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
public final class y7b implements View.OnClickListener {
    public final byte a;
    public final p8b b;

    public y7b(p8b p8bVar, byte b) {
        this.a = b;
        this.b = p8bVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        TLRPC.StickerSet stickerSet;
        int i;
        cpa cpaVar;
        byte b = this.a;
        p8b p8bVar = this.b;
        switch (b) {
            case 0:
                p8bVar.dismiss();
                return;
            case 1:
                qu6 d0 = qu6.d0(p8bVar.a);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = p8bVar.M1;
                if (tL_messages_stickerSet != null && d0.D0(tL_messages_stickerSet.set.id, true)) {
                    z = false;
                } else {
                    z = true;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = p8bVar.M1;
                if (tL_messages_stickerSet2 != null && (stickerSet = tL_messages_stickerSet2.set) != null && stickerSet.creator && p8bVar.s1 == null) {
                    p8bVar.r1.e(3, 2131232800, xd6.M0(2131744500, null));
                    p8bVar.r1.e(4, 2131232124, xd6.M0(2131751221, null));
                    if (z) {
                        p8bVar.s1 = p8bVar.r1.e(5, 2131232116, xd6.M0(2131751555, null));
                    } else {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, p8bVar.J0, p8bVar.getContext());
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
                        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232065, xd6.M0(2131753741, null), false, p8bVar.J0).setOnClickListener(new y7b(p8bVar, (byte) 4));
                        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, xd6.M0(2131744510, null), false, p8bVar.J0);
                        int i2 = xrb.q7;
                        p8bVar.T(i2);
                        c.c(i2, i2);
                        c.h(0.1f, i2);
                        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, xd6.M0(2131744503, null), false, p8bVar.J0).setOnClickListener(new y7b(p8bVar, (byte) 5));
                        c.setOnClickListener(new y7b(p8bVar, (byte) 6));
                        p8bVar.s1 = p8bVar.r1.i(2131232116, null, xd6.M0(2131751555, null), actionBarPopupWindow$ActionBarPopupWindowLayout);
                    }
                    p8bVar.r1.a(-1);
                    w57 w57Var = new w57(p8bVar.a, 4, p8bVar.J0, p8bVar.getContext(), new ArrayList());
                    w57Var.setOnClickListener(new y7b(p8bVar, (byte) 7));
                    w57Var.setTag(2131296439, 1);
                    r7 r7Var = p8bVar.r1;
                    r7Var.q();
                    r7Var.b.a(w57Var, new LinearLayout.LayoutParams(-1, -2));
                    int v0 = xrb.v0(xrb.q7, p8bVar.J0);
                    p8bVar.s1.d(v0, v0);
                    p8bVar.s1.setSelectorColor(xrb.p1(0.1f, v0));
                    if (p8bVar.s1.getRightIcon() != null) {
                        p8bVar.s1.getRightIcon().setColorFilter(v0);
                    }
                }
                if (p8bVar.r1.getPopupLayout() != null) {
                    p8bVar.r1.getPopupLayout().requestLayout();
                }
                p8bVar.r1.U(null, null);
                return;
            case 2:
                p8bVar.J0();
                return;
            case 3:
                if (p8bVar.S1 != null) {
                    p8bVar.N0(p8bVar.O1);
                    p8bVar.J0();
                    p8bVar.O1 = null;
                    return;
                }
                p8bVar.V1.e(p8bVar.N1, null, p8bVar.M1, null, p8bVar.c2, true, 0, 0);
                p8bVar.dismiss();
                return;
            case 4:
                p8bVar.r1.getPopupLayout().getSwipeBack().b(true);
                return;
            case 5:
                p8bVar.r1.p();
                p8bVar.dismiss();
                qu6.d0(p8bVar.a).i2(p8bVar.getContext(), p8bVar.M1, 1, p8bVar.F1, true, true);
                return;
            case 6:
                p8bVar.r1.p();
                u8b.b(p8bVar.M1.set, p8bVar.J0, p8bVar.getContext(), new a8b(p8bVar, (byte) 4));
                return;
            case 7:
                p8bVar.r1.p();
                p8bVar.dismiss();
                hl.e3(new a8b(p8bVar, (byte) 3), 200L);
                return;
            case 8:
                e eVar = p8bVar.F1;
                if (eVar != null) {
                    new io8(eVar, 11, false).show();
                    return;
                } else if (p8bVar.getContext() instanceof LaunchActivity) {
                    ((LaunchActivity) p8bVar.getContext()).t0(new PremiumPreviewFragment(0, null));
                    return;
                } else {
                    return;
                }
            case 9:
                kf5 kf5Var = p8bVar.X1;
                pf5 pf5Var = kf5Var.c;
                e76 e76Var = pf5Var.h;
                boolean z2 = pf5Var.O;
                int K0 = e76Var.K0();
                ba9 ba9Var = (ba9) pf5Var.d.L(K0);
                if (ba9Var != null) {
                    i = ba9Var.a.getTop();
                } else {
                    i = Integer.MAX_VALUE;
                }
                int i3 = pf5Var.n;
                if (kf5Var.a) {
                    pf5Var.r = null;
                    pf5Var.s = true;
                } else {
                    pf5Var.r = kf5Var.b;
                    pf5Var.s = false;
                }
                if (z2) {
                    hl.e3(new ub5(kf5Var, (byte) 6), 350L);
                }
                pf5Var.l0();
                pf5Var.j0(pf5Var.r, true);
                if (i3 != -1) {
                    if (!pf5Var.N) {
                        for (int i4 = 0; i4 < pf5Var.d.getChildCount(); i4++) {
                            View childAt = pf5Var.d.getChildAt(i4);
                            if (pf5Var.d.U(childAt).b() == pf5Var.F + i3) {
                                ((l7b) childAt).b(false, true);
                            }
                        }
                    }
                    pf5Var.e.g(i3);
                }
                if (pf5Var.n != -1) {
                    if (!pf5Var.N) {
                        for (int i5 = 0; i5 < pf5Var.d.getChildCount(); i5++) {
                            View childAt2 = pf5Var.d.getChildAt(i5);
                            if (pf5Var.d.U(childAt2).b() == pf5Var.F + pf5Var.n) {
                                ((l7b) childAt2).b(true, true);
                            }
                        }
                    }
                    pf5Var.e.g(pf5Var.n);
                }
                if (i != Integer.MAX_VALUE && !z2) {
                    pf5Var.h.g1(K0 + 1, i);
                }
                if (pf5Var.N) {
                    pf5Var.M.P("", false);
                    cpaVar = ((e) pf5Var).simpleActionBar;
                    cpaVar.o(true);
                }
                p8bVar.dismiss();
                return;
            case 10:
                p8bVar.dismiss();
                n8b n8bVar = p8bVar.W1;
                if (n8bVar != null) {
                    n8bVar.a();
                }
                if (p8bVar.P1 != null) {
                    Runnable runnable = (Runnable) qu6.d0(p8bVar.a).U.f(p8bVar.P1.id);
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    TLRPC.TL_messages_installStickerSet tL_messages_installStickerSet = new TLRPC.TL_messages_installStickerSet();
                    tL_messages_installStickerSet.stickerset = p8bVar.P1;
                    ConnectionsManager.getInstance(p8bVar.a).sendRequest(tL_messages_installStickerSet, new pt9(p8bVar, (byte) 7));
                    return;
                }
                return;
            case 11:
                if (p8bVar.L1) {
                    p8bVar.G0();
                    return;
                } else {
                    p8bVar.I0();
                    return;
                }
            case 12:
                p8bVar.dismiss();
                qu6.d0(p8bVar.a).i2(p8bVar.getContext(), p8bVar.M1, 1, p8bVar.F1, true, p8bVar.d2);
                return;
            case 13:
                p8bVar.dismiss();
                qu6.d0(p8bVar.a).i2(p8bVar.getContext(), p8bVar.M1, 0, p8bVar.F1, true, p8bVar.d2);
                return;
            default:
                p8b p8bVar2 = this.b;
                Context context = p8bVar2.getContext();
                int[] iArr = {0};
                FrameLayout frameLayout = new FrameLayout(context);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                String M0 = xd6.M0(2131748985, null);
                id idVar = alertDialog$Builder.a;
                idVar.S = M0;
                alertDialog$Builder.j(xd6.M0(2131747973, null), new bv9((byte) 27));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                linearLayout.addView(frameLayout, rwe.t(-1, 36, 51, 24, 6, 24, 0));
                TextView textView = new TextView(context);
                TextView textView2 = new TextView(context);
                textView2.setTextSize(1, 16.0f);
                vsb.X(textView2, xrb.t5, p8bVar2.J0);
                textView2.setMaxLines(1);
                textView2.setLines(1);
                textView2.setText("t.me/addstickers/");
                textView2.setInputType(16385);
                textView2.setGravity(51);
                textView2.setSingleLine(true);
                textView2.setVisibility(4);
                textView2.setImeOptions(6);
                textView2.setPadding(0, hl.M(4.0f), 0, 0);
                frameLayout.addView(textView2, rwe.e(-2, 36, 51));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                editTextBoldCursor.setBackground(null);
                vsb.F(editTextBoldCursor, xrb.u5, xrb.v5, xrb.q7, null);
                editTextBoldCursor.setTextSize(1, 16.0f);
                vsb.X(editTextBoldCursor, xrb.j5, p8bVar2.J0);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setLines(1);
                editTextBoldCursor.setInputType(16385);
                editTextBoldCursor.setGravity(51);
                editTextBoldCursor.setSingleLine(true);
                editTextBoldCursor.setImeOptions(5);
                vsb.l(editTextBoldCursor, 30, xrb.G6, p8bVar2.J0);
                editTextBoldCursor.setCursorSize(hl.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setPadding(0, hl.M(4.0f), 0, 0);
                editTextBoldCursor.addTextChangedListener(new j38(p8bVar2, iArr, textView, editTextBoldCursor));
                frameLayout.addView(editTextBoldCursor, rwe.e(-1, 36, 51));
                editTextBoldCursor.setOnEditorActionListener(new gf4(alertDialog$Builder, (byte) 3));
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                alertDialog$Builder.g(xd6.M0(2131752562, null), new ff4(editTextBoldCursor, (byte) 5));
                textView.setText(hl.T2(xd6.M0(2131748984, null)));
                textView.setTextSize(1, 14.0f);
                textView.setPadding(hl.M(23.0f), hl.M(12.0f), hl.M(23.0f), hl.M(6.0f));
                vsb.X(textView, xrb.q5, p8bVar2.J0);
                linearLayout.addView(textView, rwe.o(-1, -2));
                idVar.setOnShowListener(new hf4(editTextBoldCursor, (byte) 3));
                idVar.show();
                editTextBoldCursor.requestFocus();
                idVar.c(-1).setOnClickListener(new xf(p8bVar2, iArr, editTextBoldCursor, textView, textView2, alertDialog$Builder, (byte) 4));
                return;
        }
    }
}
