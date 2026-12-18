package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class yz1 extends b12 {
    public boolean k2;
    public float l2;
    public float m2;
    public boolean n2;
    public final ChatActivityEnterView o2;

    public yz1(ChatActivityEnterView chatActivityEnterView, Context context, f6c f6cVar) {
        super(chatActivityEnterView, context, f6cVar);
        this.o2 = chatActivityEnterView;
        this.k2 = true;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ChatActivityEnterView chatActivityEnterView = this.o2;
        zw1 zw1Var = chatActivityEnterView.H3;
        View view = chatActivityEnterView.v6;
        if (view != null) {
            setWindowView(view);
        } else if (zw1Var != null && zw1Var.getParentLayout() != null && ((ActionBarLayout) zw1Var.getParentLayout()).b) {
            setWindowView(zw1Var.getParentLayout().getWindow().getDecorView());
        } else {
            setWindowView(chatActivityEnterView.G3.getWindow().getDecorView());
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yz1.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        super.onMeasure(i, i2);
        ChatActivityEnterView chatActivityEnterView = this.o2;
        if (chatActivityEnterView.a0 != chatActivityEnterView.I0.getLineCount()) {
            boolean z2 = false;
            if (chatActivityEnterView.I0.getLineCount() > 2 && chatActivityEnterView.I0.getText() != null && !TextUtils.isEmpty(chatActivityEnterView.I0.getText().toString().trim())) {
                z = true;
            } else {
                z = false;
            }
            chatActivityEnterView.f2(z);
            if (chatActivityEnterView.I0.getLineCount() > 2 && chatActivityEnterView.I0.getText() != null && !TextUtils.isEmpty(chatActivityEnterView.I0.getText().toString().trim())) {
                z2 = true;
            }
            chatActivityEnterView.m2(z2);
        }
    }

    @Override
    public final boolean onTextContextMenuItem(int i) {
        ClipData primaryClip;
        if (i == 16908322) {
            float f = ChatActivityEnterView.j9;
            ChatActivityEnterView chatActivityEnterView = this.o2;
            if (chatActivityEnterView.I0 != null) {
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) chatActivityEnterView.getContext().getSystemService("clipboard");
                    if (clipboardManager == null) {
                        primaryClip = null;
                    } else {
                        primaryClip = clipboardManager.getPrimaryClip();
                    }
                    if (primaryClip != null && primaryClip.getItemCount() >= 1 && primaryClip.getDescription() != null && primaryClip.getDescription().hasMimeType("text/html")) {
                        String htmlText = primaryClip.getItemAt(0).getHtmlText();
                        if (!TextUtils.isEmpty(htmlText)) {
                            HashMap hashMap = new HashMap();
                            ArrayList z = ry9.z(htmlText, hashMap);
                            if (!z.isEmpty()) {
                                if (pz9.d(z, hashMap)) {
                                    ep7.s1(chatActivityEnterView.U);
                                    boolean z2 = g31.a;
                                    int max = Math.max(0, chatActivityEnterView.I0.getSelectionStart());
                                    int min = Math.min(chatActivityEnterView.I0.getText().length(), chatActivityEnterView.I0.getSelectionEnd());
                                    chatActivityEnterView.t1(chatActivityEnterView.I0.getText().subSequence(0, Math.min(max, min)), chatActivityEnterView.I0.getText().subSequence(Math.max(max, min), chatActivityEnterView.I0.getText().length()), htmlText);
                                    return true;
                                }
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pz9.f(z, false));
                                m14.m(spannableStringBuilder, chatActivityEnterView.I0.getPaint().getFontMetricsInt(), false, null, 0);
                                cn[] cnVarArr = (cn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), cn.class);
                                if (cnVarArr != null) {
                                    for (cn cnVar : cnVarArr) {
                                        cnVar.applyFontMetrics(chatActivityEnterView.I0.getPaint().getFontMetricsInt(), rm.f());
                                    }
                                }
                                int max2 = Math.max(0, chatActivityEnterView.I0.getSelectionStart());
                                int min2 = Math.min(chatActivityEnterView.I0.getText().length(), chatActivityEnterView.I0.getSelectionEnd());
                                qh9[] qh9VarArr = (qh9[]) chatActivityEnterView.I0.getText().getSpans(max2, min2, qh9.class);
                                if (qh9VarArr != null && qh9VarArr.length > 0) {
                                    qh9[] qh9VarArr2 = (qh9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), qh9.class);
                                    for (int i2 = 0; i2 < qh9VarArr2.length; i2++) {
                                        spannableStringBuilder.removeSpan(qh9VarArr2[i2]);
                                        spannableStringBuilder.removeSpan(qh9VarArr2[i2].a);
                                    }
                                } else {
                                    rh9.c(spannableStringBuilder);
                                }
                                yz1 yz1Var = chatActivityEnterView.I0;
                                yz1Var.setText(yz1Var.getText().replace(max2, min2, spannableStringBuilder));
                                chatActivityEnterView.I0.setSelection(Math.min(max2 + spannableStringBuilder.length(), chatActivityEnterView.I0.getText().length()));
                                return true;
                            }
                        }
                    }
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            }
        }
        return super.onTextContextMenuItem(i);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ChatActivityEnterView chatActivityEnterView = this.o2;
        if (chatActivityEnterView.A()) {
            if (motionEvent.getAction() == 0) {
                this.l2 = motionEvent.getX();
                this.m2 = motionEvent.getY();
                this.n2 = true;
            } else if (this.n2 && motionEvent.getAction() == 2) {
                if (Math.abs(motionEvent.getX() - this.l2) > cm.e || Math.abs(motionEvent.getY() - this.m2) > cm.e) {
                    this.n2 = false;
                }
            } else if (this.n2) {
                if (chatActivityEnterView.R3 != null) {
                    m7c.l(this, 36, j6c.gg, chatActivityEnterView.N4);
                    chatActivityEnterView.R3.J0();
                }
                yz1 yz1Var = chatActivityEnterView.I0;
                if (yz1Var != null && !cm.H3(yz1Var)) {
                    chatActivityEnterView.I0.clearFocus();
                    chatActivityEnterView.I0.requestFocus();
                }
            }
            return this.n2;
        }
        if (motionEvent.getAction() == 0 && chatActivityEnterView.R3 != null) {
            m7c.l(this, 36, j6c.gg, chatActivityEnterView.N4);
            chatActivityEnterView.R3.J0();
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void setOffsetY(float f) {
        super.setOffsetY(f);
        this.o2.q2.invalidate();
    }
}
