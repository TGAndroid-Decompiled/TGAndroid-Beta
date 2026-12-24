package defpackage;

import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tlgen.TLMethod_chatlists_deleteExportedInvite;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class wh4 implements View.OnClickListener {
    public final byte a;
    public final fi4 b;

    public wh4(fi4 fi4Var, byte b) {
        this.a = b;
        this.b = fi4Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        fi4 fi4Var = this.b;
        switch (b) {
            case 0:
                String str = fi4Var.s;
                if (str != null) {
                    bm.g(str);
                    j41.b0(fi4Var.r).i(wi6.M0(2131748590, null)).j();
                    return;
                }
                return;
            case 1:
                fi4 fi4Var2 = this.b;
                FrameLayout frameLayout = fi4Var2.a;
                if (frameLayout.getBackground() instanceof RippleDrawable) {
                    frameLayout.getBackground().setState(new int[]{16842919, 16842910});
                    fi4Var2.postDelayed(new nz3(fi4Var2, (byte) 22), 180L);
                }
                float[] fArr = fi4Var2.E;
                if (fi4Var2.y == null && fi4Var2.s != null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(fi4Var2.getContext(), null);
                    c8 c8Var = new c8(fi4Var2.getContext(), true, false);
                    c8Var.k(wi6.M0(2131751220, null), 2131232130, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var, n6f.o(-1, 48));
                    c8Var.setOnClickListener(new wh4(fi4Var2, (byte) 4));
                    c8 c8Var2 = new c8(fi4Var2.getContext(), false, false);
                    c8Var2.k(wi6.M0(2131750386, null), 2131232334, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, n6f.o(-1, 48));
                    c8Var2.setOnClickListener(new wh4(fi4Var2, (byte) 5));
                    c8 c8Var3 = new c8(fi4Var2.getContext(), false, true);
                    c8Var3.k(wi6.M0(2131751490, null), 2131232122, null);
                    int i = p0c.j7;
                    c8Var3.c(i, i);
                    c8Var3.i(0.12f, i);
                    c8Var3.setOnClickListener(new wh4(fi4Var2, (byte) 6));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var3, n6f.o(-1, 48));
                    FrameLayout overlayContainerView = fi4Var2.r.getParentLayout().getOverlayContainerView();
                    if (overlayContainerView != null) {
                        zh4.a(frameLayout, overlayContainerView, fArr);
                        float f = fArr[1];
                        k91 k91Var = new k91(fi4Var2, fi4Var2.getContext(), overlayContainerView, (byte) 6);
                        jb jbVar = new jb(k91Var, (byte) 3);
                        overlayContainerView.getViewTreeObserver().addOnPreDrawListener(jbVar);
                        overlayContainerView.addView(k91Var, n6f.c(-1.0f, -1));
                        float f2 = 0.0f;
                        k91Var.setAlpha(0.0f);
                        k91Var.animate().alpha(1.0f).setDuration(150L);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(overlayContainerView.getMeasuredHeight(), 0));
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        fi4Var2.y = o8Var;
                        o8Var.setOnDismissListener(new xh4(fi4Var2, k91Var, overlayContainerView, jbVar, (byte) 0));
                        fi4Var2.y.setOutsideTouchable(true);
                        fi4Var2.y.setFocusable(true);
                        fi4Var2.y.setBackgroundDrawable(new ColorDrawable(0));
                        fi4Var2.y.setAnimationStyle(2131755192);
                        fi4Var2.y.setInputMethodMode(2);
                        fi4Var2.y.setSoftInputMode(0);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new dx3(fi4Var2, (byte) 20));
                        if (bm.S1()) {
                            f += overlayContainerView.getPaddingTop();
                            f2 = 0.0f - overlayContainerView.getPaddingLeft();
                        }
                        fi4Var2.y.showAtLocation(overlayContainerView, 0, (int) (overlayContainerView.getX() + ((overlayContainerView.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - bm.M(16.0f)) + f2), (int) (overlayContainerView.getY() + f + frameLayout.getMeasuredHeight()));
                        return;
                    }
                    return;
                }
                return;
            case 2:
                String str2 = fi4Var.s;
                if (str2 != null) {
                    bm.g(str2);
                    j41.b0(fi4Var.r).i(wi6.M0(2131748590, null)).j();
                    return;
                }
                return;
            case 3:
                if (fi4Var.s != null) {
                    try {
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("text/plain");
                        intent.putExtra("android.intent.extra.TEXT", fi4Var.s);
                        fi4Var.r.startActivityForResult(Intent.createChooser(intent, wi6.M0(2131748782, null)), 500);
                        return;
                    } catch (Exception e) {
                        zf4.g(e, true);
                        return;
                    }
                }
                return;
            case 4:
                fi4 fi4Var3 = this.b;
                o8 o8Var2 = fi4Var3.y;
                if (o8Var2 != null) {
                    o8Var2.d(true);
                }
                hi4 hi4Var = fi4Var3.F.c;
                TL_chatlists.TL_exportedChatlistInvite tL_exportedChatlistInvite = hi4Var.d;
                if (tL_exportedChatlistInvite != null && tL_exportedChatlistInvite.url != null) {
                    EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(fi4Var3.getContext());
                    editTextBoldCursor.setBackgroundDrawable(p0c.R(fi4Var3.getContext()));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fi4Var3.getContext());
                    int i2 = p0c.B5;
                    de deVar = alertDialog$Builder.a;
                    deVar.J = i2;
                    deVar.S = wi6.M0(2131750720, null);
                    alertDialog$Builder.g(wi6.M0(2131752564, null), new ai4(editTextBoldCursor, (byte) 0));
                    LinearLayout linearLayout = new LinearLayout(fi4Var3.getContext());
                    linearLayout.setOrientation(1);
                    alertDialog$Builder.n(linearLayout);
                    editTextBoldCursor.setTextSize(1, 16.0f);
                    int i3 = p0c.d5;
                    r1c.X(editTextBoldCursor, i3, null);
                    editTextBoldCursor.setMaxLines(1);
                    editTextBoldCursor.setLines(1);
                    editTextBoldCursor.setInputType(16385);
                    editTextBoldCursor.setGravity(51);
                    editTextBoldCursor.setSingleLine(true);
                    editTextBoldCursor.setImeOptions(6);
                    editTextBoldCursor.setHint(hi4Var.c.b);
                    r1c.D(editTextBoldCursor, p0c.n5, null);
                    r1c.l(editTextBoldCursor, 30, i3, null);
                    editTextBoldCursor.setCursorSize(bm.M(20.0f));
                    editTextBoldCursor.setCursorWidth(1.5f);
                    editTextBoldCursor.setPadding(0, bm.M(4.0f), 0, 0);
                    linearLayout.addView(editTextBoldCursor, n6f.t(-1, 36, 51, 24, 6, 24, 0));
                    editTextBoldCursor.setOnEditorActionListener(new bi4(alertDialog$Builder, (byte) 0));
                    editTextBoldCursor.addTextChangedListener(new ei4(editTextBoldCursor, (byte) 0));
                    if (!TextUtils.isEmpty(tL_exportedChatlistInvite.title)) {
                        editTextBoldCursor.setText(tL_exportedChatlistInvite.title);
                        editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    }
                    alertDialog$Builder.j(wi6.M0(2131745536, null), new tw2(fi4Var3, editTextBoldCursor, alertDialog$Builder, false, (byte) 11));
                    deVar.setOnShowListener(new ci4(editTextBoldCursor, (byte) 0));
                    deVar.setOnDismissListener(new di4(editTextBoldCursor, (byte) 0));
                    deVar.show();
                    deVar.p(p0c.v0(null, i3, false));
                    editTextBoldCursor.requestFocus();
                    return;
                }
                return;
            case 5:
                o8 o8Var3 = fi4Var.y;
                if (o8Var3 != null) {
                    o8Var3.d(true);
                }
                if (fi4Var.s != null) {
                    m99 m99Var = new m99(fi4Var.getContext(), wi6.M0(2131748842, null), fi4Var.s, wi6.M0(2131746098, null), false);
                    m99Var.z0();
                    m99Var.show();
                    return;
                }
                return;
            default:
                o8 o8Var4 = fi4Var.y;
                if (o8Var4 != null) {
                    o8Var4.d(true);
                }
                TLMethod_chatlists_deleteExportedInvite tLMethod_chatlists_deleteExportedInvite = new TLMethod_chatlists_deleteExportedInvite();
                TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
                tLMethod_chatlists_deleteExportedInvite.chatlist = tL_inputChatlistDialogFilter;
                hi4 hi4Var2 = fi4Var.F.c;
                tL_inputChatlistDialogFilter.filter_id = hi4Var2.c.a;
                tLMethod_chatlists_deleteExportedInvite.slug = hi4Var2.e0();
                de deVar2 = new de(3, null, fi4Var.getContext());
                deVar2.r(180L);
                hi4Var2.getConnectionsManager().sendRequest(tLMethod_chatlists_deleteExportedInvite, new oz3(fi4Var, deVar2, (byte) 2));
                return;
        }
    }
}
