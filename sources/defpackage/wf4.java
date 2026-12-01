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
public final class wf4 implements View.OnClickListener {
    public final byte a;
    public final fg4 b;

    public wf4(fg4 fg4Var, byte b) {
        this.a = b;
        this.b = fg4Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        fg4 fg4Var = this.b;
        switch (b) {
            case 0:
                String str = fg4Var.s;
                if (str != null) {
                    gl.g(str);
                    p31.b0(fg4Var.r).i(ue6.M0(2131748667, null)).j();
                    return;
                }
                return;
            case 1:
                fg4 fg4Var2 = this.b;
                FrameLayout frameLayout = fg4Var2.a;
                if (frameLayout.getBackground() instanceof RippleDrawable) {
                    frameLayout.getBackground().setState(new int[]{16842919, 16842910});
                    fg4Var2.postDelayed(new zw3(fg4Var2, (byte) 24), 180L);
                }
                float[] fArr = fg4Var2.E;
                if (fg4Var2.y == null && fg4Var2.s != null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(fg4Var2.getContext(), null);
                    a8 a8Var = new a8(fg4Var2.getContext(), true, false);
                    a8Var.j(ue6.M0(2131751221, null), 2131232124, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var, vxe.o(-1, 48));
                    a8Var.setOnClickListener(new wf4(fg4Var2, (byte) 4));
                    a8 a8Var2 = new a8(fg4Var2.getContext(), false, false);
                    a8Var2.j(ue6.M0(2131750425, null), 2131232328, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var2, vxe.o(-1, 48));
                    a8Var2.setOnClickListener(new wf4(fg4Var2, (byte) 5));
                    a8 a8Var3 = new a8(fg4Var2.getContext(), false, true);
                    a8Var3.j(ue6.M0(2131751491, null), 2131232116, null);
                    int i = etb.p7;
                    a8Var3.c(i, i);
                    a8Var3.h(0.12f, i);
                    a8Var3.setOnClickListener(new wf4(fg4Var2, (byte) 6));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var3, vxe.o(-1, 48));
                    FrameLayout overlayContainerView = fg4Var2.r.getParentLayout().getOverlayContainerView();
                    if (overlayContainerView != null) {
                        zf4.a(frameLayout, overlayContainerView, fArr);
                        float f = fArr[1];
                        m81 m81Var = new m81(fg4Var2, fg4Var2.getContext(), overlayContainerView, (byte) 7);
                        fb fbVar = new fb(m81Var, (byte) 3);
                        overlayContainerView.getViewTreeObserver().addOnPreDrawListener(fbVar);
                        overlayContainerView.addView(m81Var, vxe.c(-1.0f, -1));
                        float f2 = 0.0f;
                        m81Var.setAlpha(0.0f);
                        m81Var.animate().alpha(1.0f).setDuration(150L);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredHeight(), 0));
                        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        fg4Var2.y = m8Var;
                        m8Var.setOnDismissListener(new xf4(fg4Var2, m81Var, overlayContainerView, fbVar, (byte) 0));
                        fg4Var2.y.setOutsideTouchable(true);
                        fg4Var2.y.setFocusable(true);
                        fg4Var2.y.setBackgroundDrawable(new ColorDrawable(0));
                        fg4Var2.y.setAnimationStyle(2131755192);
                        fg4Var2.y.setInputMethodMode(2);
                        fg4Var2.y.setSoftInputMode(0);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new ov3(fg4Var2, (byte) 19));
                        if (gl.P1()) {
                            f += overlayContainerView.getPaddingTop();
                            f2 = 0.0f - overlayContainerView.getPaddingLeft();
                        }
                        fg4Var2.y.showAtLocation(overlayContainerView, 0, (int) (overlayContainerView.getX() + ((overlayContainerView.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - gl.M(16.0f)) + f2), (int) (overlayContainerView.getY() + f + frameLayout.getMeasuredHeight()));
                        return;
                    }
                    return;
                }
                return;
            case 2:
                String str2 = fg4Var.s;
                if (str2 != null) {
                    gl.g(str2);
                    p31.b0(fg4Var.r).i(ue6.M0(2131748667, null)).j();
                    return;
                }
                return;
            case 3:
                if (fg4Var.s != null) {
                    try {
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("text/plain");
                        intent.putExtra("android.intent.extra.TEXT", fg4Var.s);
                        fg4Var.r.startActivityForResult(Intent.createChooser(intent, ue6.M0(2131748856, null)), 500);
                        return;
                    } catch (Exception e) {
                        zd4.g(e, true);
                        return;
                    }
                }
                return;
            case 4:
                fg4 fg4Var3 = this.b;
                m8 m8Var2 = fg4Var3.y;
                if (m8Var2 != null) {
                    m8Var2.d(true);
                }
                hg4 hg4Var = fg4Var3.F.c;
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = hg4Var.d;
                if (tL_exportedChatlistInvite != null && tL_exportedChatlistInvite.url != null) {
                    EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(fg4Var3.getContext());
                    editTextBoldCursor.setBackgroundDrawable(etb.T(fg4Var3.getContext()));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fg4Var3.getContext());
                    int i2 = etb.H5;
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.J = i2;
                    hdVar.S = ue6.M0(2131750721, null);
                    alertDialog$Builder.g(ue6.M0(2131752562, null), new ag4(editTextBoldCursor, (byte) 0));
                    LinearLayout linearLayout = new LinearLayout(fg4Var3.getContext());
                    linearLayout.setOrientation(1);
                    alertDialog$Builder.n(linearLayout);
                    editTextBoldCursor.setTextSize(1, 16.0f);
                    int i3 = etb.j5;
                    cub.X(editTextBoldCursor, i3, null);
                    editTextBoldCursor.setMaxLines(1);
                    editTextBoldCursor.setLines(1);
                    editTextBoldCursor.setInputType(16385);
                    editTextBoldCursor.setGravity(51);
                    editTextBoldCursor.setSingleLine(true);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setHint(hg4Var.c.b);
                    cub.D(editTextBoldCursor, etb.t5, null);
                    cub.l(editTextBoldCursor, 30, i3, null);
                    editTextBoldCursor.setCursorSize(gl.M(20.0f));
                    editTextBoldCursor.setCursorWidth(1.5f);
                    editTextBoldCursor.setPadding(0, gl.M(4.0f), 0, 0);
                    linearLayout.addView(editTextBoldCursor, vxe.t(-1, 36, 51, 24, 6, 24, 0));
                    editTextBoldCursor.setOnEditorActionListener(new bg4(alertDialog$Builder, (byte) 0));
                    editTextBoldCursor.addTextChangedListener(new eg4(editTextBoldCursor, (byte) 0));
                    if (!TextUtils.isEmpty(tL_exportedChatlistInvite.title)) {
                        editTextBoldCursor.setText(tL_exportedChatlistInvite.title);
                        editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    }
                    alertDialog$Builder.j(ue6.M0(2131745664, null), new iv2(fg4Var3, editTextBoldCursor, alertDialog$Builder, false, (byte) 11));
                    hdVar.setOnShowListener(new cg4(editTextBoldCursor, (byte) 0));
                    hdVar.setOnDismissListener(new dg4(editTextBoldCursor, (byte) 0));
                    hdVar.show();
                    hdVar.o(etb.w0(null, i3, false));
                    editTextBoldCursor.requestFocus();
                    return;
                }
                return;
            case 5:
                m8 m8Var3 = fg4Var.y;
                if (m8Var3 != null) {
                    m8Var3.d(true);
                }
                if (fg4Var.s != null) {
                    d39 d39Var = new d39(fg4Var.getContext(), ue6.M0(2131748916, null), fg4Var.s, ue6.M0(2131746223, null), false);
                    d39Var.y0();
                    d39Var.show();
                    return;
                }
                return;
            default:
                m8 m8Var4 = fg4Var.y;
                if (m8Var4 != null) {
                    m8Var4.d(true);
                }
                TL_chatlists.TL_chatlists_deleteExportedInvite tL_chatlists_deleteExportedInvite = new TL_chatlists.TL_chatlists_deleteExportedInvite();
                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                tL_chatlists_deleteExportedInvite.chatlist = tL_inputChatlistDialogFilter;
                hg4 hg4Var2 = fg4Var.F.c;
                tL_inputChatlistDialogFilter.filter_id = hg4Var2.c.a;
                tL_chatlists_deleteExportedInvite.slug = hg4Var2.e0();
                hd hdVar2 = new hd(3, null, fg4Var.getContext());
                hdVar2.q(180L);
                hg4Var2.getConnectionsManager().sendRequest(tL_chatlists_deleteExportedInvite, new vx3(fg4Var, hdVar2, (byte) 1));
                return;
        }
    }
}
