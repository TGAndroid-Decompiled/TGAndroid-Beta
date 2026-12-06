package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RenderNode;
import android.os.Build;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import java.util.Arrays;
public final class xib extends FrameLayout {
    public final Rect a;
    public final Rect b;
    public RenderNode c;
    public final kjb d;

    public xib(kjb kjbVar, Activity activity) {
        super(activity);
        this.d = kjbVar;
        this.a = new Rect();
        this.b = new Rect();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        RecordingCanvas recordingCanvas;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 && canvas.isHardwareAccelerated() && !ul.n0) {
            RenderNode renderNode = this.c;
            if (renderNode == null) {
                renderNode = new RenderNode("StoryRecorder.PreviewView");
                this.c = renderNode;
            }
            renderNode.setPosition(0, 0, getWidth(), getHeight());
            recordingCanvas = this.c.beginRecording();
            z = true;
        } else {
            z = false;
            recordingCanvas = canvas;
        }
        super.dispatchDraw(recordingCanvas);
        if (z && i >= 31) {
            this.c.endRecording();
            wm0 wm0Var = this.d.s0;
            if (wm0Var != null) {
                wm0Var.g(this, this.c);
            }
            canvas.drawRenderNode(this.c);
        }
    }

    @Override
    public final void invalidate() {
        ValueAnimator valueAnimator = this.d.F;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            return;
        }
        super.invalidate();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (Build.VERSION.SDK_INT >= 29) {
            int i5 = i3 - i;
            int i6 = i4 - i2;
            int M = ul.M(40.0f);
            Rect rect = this.a;
            rect.set(0, i6 - ul.M(120.0f), M, i6);
            Rect rect2 = this.b;
            rect2.set(i5 - ul.M(40.0f), i6 - ul.M(120.0f), i5, i6);
            setSystemGestureExclusionRects(Arrays.asList(rect, rect2));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        kjb kjbVar = this.d;
        jf8 jf8Var = kjbVar.G1;
        if (jf8Var != null) {
            zc9 zc9Var = jf8Var.e;
            zc9Var.a = 0.0f;
            zc9Var.b = 0.0f;
            zc9Var.c = jf8Var.getMeasuredWidth();
            zc9Var.d = kjbVar.G1.getMeasuredHeight();
        }
        hf8 hf8Var = kjbVar.F1;
        if (hf8Var != null) {
            fua fuaVar = hf8Var.d;
            fuaVar.a = hf8Var.getMeasuredWidth();
            fuaVar.b = kjbVar.F1.getMeasuredHeight();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        gjb gjbVar = this.d.w2;
        if (gjbVar != null) {
            gjbVar.h(motionEvent);
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }
}
