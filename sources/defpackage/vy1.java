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
public final class vy1 extends yz1 {
    public boolean k2;
    public float l2;
    public float m2;
    public boolean n2;
    public final ChatActivityEnterView o2;

    public vy1(ChatActivityEnterView chatActivityEnterView, Context context, ule uleVar) {
        super(chatActivityEnterView, context, uleVar);
        this.o2 = chatActivityEnterView;
        this.k2 = true;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ChatActivityEnterView chatActivityEnterView = this.o2;
        yv1 yv1Var = chatActivityEnterView.H3;
        View view = chatActivityEnterView.v6;
        if (view != null) {
            setWindowView(view);
        } else if (yv1Var != null && yv1Var.getParentLayout() != null && ((ActionBarLayout) yv1Var.getParentLayout()).b) {
            setWindowView(yv1Var.getParentLayout().getWindow().getDecorView());
        } else {
            setWindowView(chatActivityEnterView.G3.getWindow().getDecorView());
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vy1.onDraw(android.graphics.Canvas):void");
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
            chatActivityEnterView.j2(z);
            if (chatActivityEnterView.I0.getLineCount() > 2 && chatActivityEnterView.I0.getText() != null && !TextUtils.isEmpty(chatActivityEnterView.I0.getText().toString().trim())) {
                z2 = true;
            }
            chatActivityEnterView.q2(z2);
        }
    }

    @Override
    public final boolean onTextContextMenuItem(int i) {
        ClipData primaryClip;
        if (i == 16908322) {
            float f = ChatActivityEnterView.s9;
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
                            ArrayList z = ms9.z(htmlText, hashMap);
                            if (!z.isEmpty()) {
                                if (kt9.d(z, hashMap)) {
                                    mk7.w1(chatActivityEnterView.U);
                                    boolean z2 = z21.a;
                                    int max = Math.max(0, chatActivityEnterView.I0.getSelectionStart());
                                    int min = Math.min(chatActivityEnterView.I0.getText().length(), chatActivityEnterView.I0.getSelectionEnd());
                                    chatActivityEnterView.x1(chatActivityEnterView.I0.getText().subSequence(0, Math.min(max, min)), chatActivityEnterView.I0.getText().subSequence(Math.max(max, min), chatActivityEnterView.I0.getText().length()), htmlText);
                                    return true;
                                }
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kt9.f(z, false));
                                oz3.m(spannableStringBuilder, chatActivityEnterView.I0.getPaint().getFontMetricsInt(), false, null, 0);
                                nn[] nnVarArr = (nn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), nn.class);
                                if (nnVarArr != null) {
                                    for (nn nnVar : nnVarArr) {
                                        nnVar.applyFontMetrics(chatActivityEnterView.I0.getPaint().getFontMetricsInt(), cn.f());
                                    }
                                }
                                int max2 = Math.max(0, chatActivityEnterView.I0.getSelectionStart());
                                int min2 = Math.min(chatActivityEnterView.I0.getText().length(), chatActivityEnterView.I0.getSelectionEnd());
                                xb9[] xb9VarArr = (xb9[]) chatActivityEnterView.I0.getText().getSpans(max2, min2, xb9.class);
                                if (xb9VarArr != null && xb9VarArr.length > 0) {
                                    xb9[] xb9VarArr2 = (xb9[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), xb9.class);
                                    for (int i2 = 0; i2 < xb9VarArr2.length; i2++) {
                                        spannableStringBuilder.removeSpan(xb9VarArr2[i2]);
                                        spannableStringBuilder.removeSpan(xb9VarArr2[i2].a);
                                    }
                                } else {
                                    yb9.c(spannableStringBuilder);
                                }
                                vy1 vy1Var = chatActivityEnterView.I0;
                                vy1Var.setText(vy1Var.getText().replace(max2, min2, spannableStringBuilder));
                                chatActivityEnterView.I0.setSelection(Math.min(max2 + spannableStringBuilder.length(), chatActivityEnterView.I0.getText().length()));
                                return true;
                            }
                        }
                    }
                } catch (Exception e) {
                    ug4.g(e, true);
                }
            }
        }
        return super.onTextContextMenuItem(i);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ChatActivityEnterView chatActivityEnterView = this.o2;
        if (chatActivityEnterView.B()) {
            if (motionEvent.getAction() == 0) {
                this.l2 = motionEvent.getX();
                this.m2 = motionEvent.getY();
                this.n2 = true;
            } else if (this.n2 && motionEvent.getAction() == 2) {
                if (Math.abs(motionEvent.getX() - this.l2) > nm.e || Math.abs(motionEvent.getY() - this.m2) > nm.e) {
                    this.n2 = false;
                }
            } else if (this.n2) {
                if (chatActivityEnterView.R3 != null) {
                    ane.l(this, 36, yle.gg, chatActivityEnterView.N4);
                    chatActivityEnterView.R3.B0();
                }
                vy1 vy1Var = chatActivityEnterView.I0;
                if (vy1Var != null && !nm.J3(vy1Var)) {
                    chatActivityEnterView.I0.clearFocus();
                    chatActivityEnterView.I0.requestFocus();
                }
            }
            return this.n2;
        }
        if (motionEvent.getAction() == 0 && chatActivityEnterView.R3 != null) {
            ane.l(this, 36, yle.gg, chatActivityEnterView.N4);
            chatActivityEnterView.R3.B0();
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void setOffsetY(float f) {
        super.setOffsetY(f);
        this.o2.q2.invalidate();
    }
}
