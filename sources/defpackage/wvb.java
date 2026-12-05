package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Bundle;
import android.text.TextPaint;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.ui.ThemeActivity;
public final class wvb extends FrameLayout implements evb {
    public final n5a a;
    public final byte b;
    public final TextPaint c;
    public int d;
    public final ThemeActivity e;

    public wvb(ThemeActivity themeActivity, Context context) {
        super(context);
        this.e = themeActivity;
        this.b = (byte) 17;
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setTextSize(pl.M(16.0f));
        n5a n5aVar = new n5a(context);
        this.a = n5aVar;
        n5aVar.setReportChanges(true);
        n5aVar.setSeparatorsCount(18);
        n5aVar.setDelegate(new ct8(this, (byte) 20));
        n5aVar.setImportantForAccessibility(2);
        addView(n5aVar, j0f.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.Mj));
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int w0 = lvb.w0(null, lvb.I6, false);
        TextPaint textPaint = this.c;
        textPaint.setColor(w0);
        canvas.drawText(String.valueOf(tla.T0), getMeasuredWidth() - pl.M(39.0f), pl.M(28.0f), textPaint);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.a.getSeekBarAccessibilityDelegate().e(this, accessibilityNodeInfo);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
        this.a.setProgress(tla.T0 / this.b);
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        if (!super.performAccessibilityAction(i, bundle) && !this.a.getSeekBarAccessibilityDelegate().g(this, i, bundle)) {
            return false;
        }
        return true;
    }

    @Override
    public final void updateColors() {
        n5a n5aVar = this.a;
        if (n5aVar == null) {
            return;
        }
        try {
            int w0 = lvb.w0(null, lvb.Mj, false);
            if (w0 != this.d) {
                this.d = w0;
                n5aVar.setOuterColor(w0);
            }
            invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}
