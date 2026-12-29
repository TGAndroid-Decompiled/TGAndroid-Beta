package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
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
        gva gvaVar;
        byte b = this.a;
        meb mebVar = this.b;
        switch (b) {
            case 0:
                mebVar.dismiss();
                return;
            case 1:
                zz6 e0 = zz6.e0(mebVar.a);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = mebVar.L1;
                if (tL_messages_stickerSet != null && e0.E0(tL_messages_stickerSet.set.id, true)) {
                    z = false;
                } else {
                    z = true;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = mebVar.L1;
                if (tL_messages_stickerSet2 != null && (stickerSet = tL_messages_stickerSet2.set) != null && stickerSet.creator && mebVar.r1 == null) {
                    mebVar.q1.e(3, 2131232813, fj6.M0(2131744271, null));
                    mebVar.q1.e(4, 2131232131, fj6.M0(2131751187, null));
                    if (z) {
                        mebVar.r1 = mebVar.q1.e(5, 2131232123, fj6.M0(2131751521, null));
                    } else {
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, mebVar.K0, mebVar.getContext());
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
                        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 2131232072, fj6.M0(2131753710, null), false, mebVar.K0).setOnClickListener(new xdb(mebVar, (byte) 4));
                        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, fj6.M0(2131744281, null), false, mebVar.K0);
                        int i2 = yle.k7;
                        mebVar.P(i2);
                        c.c(i2, i2);
                        c.i(0.1f, i2);
                        r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, 0, fj6.M0(2131744274, null), false, mebVar.K0).setOnClickListener(new xdb(mebVar, (byte) 5));
                        c.setOnClickListener(new xdb(mebVar, (byte) 6));
                        mebVar.r1 = mebVar.q1.i(2131232123, null, fj6.M0(2131751521, null), actionBarPopupWindow$ActionBarPopupWindowLayout);
                    }
                    mebVar.q1.a(-1);
                    za7 za7Var = new za7(mebVar.a, 4, mebVar.K0, mebVar.getContext(), new ArrayList());
                    za7Var.setOnClickListener(new xdb(mebVar, (byte) 7));
                    za7Var.setTag(2131296439, 1);
                    r7 r7Var = mebVar.q1;
                    r7Var.q();
                    r7Var.b.a(za7Var, new LinearLayout.LayoutParams(-1, -2));
                    int u0 = yle.u0(yle.k7, mebVar.K0);
                    mebVar.r1.d(u0, u0);
                    mebVar.r1.setSelectorColor(yle.q1(0.1f, u0));
                    if (mebVar.r1.getRightIcon() != null) {
                        mebVar.r1.getRightIcon().setColorFilter(u0);
                    }
                }
                if (mebVar.q1.getPopupLayout() != null) {
                    mebVar.q1.getPopupLayout().requestLayout();
                }
                mebVar.q1.V(null, null);
                return;
            case 2:
                mebVar.E0();
                return;
            case 3:
                if (mebVar.R1 != null) {
                    mebVar.I0(mebVar.N1);
                    mebVar.E0();
                    mebVar.N1 = null;
                    return;
                }
                mebVar.U1.d(mebVar.M1, null, mebVar.L1, null, mebVar.b2, true, 0, 0);
                mebVar.dismiss();
                return;
            case 4:
                mebVar.q1.getPopupLayout().getSwipeBack().b(true);
                return;
            case 5:
                mebVar.q1.p();
                mebVar.dismiss();
                zz6.e0(mebVar.a).j2(mebVar.getContext(), mebVar.L1, 1, mebVar.E1, true, true);
                return;
            case 6:
                mebVar.q1.p();
                qeb.b(mebVar.L1.set, mebVar.K0, mebVar.getContext(), new zdb(mebVar, (byte) 4));
                return;
            case 7:
                mebVar.q1.p();
                mebVar.dismiss();
                nm.i3(new zdb(mebVar, (byte) 3), 200L);
                return;
            case 8:
                e eVar = mebVar.E1;
                if (eVar != null) {
                    new dv8(eVar, 11, false).show();
                    return;
                } else if (mebVar.getContext() instanceof LaunchActivity) {
                    ((LaunchActivity) mebVar.getContext()).u0(new PremiumPreviewFragment(0, null));
                    return;
                } else {
                    return;
                }
            case 9:
                zj5 zj5Var = mebVar.W1;
                ek5 ek5Var = zj5Var.c;
                xb6 xb6Var = ek5Var.h;
                boolean z2 = ek5Var.R;
                int K0 = xb6Var.K0();
                mg9 mg9Var = (mg9) ek5Var.d.N(K0);
                if (mg9Var != null) {
                    i = mg9Var.a.getTop();
                } else {
                    i = Integer.MAX_VALUE;
                }
                int i3 = ek5Var.n;
                if (zj5Var.a) {
                    ek5Var.r = null;
                    ek5Var.s = true;
                } else {
                    ek5Var.r = zj5Var.b;
                    ek5Var.s = false;
                }
                if (z2) {
                    nm.i3(new s45(zj5Var, (byte) 20), 350L);
                }
                ek5Var.u0();
                ek5Var.s0(ek5Var.r, true);
                if (i3 != -1) {
                    if (!ek5Var.Q) {
                        for (int i4 = 0; i4 < ek5Var.d.getChildCount(); i4++) {
                            View childAt = ek5Var.d.getChildAt(i4);
                            if (ek5Var.d.W(childAt).b() == ek5Var.I + i3) {
                                ((kdb) childAt).b(false, true);
                            }
                        }
                    }
                    ek5Var.e.g(i3);
                }
                if (ek5Var.n != -1) {
                    if (!ek5Var.Q) {
                        for (int i5 = 0; i5 < ek5Var.d.getChildCount(); i5++) {
                            View childAt2 = ek5Var.d.getChildAt(i5);
                            if (ek5Var.d.W(childAt2).b() == ek5Var.I + ek5Var.n) {
                                ((kdb) childAt2).b(true, true);
                            }
                        }
                    }
                    ek5Var.e.g(ek5Var.n);
                }
                if (i != Integer.MAX_VALUE && !z2) {
                    ek5Var.h.g1(K0 + 1, i);
                }
                if (ek5Var.Q) {
                    ek5Var.P.Q("", false);
                    gvaVar = ((e) ek5Var).simpleActionBar;
                    gvaVar.y(true);
                }
                mebVar.dismiss();
                return;
            case 10:
                mebVar.dismiss();
                keb kebVar = mebVar.V1;
                if (kebVar != null) {
                    kebVar.a();
                }
                if (mebVar.O1 != null) {
                    Runnable runnable = (Runnable) zz6.e0(mebVar.a).X.f(mebVar.O1.id);
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    ?? tLMethod = new TLMethod();
                    tLMethod.stickerset = mebVar.O1;
                    ConnectionsManager.getInstance(mebVar.a).sendRequest(tLMethod, new dra(mebVar, (byte) 5));
                    return;
                }
                return;
            case 11:
                if (mebVar.K1) {
                    mebVar.B0();
                    return;
                } else {
                    mebVar.D0();
                    return;
                }
            case 12:
                mebVar.dismiss();
                zz6.e0(mebVar.a).j2(mebVar.getContext(), mebVar.L1, 1, mebVar.E1, true, mebVar.c2);
                return;
            case 13:
                mebVar.dismiss();
                zz6.e0(mebVar.a).j2(mebVar.getContext(), mebVar.L1, 0, mebVar.E1, true, mebVar.c2);
                return;
            default:
                meb mebVar2 = this.b;
                Context context = mebVar2.getContext();
                int[] iArr = {0};
                FrameLayout frameLayout = new FrameLayout(context);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                String M0 = fj6.M0(2131748881, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                alertDialog$Builder.j(fj6.M0(2131747786, null), new xha((byte) 7));
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                alertDialog$Builder.n(linearLayout);
                linearLayout.addView(frameLayout, euh.t(-1, 36, 51, 24, 6, 24, 0));
                TextView textView = new TextView(context);
                TextView k = y69.k(context, 1, 16.0f);
                ane.X(k, yle.n5, mebVar2.K0);
                k.setMaxLines(1);
                k.setLines(1);
                k.setText("t.me/addstickers/");
                k.setInputType(16385);
                k.setGravity(51);
                k.setSingleLine(true);
                k.setVisibility(4);
                k.setImeOptions(6);
                k.setPadding(0, nm.M(4.0f), 0, 0);
                frameLayout.addView(k, euh.e(-2, 36, 51));
                EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                editTextBoldCursor.setBackground(null);
                ane.F(editTextBoldCursor, yle.o5, yle.p5, yle.k7, null);
                editTextBoldCursor.setTextSize(1, 16.0f);
                ane.X(editTextBoldCursor, yle.d5, mebVar2.K0);
                editTextBoldCursor.setMaxLines(1);
                editTextBoldCursor.setLines(1);
                editTextBoldCursor.setInputType(16385);
                editTextBoldCursor.setGravity(51);
                editTextBoldCursor.setSingleLine(true);
                editTextBoldCursor.setImeOptions(5);
                ane.l(editTextBoldCursor, 30, yle.A6, mebVar2.K0);
                editTextBoldCursor.setCursorSize(nm.M(20.0f));
                editTextBoldCursor.setCursorWidth(1.5f);
                editTextBoldCursor.setPadding(0, nm.M(4.0f), 0, 0);
                editTextBoldCursor.addTextChangedListener(new qa8(mebVar2, iArr, textView, editTextBoldCursor));
                frameLayout.addView(editTextBoldCursor, euh.e(-1, 36, 51));
                editTextBoldCursor.setOnEditorActionListener(new zi4(alertDialog$Builder, (byte) 3));
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                alertDialog$Builder.g(fj6.M0(2131752532, null), new yi4(editTextBoldCursor, (byte) 5));
                textView.setText(nm.X2(fj6.M0(2131748880, null)));
                textView.setTextSize(1, 14.0f);
                textView.setPadding(nm.M(23.0f), nm.M(12.0f), nm.M(23.0f), nm.M(6.0f));
                ane.X(textView, yle.k5, mebVar2.K0);
                linearLayout.addView(textView, euh.o(-1, -2));
                zeVar.setOnShowListener(new aj4(editTextBoldCursor, (byte) 3));
                zeVar.show();
                editTextBoldCursor.requestFocus();
                zeVar.d(-1).setOnClickListener(new oh(mebVar2, iArr, editTextBoldCursor, textView, k, alertDialog$Builder, (byte) 4));
                return;
        }
    }
}
