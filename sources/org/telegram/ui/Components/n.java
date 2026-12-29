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
    public final jp1 e;
    public final ChatActivityEnterView f;

    public n(ChatActivityEnterView chatActivityEnterView, Context context) {
        super(context);
        this.f = chatActivityEnterView;
        this.e = new jp1(this, (byte) 20);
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
            jff jffVar = chatActivityEnterView.T7;
            if (jffVar == null) {
                jffVar = new jff();
                chatActivityEnterView.T7 = jffVar;
            }
            jff jffVar2 = jffVar;
            float f = chatActivityEnterView.F2.b;
            long uptimeMillis = SystemClock.uptimeMillis();
            long j = jffVar2.h;
            if (j == 0) {
                min = 0.016f;
            } else {
                min = Math.min(0.05f, ((float) (uptimeMillis - j)) / 1000.0f);
            }
            jffVar2.h = uptimeMillis;
            float max = Math.max(0.0f, Math.min(1.0f, f));
            float f2 = jffVar2.g;
            float f3 = jffVar2.f;
            float f4 = ((((max - f3) * 631.6547f) - (50.265484f * f2)) * min) + f2;
            jffVar2.g = f4;
            jffVar2.f = (f4 * min) + f3;
            float height = getHeight() / 2.0f;
            float f5 = this.c;
            jffVar2.a(getWidth() / 2.0f, height, f5, Math.min(1.0f, f5), chatActivityEnterView.M0(yle.Je), canvas);
            jp1 jp1Var = this.e;
            removeCallbacks(jp1Var);
            if (chatActivityEnterView.b2) {
                postDelayed(jp1Var, 50L);
            } else {
                invalidate();
            }
        }
    }
}
