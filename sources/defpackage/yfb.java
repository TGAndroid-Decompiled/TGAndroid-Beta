package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_installStickerSet;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class yfb implements View.OnClickListener {
    public final byte a;
    public final ngb b;

    public yfb(ngb ngbVar, byte b) {
        this.a = b;
        this.b = ngbVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        TLRPC.StickerSet stickerSet;
        int i;
        dxa dxaVar;
        byte b = this.a;
        ngb ngbVar = this.b;
        switch (b) {
            case 0:
                ngbVar.dismiss();
                return;
            case 1:
                uz6 e0 = uz6.e0(ngbVar.a);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = ngbVar.I1;
                if (tL_messages_stickerSet != null && e0.E0(tL_messages_stickerSet.set.id, true)) {
                    z = false;
                } else {
                    z = true;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = ngbVar.I1;
                if (tL_messages_stickerSet2 != null && (stickerSet = tL_messages_stickerSet2.set) != null && stickerSet.creator && ngbVar.o1 == null) {
                    ngbVar.n1.e(3, 2131232812, wi6.M0(2131744332, null));
                    ngbVar.n1.e(4, 2131232130, wi6.M0(2131751220, null));
                    if (z) {
                        ngbVar.o1 = ngbVar.n1.e(5, 2131232122, wi6.M0(2131751554, null));
                    } else {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, ngbVar.H0, ngbVar.getContext());
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
                        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232071, wi6.M0(2131753742, null), false, ngbVar.H0).setOnClickListener(new yfb(ngbVar, (byte) 4));
                        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, wi6.M0(2131744342, null), false, ngbVar.H0);
                        int i2 = p0c.k7;
                        ngbVar.Q(i2);
                        c.c(i2, i2);
                        c.i(0.1f, i2);
                        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, wi6.M0(2131744335, null), false, ngbVar.H0).setOnClickListener(new yfb(ngbVar, (byte) 5));
                        c.setOnClickListener(new yfb(ngbVar, (byte) 6));
                        ngbVar.o1 = ngbVar.n1.i(2131232122, null, wi6.M0(2131751554, null), actionBarPopupWindow$ActionBarPopupWindowLayout);
                    }
                    ngbVar.n1.a(-1);
                    ab7 ab7Var = new ab7(ngbVar.a, 4, ngbVar.H0, ngbVar.getContext(), new ArrayList());
                    ab7Var.setOnClickListener(new yfb(ngbVar, (byte) 7));
                    ab7Var.setTag(2131296439, 1);
                    t7 t7Var = ngbVar.n1;
                    t7Var.q();
                    t7Var.b.a(ab7Var, new LinearLayout.LayoutParams(-1, -2));
                    int u0 = p0c.u0(p0c.k7, ngbVar.H0);
                    ngbVar.o1.d(u0, u0);
                    ngbVar.o1.setSelectorColor(p0c.p1(0.1f, u0));
                    if (ngbVar.o1.getRightIcon() != null) {
                        ngbVar.o1.getRightIcon().setColorFilter(u0);
                    }
                }
                if (ngbVar.n1.getPopupLayout() != null) {
                    ngbVar.n1.getPopupLayout().requestLayout();
                }
                ngbVar.n1.U(null, null);
                return;
            case 2:
                ngbVar.E0();
                return;
            case 3:
                if (ngbVar.O1 != null) {
                    ngbVar.I0(ngbVar.K1);
                    ngbVar.E0();
                    ngbVar.K1 = null;
                    return;
                }
                ngbVar.R1.e(ngbVar.J1, null, ngbVar.I1, null, ngbVar.Y1, true, 0, 0);
                ngbVar.dismiss();
                return;
            case 4:
                ngbVar.n1.getPopupLayout().getSwipeBack().b(true);
                return;
            case 5:
                ngbVar.n1.p();
                ngbVar.dismiss();
                uz6.e0(ngbVar.a).j2(ngbVar.getContext(), ngbVar.I1, 1, ngbVar.B1, true, true);
                return;
            case 6:
                ngbVar.n1.p();
                sgb.b(ngbVar.I1.set, ngbVar.H0, ngbVar.getContext(), new agb(ngbVar, (byte) 4));
                return;
            case 7:
                ngbVar.n1.p();
                ngbVar.dismiss();
                bm.h3(new agb(ngbVar, (byte) 3), 200L);
                return;
            case 8:
                e eVar = ngbVar.B1;
                if (eVar != null) {
                    new lv8(eVar, 11, false).show();
                    return;
                } else if (ngbVar.getContext() instanceof LaunchActivity) {
                    ((LaunchActivity) ngbVar.getContext()).u0(new PremiumPreviewFragment(0, null));
                    return;
                } else {
                    return;
                }
            case 9:
                fk5 fk5Var = ngbVar.T1;
                kk5 kk5Var = fk5Var.c;
                cc6 cc6Var = kk5Var.h;
                boolean z2 = kk5Var.O;
                int K0 = cc6Var.K0();
                lh9 lh9Var = (lh9) kk5Var.d.N(K0);
                if (lh9Var != null) {
                    i = lh9Var.a.getTop();
                } else {
                    i = Integer.MAX_VALUE;
                }
                int i3 = kk5Var.n;
                if (fk5Var.a) {
                    kk5Var.r = null;
                    kk5Var.s = true;
                } else {
                    kk5Var.r = fk5Var.b;
                    kk5Var.s = false;
                }
                if (z2) {
                    bm.h3(new ya5(fk5Var, (byte) 12), 350L);
                }
                kk5Var.m0();
                kk5Var.k0(kk5Var.r, true);
                if (i3 != -1) {
                    if (!kk5Var.N) {
                        for (int i4 = 0; i4 < kk5Var.d.getChildCount(); i4++) {
                            View childAt = kk5Var.d.getChildAt(i4);
                            if (kk5Var.d.W(childAt).b() == kk5Var.F + i3) {
                                ((lfb) childAt).b(false, true);
                            }
                        }
                    }
                    kk5Var.e.g(i3);
                }
                if (kk5Var.n != -1) {
                    if (!kk5Var.N) {
                        for (int i5 = 0; i5 < kk5Var.d.getChildCount(); i5++) {
                            View childAt2 = kk5Var.d.getChildAt(i5);
                            if (kk5Var.d.W(childAt2).b() == kk5Var.F + kk5Var.n) {
                                ((lfb) childAt2).b(true, true);
                            }
                        }
                    }
                    kk5Var.e.g(kk5Var.n);
                }
                if (i != Integer.MAX_VALUE && !z2) {
                    kk5Var.h.g1(K0 + 1, i);
                }
                if (kk5Var.N) {
                    kk5Var.M.P("", false);
                    dxaVar = ((e) kk5Var).simpleActionBar;
                    dxaVar.w(true);
                }
                ngbVar.dismiss();
                return;
            case 10:
                ngbVar.dismiss();
                lgb lgbVar = ngbVar.S1;
                if (lgbVar != null) {
                    lgbVar.a();
                }
                if (ngbVar.L1 != null) {
                    Runnable runnable = (Runnable) uz6.e0(ngbVar.a).U.f(ngbVar.L1.id);
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    TLMethod_messages_installStickerSet tLMethod_messages_installStickerSet = new TLMethod_messages_installStickerSet();
                    tLMethod_messages_installStickerSet.stickerset = ngbVar.L1;
                    ConnectionsManager.getInstance(ngbVar.a).sendRequest(tLMethod_messages_installStickerSet, new mca(ngbVar, (byte) 6));
                    return;
                }
                return;
            case 11:
                if (ngbVar.H1) {
                    ngbVar.B0();
                    return;
                } else {
                    ngbVar.D0();
                    return;
                }
            case 12:
                ngbVar.dismiss();
                uz6.e0(ngbVar.a).j2(ngbVar.getContext(), ngbVar.I1, 1, ngbVar.B1, true, ngbVar.Z1);
                return;
            case 13:
                ngbVar.dismiss();
                uz6.e0(ngbVar.a).j2(ngbVar.getContext(), ngbVar.I1, 0, ngbVar.B1, true, ngbVar.Z1);
                return;
            default:
                ngb ngbVar2 = this.b;
                Context context = ngbVar2.getContext();
                int[] iArr = {0};
                FrameLayout frameLayout = new FrameLayout(context);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                String M0 = wi6.M0(2131748911, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                alertDialog$Builder.j(wi6.M0(2131747847, null), new ila((byte) 3));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                linearLayout.addView(frameLayout, o6f.t(-1, 36, 51, 24, 6, 24, 0));
                TextView textView = new TextView(context);
                TextView textView2 = new TextView(context);
                textView2.setTextSize(1, 16.0f);
                r1c.X(textView2, p0c.n5, ngbVar2.H0);
                textView2.setMaxLines(1);
                textView2.setLines(1);
                textView2.setText("t.me/addstickers/");
                textView2.setInputType(16385);
                textView2.setGravity(51);
                textView2.setSingleLine(true);
                textView2.setVisibility(4);
                textView2.setImeOptions(6);
                textView2.setPadding(0, bm.M(4.0f), 0, 0);
                frameLayout.addView(textView2, o6f.e(-2, 36, 51));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                editTextBoldCursor.setBackground(null);
                r1c.F(editTextBoldCursor, p0c.o5, p0c.p5, p0c.k7, null);
                editTextBoldCursor.setTextSize(1, 16.0f);
                r1c.X(editTextBoldCursor, p0c.d5, ngbVar2.H0);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setLines(1);
                editTextBoldCursor.setInputType(16385);
                editTextBoldCursor.setGravity(51);
                editTextBoldCursor.setSingleLine(true);
                editTextBoldCursor.setImeOptions(5);
                r1c.l(editTextBoldCursor, 30, p0c.A6, ngbVar2.H0);
                editTextBoldCursor.setCursorSize(bm.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setPadding(0, bm.M(4.0f), 0, 0);
                editTextBoldCursor.addTextChangedListener(new la8(ngbVar2, iArr, textView, editTextBoldCursor));
                frameLayout.addView(editTextBoldCursor, o6f.e(-1, 36, 51));
                editTextBoldCursor.setOnEditorActionListener(new bi4(alertDialog$Builder, (byte) 3));
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                alertDialog$Builder.g(wi6.M0(2131752564, null), new ai4(editTextBoldCursor, (byte) 5));
                textView.setText(bm.W2(wi6.M0(2131748910, null)));
                textView.setTextSize(1, 14.0f);
                textView.setPadding(bm.M(23.0f), bm.M(12.0f), bm.M(23.0f), bm.M(6.0f));
                r1c.X(textView, p0c.k5, ngbVar2.H0);
                linearLayout.addView(textView, o6f.o(-1, -2));
                deVar.setOnShowListener(new ci4(editTextBoldCursor, (byte) 3));
                deVar.show();
                editTextBoldCursor.requestFocus();
                deVar.d(-1).setOnClickListener(new rg(ngbVar2, iArr, editTextBoldCursor, textView, textView2, alertDialog$Builder, (byte) 4));
                return;
        }
    }
}
