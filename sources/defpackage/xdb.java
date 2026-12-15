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
public final class xdb implements View.OnClickListener {
    public final byte a;
    public final meb b;

    public xdb(meb mebVar, byte b) {
        this.a = b;
        this.b = mebVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        TLRPC.StickerSet stickerSet;
        int i;
        yua yuaVar;
        byte b = this.a;
        meb mebVar = this.b;
        switch (b) {
            case 0:
                mebVar.dismiss();
                return;
            case 1:
                my6 d0 = my6.d0(mebVar.a);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = mebVar.I1;
                if (tL_messages_stickerSet != null && d0.D0(tL_messages_stickerSet.set.id, true)) {
                    z = false;
                } else {
                    z = true;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = mebVar.I1;
                if (tL_messages_stickerSet2 != null && (stickerSet = tL_messages_stickerSet2.set) != null && stickerSet.creator && mebVar.o1 == null) {
                    mebVar.n1.e(3, 2131232808, fi6.M0(2131744411, null));
                    mebVar.n1.e(4, 2131232126, fi6.M0(2131751223, null));
                    if (z) {
                        mebVar.o1 = mebVar.n1.e(5, 2131232118, fi6.M0(2131751557, null));
                    } else {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, mebVar.H0, mebVar.getContext());
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
                        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232067, fi6.M0(2131753742, null), false, mebVar.H0).setOnClickListener(new xdb(mebVar, (byte) 4));
                        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, fi6.M0(2131744421, null), false, mebVar.H0);
                        int i2 = vxb.k7;
                        mebVar.Q(i2);
                        c.c(i2, i2);
                        c.i(0.1f, i2);
                        t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, fi6.M0(2131744414, null), false, mebVar.H0).setOnClickListener(new xdb(mebVar, (byte) 5));
                        c.setOnClickListener(new xdb(mebVar, (byte) 6));
                        mebVar.o1 = mebVar.n1.i(2131232118, null, fi6.M0(2131751557, null), actionBarPopupWindow$ActionBarPopupWindowLayout);
                    }
                    mebVar.n1.a(-1);
                    s97 s97Var = new s97(mebVar.a, 4, mebVar.H0, mebVar.getContext(), new ArrayList());
                    s97Var.setOnClickListener(new xdb(mebVar, (byte) 7));
                    s97Var.setTag(2131296439, 1);
                    t7 t7Var = mebVar.n1;
                    t7Var.q();
                    t7Var.b.a(s97Var, new LinearLayout.LayoutParams(-1, -2));
                    int u0 = vxb.u0(vxb.k7, mebVar.H0);
                    mebVar.o1.d(u0, u0);
                    mebVar.o1.setSelectorColor(vxb.p1(0.1f, u0));
                    if (mebVar.o1.getRightIcon() != null) {
                        mebVar.o1.getRightIcon().setColorFilter(u0);
                    }
                }
                if (mebVar.n1.getPopupLayout() != null) {
                    mebVar.n1.getPopupLayout().requestLayout();
                }
                mebVar.n1.U(null, null);
                return;
            case 2:
                mebVar.D0();
                return;
            case 3:
                if (mebVar.O1 != null) {
                    mebVar.H0(mebVar.K1);
                    mebVar.D0();
                    mebVar.K1 = null;
                    return;
                }
                mebVar.R1.e(mebVar.J1, null, mebVar.I1, null, mebVar.Y1, true, 0, 0);
                mebVar.dismiss();
                return;
            case 4:
                mebVar.n1.getPopupLayout().getSwipeBack().b(true);
                return;
            case 5:
                mebVar.n1.p();
                mebVar.dismiss();
                my6.d0(mebVar.a).i2(mebVar.getContext(), mebVar.I1, 1, mebVar.B1, true, true);
                return;
            case 6:
                mebVar.n1.p();
                reb.b(mebVar.I1.set, mebVar.H0, mebVar.getContext(), new zdb(mebVar, (byte) 4));
                return;
            case 7:
                mebVar.n1.p();
                mebVar.dismiss();
                bm.g3(new zdb(mebVar, (byte) 3), 200L);
                return;
            case 8:
                e eVar = mebVar.B1;
                if (eVar != null) {
                    new ot8(eVar, 11, false).show();
                    return;
                } else if (mebVar.getContext() instanceof LaunchActivity) {
                    ((LaunchActivity) mebVar.getContext()).t0(new PremiumPreviewFragment(0, null));
                    return;
                } else {
                    return;
                }
            case 9:
                oj5 oj5Var = mebVar.T1;
                uj5 uj5Var = oj5Var.c;
                lb6 lb6Var = uj5Var.h;
                boolean z2 = uj5Var.O;
                int K0 = lb6Var.K0();
                kf9 kf9Var = (kf9) uj5Var.d.M(K0);
                if (kf9Var != null) {
                    i = kf9Var.a.getTop();
                } else {
                    i = Integer.MAX_VALUE;
                }
                int i3 = uj5Var.n;
                if (oj5Var.a) {
                    uj5Var.r = null;
                    uj5Var.s = true;
                } else {
                    uj5Var.r = oj5Var.b;
                    uj5Var.s = false;
                }
                if (z2) {
                    bm.g3(new ub5(oj5Var, (byte) 11), 350L);
                }
                uj5Var.n0();
                uj5Var.l0(uj5Var.r, true);
                if (i3 != -1) {
                    if (!uj5Var.N) {
                        for (int i4 = 0; i4 < uj5Var.d.getChildCount(); i4++) {
                            View childAt = uj5Var.d.getChildAt(i4);
                            if (uj5Var.d.V(childAt).b() == uj5Var.F + i3) {
                                ((kdb) childAt).b(false, true);
                            }
                        }
                    }
                    uj5Var.e.g(i3);
                }
                if (uj5Var.n != -1) {
                    if (!uj5Var.N) {
                        for (int i5 = 0; i5 < uj5Var.d.getChildCount(); i5++) {
                            View childAt2 = uj5Var.d.getChildAt(i5);
                            if (uj5Var.d.V(childAt2).b() == uj5Var.F + uj5Var.n) {
                                ((kdb) childAt2).b(true, true);
                            }
                        }
                    }
                    uj5Var.e.g(uj5Var.n);
                }
                if (i != Integer.MAX_VALUE && !z2) {
                    uj5Var.h.g1(K0 + 1, i);
                }
                if (uj5Var.N) {
                    uj5Var.M.P("", false);
                    yuaVar = ((e) uj5Var).simpleActionBar;
                    yuaVar.x(true);
                }
                mebVar.dismiss();
                return;
            case 10:
                mebVar.dismiss();
                keb kebVar = mebVar.S1;
                if (kebVar != null) {
                    kebVar.a();
                }
                if (mebVar.L1 != null) {
                    Runnable runnable = (Runnable) my6.d0(mebVar.a).U.f(mebVar.L1.id);
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    TLRPC.TL_messages_installStickerSet tL_messages_installStickerSet = new TLRPC.TL_messages_installStickerSet();
                    tL_messages_installStickerSet.stickerset = mebVar.L1;
                    ConnectionsManager.getInstance(mebVar.a).sendRequest(tL_messages_installStickerSet, new rv9(mebVar, (byte) 8));
                    return;
                }
                return;
            case 11:
                if (mebVar.H1) {
                    mebVar.A0();
                    return;
                } else {
                    mebVar.C0();
                    return;
                }
            case 12:
                mebVar.dismiss();
                my6.d0(mebVar.a).i2(mebVar.getContext(), mebVar.I1, 1, mebVar.B1, true, mebVar.Z1);
                return;
            case 13:
                mebVar.dismiss();
                my6.d0(mebVar.a).i2(mebVar.getContext(), mebVar.I1, 0, mebVar.B1, true, mebVar.Z1);
                return;
            default:
                meb mebVar2 = this.b;
                Context context = mebVar2.getContext();
                int[] iArr = {0};
                FrameLayout frameLayout = new FrameLayout(context);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                String M0 = fi6.M0(2131748960, null);
                de deVar = alertDialog$Builder.a;
                deVar.S = M0;
                alertDialog$Builder.j(fi6.M0(2131747896, null), new gja((byte) 3));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                linearLayout.addView(frameLayout, x2f.t(-1, 36, 51, 24, 6, 24, 0));
                TextView textView = new TextView(context);
                TextView textView2 = new TextView(context);
                textView2.setTextSize(1, 16.0f);
                xyb.X(textView2, vxb.n5, mebVar2.H0);
                textView2.setMaxLines(1);
                textView2.setLines(1);
                textView2.setText("t.me/addstickers/");
                textView2.setInputType(16385);
                textView2.setGravity(51);
                textView2.setSingleLine(true);
                textView2.setVisibility(4);
                textView2.setImeOptions(6);
                textView2.setPadding(0, bm.M(4.0f), 0, 0);
                frameLayout.addView(textView2, x2f.e(-2, 36, 51));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                editTextBoldCursor.setBackground(null);
                xyb.F(editTextBoldCursor, vxb.o5, vxb.p5, vxb.k7, null);
                editTextBoldCursor.setTextSize(1, 16.0f);
                xyb.X(editTextBoldCursor, vxb.d5, mebVar2.H0);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setLines(1);
                editTextBoldCursor.setInputType(16385);
                editTextBoldCursor.setGravity(51);
                editTextBoldCursor.setSingleLine(true);
                editTextBoldCursor.setImeOptions(5);
                xyb.l(editTextBoldCursor, 30, vxb.A6, mebVar2.H0);
                editTextBoldCursor.setCursorSize(bm.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setPadding(0, bm.M(4.0f), 0, 0);
                editTextBoldCursor.addTextChangedListener(new p88(mebVar2, iArr, textView, editTextBoldCursor));
                frameLayout.addView(editTextBoldCursor, x2f.e(-1, 36, 51));
                editTextBoldCursor.setOnEditorActionListener(new bi4(alertDialog$Builder, (byte) 3));
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                alertDialog$Builder.g(fi6.M0(2131752564, null), new ai4(editTextBoldCursor, (byte) 5));
                textView.setText(bm.V2(fi6.M0(2131748959, null)));
                textView.setTextSize(1, 14.0f);
                textView.setPadding(bm.M(23.0f), bm.M(12.0f), bm.M(23.0f), bm.M(6.0f));
                xyb.X(textView, vxb.k5, mebVar2.H0);
                linearLayout.addView(textView, x2f.o(-1, -2));
                deVar.setOnShowListener(new ci4(editTextBoldCursor, (byte) 3));
                deVar.show();
                editTextBoldCursor.requestFocus();
                deVar.d(-1).setOnClickListener(new rg(mebVar2, iArr, editTextBoldCursor, textView, textView2, alertDialog$Builder, (byte) 4));
                return;
        }
    }
}
