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
public final class zub extends FrameLayout {
    public final Rect a;
    public final Rect b;
    public RenderNode c;
    public final lvb d;

    public zub(lvb lvbVar, Activity activity) {
        super(activity);
        this.d = lvbVar;
        this.a = new Rect();
        this.b = new Rect();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        RecordingCanvas recordingCanvas;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 && canvas.isHardwareAccelerated() && !an.n0) {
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
            po0 po0Var = this.d.v0;
            if (po0Var != null) {
                po0Var.g(this, this.c);
            }
            canvas.drawRenderNode(this.c);
        }
    }

    @Override
    public final void invalidate() {
        ValueAnimator valueAnimator = this.d.I;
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
            int M = an.M(40.0f);
            Rect rect = this.a;
            rect.set(0, i6 - an.M(120.0f), M, i6);
            Rect rect2 = this.b;
            rect2.set(i5 - an.M(40.0f), i6 - an.M(120.0f), i5, i6);
            setSystemGestureExclusionRects(Arrays.asList(rect, rect2));
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        lvb lvbVar = this.d;
        kp8 kp8Var = lvbVar.J1;
        if (kp8Var != null) {
            mn9 mn9Var = kp8Var.e;
            mn9Var.a = 0.0f;
            mn9Var.b = 0.0f;
            mn9Var.c = kp8Var.getMeasuredWidth();
            mn9Var.d = lvbVar.J1.getMeasuredHeight();
        }
        ip8 ip8Var = lvbVar.I1;
        if (ip8Var != null) {
            v5b v5bVar = ip8Var.d;
            v5bVar.a = ip8Var.getMeasuredWidth();
            v5bVar.b = lvbVar.I1.getMeasuredHeight();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ivb ivbVar = this.d.z2;
        if (ivbVar != null) {
            ivbVar.h(motionEvent);
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }
}
