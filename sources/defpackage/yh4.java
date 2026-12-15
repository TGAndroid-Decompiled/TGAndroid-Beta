package defpackage;

import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class yh4 implements View.OnClickListener {
    public final byte a;
    public final hi4 b;

    public yh4(hi4 hi4Var, byte b) {
        this.a = b;
        this.b = hi4Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        hi4 hi4Var = this.b;
        switch (b) {
            case 0:
                String str = hi4Var.s;
                if (str != null) {
                    bm.g(str);
                    m41.b0(hi4Var.r).i(hi6.M0(2131748639, null)).j();
                    return;
                }
                return;
            case 1:
                hi4 hi4Var2 = this.b;
                FrameLayout frameLayout = hi4Var2.a;
                if (frameLayout.getBackground() instanceof RippleDrawable) {
                    frameLayout.getBackground().setState(new int[]{16842919, 16842910});
                    hi4Var2.postDelayed(new vy3(hi4Var2, (byte) 24), 180L);
                }
                float[] fArr = hi4Var2.E;
                if (hi4Var2.y == null && hi4Var2.s != null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(hi4Var2.getContext(), null);
                    c8 c8Var = new c8(hi4Var2.getContext(), true, false);
                    c8Var.k(hi6.M0(2131751223, null), 2131232126, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var, h3f.o(-1, 48));
                    c8Var.setOnClickListener(new yh4(hi4Var2, (byte) 4));
                    c8 c8Var2 = new c8(hi4Var2.getContext(), false, false);
                    c8Var2.k(hi6.M0(2131750423, null), 2131232330, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, h3f.o(-1, 48));
                    c8Var2.setOnClickListener(new yh4(hi4Var2, (byte) 5));
                    c8 c8Var3 = new c8(hi4Var2.getContext(), false, true);
                    c8Var3.k(hi6.M0(2131751493, null), 2131232118, null);
                    int i = cyb.j7;
                    c8Var3.c(i, i);
                    c8Var3.i(0.12f, i);
                    c8Var3.setOnClickListener(new yh4(hi4Var2, (byte) 6));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var3, h3f.o(-1, 48));
                    FrameLayout overlayContainerView = hi4Var2.r.getParentLayout().getOverlayContainerView();
                    if (overlayContainerView != null) {
                        bi4.a(frameLayout, overlayContainerView, fArr);
                        float f = fArr[1];
                        n91 n91Var = new n91(hi4Var2, hi4Var2.getContext(), overlayContainerView, (byte) 6);
                        jb jbVar = new jb(n91Var, (byte) 3);
                        overlayContainerView.getViewTreeObserver().addOnPreDrawListener(jbVar);
                        overlayContainerView.addView(n91Var, h3f.c(-1.0f, -1));
                        float f2 = 0.0f;
                        n91Var.setAlpha(0.0f);
                        n91Var.animate().alpha(1.0f).setDuration(150L);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredHeight(), 0));
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        hi4Var2.y = o8Var;
                        o8Var.setOnDismissListener(new zh4(hi4Var2, n91Var, overlayContainerView, jbVar, (byte) 0));
                        hi4Var2.y.setOutsideTouchable(true);
                        hi4Var2.y.setFocusable(true);
                        hi4Var2.y.setBackgroundDrawable(new ColorDrawable(0));
                        hi4Var2.y.setAnimationStyle(2131755192);
                        hi4Var2.y.setInputMethodMode(2);
                        hi4Var2.y.setSoftInputMode(0);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new gx3(hi4Var2, (byte) 19));
                        if (bm.R1()) {
                            f += overlayContainerView.getPaddingTop();
                            f2 = 0.0f - overlayContainerView.getPaddingLeft();
                        }
                        hi4Var2.y.showAtLocation(overlayContainerView, 0, (int) (overlayContainerView.getX() + ((overlayContainerView.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - bm.M(16.0f)) + f2), (int) (overlayContainerView.getY() + f + frameLayout.getMeasuredHeight()));
                        return;
                    }
                    return;
                }
                return;
            case 2:
                String str2 = hi4Var.s;
                if (str2 != null) {
                    bm.g(str2);
                    m41.b0(hi4Var.r).i(hi6.M0(2131748639, null)).j();
                    return;
                }
                return;
            case 3:
                if (hi4Var.s != null) {
                    try {
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("text/plain");
                        intent.putExtra("android.intent.extra.TEXT", hi4Var.s);
                        hi4Var.r.startActivityForResult(Intent.createChooser(intent, hi6.M0(2131748831, null)), 500);
                        return;
                    } catch (Exception e) {
                        bg4.g(e, true);
                        return;
                    }
                }
                return;
            case 4:
                hi4 hi4Var3 = this.b;
                o8 o8Var2 = hi4Var3.y;
                if (o8Var2 != null) {
                    o8Var2.d(true);
                }
                ji4 ji4Var = hi4Var3.F.c;
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = ji4Var.d;
                if (tL_exportedChatlistInvite != null && tL_exportedChatlistInvite.url != null) {
                    EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(hi4Var3.getContext());
                    editTextBoldCursor.setBackgroundDrawable(cyb.Q(hi4Var3.getContext()));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(hi4Var3.getContext());
                    int i2 = cyb.B5;
                    de deVar = alertDialog$Builder.a;
                    deVar.J = i2;
                    deVar.S = hi6.M0(2131750723, null);
                    alertDialog$Builder.g(hi6.M0(2131752564, null), new ci4(editTextBoldCursor, (byte) 0));
                    LinearLayout linearLayout = new LinearLayout(hi4Var3.getContext());
                    linearLayout.setOrientation(1);
                    alertDialog$Builder.n(linearLayout);
                    editTextBoldCursor.setTextSize(1, 16.0f);
                    int i3 = cyb.d5;
                    ezb.X(editTextBoldCursor, i3, null);
                    editTextBoldCursor.setMaxLines(1);
                    editTextBoldCursor.setLines(1);
                    editTextBoldCursor.setInputType(16385);
                    editTextBoldCursor.setGravity(51);
                    editTextBoldCursor.setSingleLine(true);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setHint(ji4Var.c.b);
                    ezb.D(editTextBoldCursor, cyb.n5, null);
                    ezb.l(editTextBoldCursor, 30, i3, null);
                    editTextBoldCursor.setCursorSize(bm.M(20.0f));
                    editTextBoldCursor.setCursorWidth(1.5f);
                    editTextBoldCursor.setPadding(0, bm.M(4.0f), 0, 0);
                    linearLayout.addView(editTextBoldCursor, h3f.t(-1, 36, 51, 24, 6, 24, 0));
                    editTextBoldCursor.setOnEditorActionListener(new di4(alertDialog$Builder, (byte) 0));
                    editTextBoldCursor.addTextChangedListener(new gi4(editTextBoldCursor, (byte) 0));
                    if (!TextUtils.isEmpty(tL_exportedChatlistInvite.title)) {
                        editTextBoldCursor.setText(tL_exportedChatlistInvite.title);
                        editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    }
                    alertDialog$Builder.j(hi6.M0(2131745586, null), new ww2(hi4Var3, editTextBoldCursor, alertDialog$Builder, false, (byte) 11));
                    deVar.setOnShowListener(new ei4(editTextBoldCursor, (byte) 0));
                    deVar.setOnDismissListener(new fi4(editTextBoldCursor, (byte) 0));
                    deVar.show();
                    deVar.p(cyb.v0(null, i3, false));
                    editTextBoldCursor.requestFocus();
                    return;
                }
                return;
            case 5:
                o8 o8Var3 = hi4Var.y;
                if (o8Var3 != null) {
                    o8Var3.d(true);
                }
                if (hi4Var.s != null) {
                    o79 o79Var = new o79(hi4Var.getContext(), hi6.M0(2131748891, null), hi4Var.s, hi6.M0(2131746148, null), false);
                    o79Var.y0();
                    o79Var.show();
                    return;
                }
                return;
            default:
                o8 o8Var4 = hi4Var.y;
                if (o8Var4 != null) {
                    o8Var4.d(true);
                }
                TL_chatlists.TL_chatlists_deleteExportedInvite tL_chatlists_deleteExportedInvite = new TL_chatlists.TL_chatlists_deleteExportedInvite();
                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                tL_chatlists_deleteExportedInvite.chatlist = tL_inputChatlistDialogFilter;
                ji4 ji4Var2 = hi4Var.F.c;
                tL_inputChatlistDialogFilter.filter_id = ji4Var2.c.a;
                tL_chatlists_deleteExportedInvite.slug = ji4Var2.f0();
                de deVar2 = new de(3, null, hi4Var.getContext());
                deVar2.r(180L);
                ji4Var2.getConnectionsManager().sendRequest(tL_chatlists_deleteExportedInvite, new nz3(hi4Var, deVar2, (byte) 1));
                return;
        }
    }
}
