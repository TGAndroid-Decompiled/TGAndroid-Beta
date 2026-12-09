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
public final class ywb extends FrameLayout implements fwb {
    public final r6a a;
    public final byte b;
    public final TextPaint c;
    public int d;
    public final ThemeActivity e;

    public ywb(ThemeActivity themeActivity, Context context) {
        super(context);
        this.e = themeActivity;
        this.b = (byte) 17;
        setWillNotDraw(false);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setTextSize(bm.M(16.0f));
        r6a r6aVar = new r6a(context);
        this.a = r6aVar;
        r6aVar.setReportChanges(true);
        r6aVar.setSeparatorsCount(18);
        r6aVar.setDelegate(new n19(this, (byte) 18));
        r6aVar.setImportantForAccessibility(2);
        addView(r6aVar, k1f.d(-1, 38.0f, 51, 5.0f, 5.0f, 39.0f, 0.0f));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.Kj));
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.a.invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int x0 = nwb.x0(null, nwb.I6, false);
        TextPaint textPaint = this.c;
        textPaint.setColor(x0);
        canvas.drawText(String.valueOf(bna.T0), getMeasuredWidth() - bm.M(39.0f), bm.M(28.0f), textPaint);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        this.a.getSeekBarAccessibilityDelegate().e(this, accessibilityNodeInfo);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
        this.a.setProgress(bna.T0 / this.b);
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
        r6a r6aVar = this.a;
        if (r6aVar == null) {
            return;
        }
        try {
            int x0 = nwb.x0(null, nwb.Kj, false);
            if (x0 != this.d) {
                this.d = x0;
                r6aVar.setOuterColor(x0);
            }
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
