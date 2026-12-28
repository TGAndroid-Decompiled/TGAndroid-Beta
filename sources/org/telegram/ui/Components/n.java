package org.telegram.ui.Components;

import android.content.Context;
import android.graphics.Canvas;
import android.os.SystemClock;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class n extends View {
    public float a;
    public float b;
    public float c;
    public boolean d;
    public final ep1 e;
    public final ChatActivityEnterView f;

    public n(ChatActivityEnterView chatActivityEnterView, Context context) {
        super(context);
        this.f = chatActivityEnterView;
        this.e = new ep1(this, (byte) 20);
    }

    public final void a() {
        ChatActivityEnterView chatActivityEnterView = this.f;
        float M = nm.M(186.0f) / 2.0f;
        setTranslationX(((chatActivityEnterView.F2.getX() + this.a) - M) - getLeft());
        setTranslationY(((chatActivityEnterView.F2.getY() + this.b) - M) - getTop());
        setAlpha(chatActivityEnterView.F2.getAlpha());
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ChatActivityEnterView chatActivityEnterView;
        ChatActivityEnterView.RecordCircle recordCircle;
        float min;
        if (this.d && (recordCircle = (chatActivityEnterView = this.f).F2) != null && recordCircle.getVisibility() == 0 && chatActivityEnterView.F2.isAttachedToWindow()) {
            a();
            nbf nbfVar = chatActivityEnterView.T7;
            if (nbfVar == null) {
                nbfVar = new nbf();
                chatActivityEnterView.T7 = nbfVar;
            }
            nbf nbfVar2 = nbfVar;
            float f = chatActivityEnterView.F2.b;
            long uptimeMillis = SystemClock.uptimeMillis();
            long j = nbfVar2.h;
            if (j == 0) {
                min = 0.016f;
            } else {
                min = Math.min(0.05f, ((float) (uptimeMillis - j)) / 1000.0f);
            }
            nbfVar2.h = uptimeMillis;
            float max = Math.max(0.0f, Math.min(1.0f, f));
            float f2 = nbfVar2.g;
            float f3 = nbfVar2.f;
            float f4 = ((((max - f3) * 631.6547f) - (50.265484f * f2)) * min) + f2;
            nbfVar2.g = f4;
            nbfVar2.f = (f4 * min) + f3;
            float height = getHeight() / 2.0f;
            float f5 = this.c;
            nbfVar2.a(getWidth() / 2.0f, height, f5, Math.min(1.0f, f5), chatActivityEnterView.M0(aje.Je), canvas);
            ep1 ep1Var = this.e;
            removeCallbacks(ep1Var);
            if (chatActivityEnterView.b2) {
                postDelayed(ep1Var, 50L);
            } else {
                invalidate();
            }
        }
    }
}
