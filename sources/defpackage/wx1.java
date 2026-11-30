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
public final class wx1 extends zy1 {
    public boolean h2;
    public float i2;
    public float j2;
    public boolean k2;
    public final ChatActivityEnterView l2;

    public wx1(ChatActivityEnterView chatActivityEnterView, Context context, kqb kqbVar) {
        super(chatActivityEnterView, context, kqbVar);
        this.l2 = chatActivityEnterView;
        this.h2 = true;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ChatActivityEnterView chatActivityEnterView = this.l2;
        cv1 cv1Var = chatActivityEnterView.E3;
        View view = chatActivityEnterView.t6;
        if (view != null) {
            setWindowView(view);
        } else if (cv1Var != null && cv1Var.getParentLayout() != null && ((ActionBarLayout) cv1Var.getParentLayout()).b) {
            setWindowView(cv1Var.getParentLayout().getWindow().getDecorView());
        } else {
            setWindowView(chatActivityEnterView.D3.getWindow().getDecorView());
        }
    }

    @Override
    public final void onDraw(android.graphics.Canvas r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wx1.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z;
        super.onMeasure(i, i2);
        ChatActivityEnterView chatActivityEnterView = this.l2;
        if (chatActivityEnterView.U != chatActivityEnterView.F0.getLineCount()) {
            boolean z2 = false;
            if (chatActivityEnterView.F0.getLineCount() > 2 && chatActivityEnterView.F0.getText() != null && !TextUtils.isEmpty(chatActivityEnterView.F0.getText().toString().trim())) {
                z = true;
            } else {
                z = false;
            }
            chatActivityEnterView.d2(z);
            if (chatActivityEnterView.F0.getLineCount() > 2 && chatActivityEnterView.F0.getText() != null && !TextUtils.isEmpty(chatActivityEnterView.F0.getText().toString().trim())) {
                z2 = true;
            }
            chatActivityEnterView.k2(z2);
        }
    }

    @Override
    public final boolean onTextContextMenuItem(int i) {
        ClipData primaryClip;
        if (i == 16908322) {
            int i2 = ChatActivityEnterView.X7;
            ChatActivityEnterView chatActivityEnterView = this.l2;
            if (chatActivityEnterView.F0 != null) {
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
                            ArrayList z = el9.z(htmlText, hashMap);
                            if (!z.isEmpty()) {
                                if (cm9.d(z, hashMap)) {
                                    ce7.s1(chatActivityEnterView.R);
                                    boolean z2 = g11.a;
                                    int max = Math.max(0, chatActivityEnterView.F0.getSelectionStart());
                                    int min = Math.min(chatActivityEnterView.F0.getText().length(), chatActivityEnterView.F0.getSelectionEnd());
                                    chatActivityEnterView.r1(chatActivityEnterView.F0.getText().subSequence(0, Math.min(max, min)), chatActivityEnterView.F0.getText().subSequence(Math.max(max, min), chatActivityEnterView.F0.getText().length()), htmlText);
                                    return true;
                                }
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cm9.f(z, false));
                                yv3.m(spannableStringBuilder, chatActivityEnterView.F0.getPaint().getFontMetricsInt(), false, null, 0);
                                gm[] gmVarArr = (gm[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), gm.class);
                                if (gmVarArr != null) {
                                    for (gm gmVar : gmVarArr) {
                                        gmVar.applyFontMetrics(chatActivityEnterView.F0.getPaint().getFontMetricsInt(), vl.f());
                                    }
                                }
                                int max2 = Math.max(0, chatActivityEnterView.F0.getSelectionStart());
                                int min2 = Math.min(chatActivityEnterView.F0.getText().length(), chatActivityEnterView.F0.getSelectionEnd());
                                y39[] y39VarArr = (y39[]) chatActivityEnterView.F0.getText().getSpans(max2, min2, y39.class);
                                if (y39VarArr != null && y39VarArr.length > 0) {
                                    y39[] y39VarArr2 = (y39[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), y39.class);
                                    for (int i3 = 0; i3 < y39VarArr2.length; i3++) {
                                        spannableStringBuilder.removeSpan(y39VarArr2[i3]);
                                        spannableStringBuilder.removeSpan(y39VarArr2[i3].a);
                                    }
                                } else {
                                    z39.c(spannableStringBuilder);
                                }
                                wx1 wx1Var = chatActivityEnterView.F0;
                                wx1Var.setText(wx1Var.getText().replace(max2, min2, spannableStringBuilder));
                                chatActivityEnterView.F0.setSelection(Math.min(max2 + spannableStringBuilder.length(), chatActivityEnterView.F0.getText().length()));
                                return true;
                            }
                        }
                    }
                } catch (Exception e) {
                    yc4.g(e, true);
                }
            }
        }
        return super.onTextContextMenuItem(i);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ChatActivityEnterView chatActivityEnterView = this.l2;
        if (chatActivityEnterView.A()) {
            if (motionEvent.getAction() == 0) {
                this.i2 = motionEvent.getX();
                this.j2 = motionEvent.getY();
                this.k2 = true;
            } else if (this.k2 && motionEvent.getAction() == 2) {
                if (Math.abs(motionEvent.getX() - this.i2) > gl.e || Math.abs(motionEvent.getY() - this.j2) > gl.e) {
                    this.k2 = false;
                }
            } else if (this.k2) {
                if (chatActivityEnterView.O3 != null) {
                    nrb.l(this, 36, pqb.mg, chatActivityEnterView.K4);
                    chatActivityEnterView.O3.X0();
                }
                wx1 wx1Var = chatActivityEnterView.F0;
                if (wx1Var != null && !gl.F3(wx1Var)) {
                    chatActivityEnterView.F0.clearFocus();
                    chatActivityEnterView.F0.requestFocus();
                }
            }
            return this.k2;
        }
        if (motionEvent.getAction() == 0 && chatActivityEnterView.O3 != null) {
            nrb.l(this, 36, pqb.mg, chatActivityEnterView.K4);
            chatActivityEnterView.O3.X0();
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void setOffsetY(float f) {
        super.setOffsetY(f);
        this.l2.n2.invalidate();
    }
}
