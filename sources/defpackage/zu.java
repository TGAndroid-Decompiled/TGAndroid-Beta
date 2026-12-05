package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;
public final class zu extends FrameLayout implements ltb {
    public final su a;
    public final wu b;
    public ow c;
    public ow d;
    public int e;
    public int f;
    public int h;
    public int n;
    public boolean r;
    public TL_iv.pageBlockCollage s;
    public final yu w;
    public final qx x;
    public final o y;

    public zu(o oVar, Activity activity, qx qxVar) {
        super(activity);
        this.y = oVar;
        this.w = new yu(this);
        this.x = qxVar;
        su suVar = new su((byte) 0, activity, this);
        this.a = suVar;
        suVar.i(new tu(this));
        uu uuVar = new uu(this);
        uuVar.O = new vu(this);
        suVar.setLayoutManager(uuVar);
        wu wuVar = new wu(this);
        this.b = wuVar;
        suVar.setAdapter(wuVar);
        addView(suVar, j0f.c(-2.0f, -1));
        setWillNotDraw(false);
    }

    @Override
    public final void k(ArrayList arrayList) {
        ow owVar = this.c;
        if (owVar != null) {
            arrayList.add(owVar);
        }
        ow owVar2 = this.d;
        if (owVar2 != null) {
            arrayList.add(owVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ow owVar = this.c;
        if (owVar != null) {
            owVar.k(this);
        }
        ow owVar2 = this.d;
        if (owVar2 != null) {
            owVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ow owVar = this.c;
        if (owVar != null) {
            owVar.h(this);
        }
        ow owVar2 = this.d;
        if (owVar2 != null) {
            owVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.s != null) {
            ow owVar = this.c;
            o oVar = this.y;
            int i = 0;
            if (owVar != null) {
                canvas.save();
                canvas.translate(this.f, this.h);
                o.s(oVar, canvas, this, 0);
                this.c.d(canvas, this);
                canvas.restore();
                i = 1;
            }
            if (this.d != null) {
                canvas.save();
                canvas.translate(this.f, this.h + this.n);
                o.s(oVar, canvas, this, i);
                this.d.d(canvas, this);
                canvas.restore();
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(ag6.M0(2131754891, null));
        if (this.c != null) {
            sb.append(", ");
            sb.append(this.c.d.getText());
        }
        if (this.d != null) {
            sb.append(", ");
            sb.append(this.d.d.getText());
        }
        accessibilityNodeInfo.setText(sb);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.e;
        int M = pl.M(8.0f);
        int i6 = this.e;
        su suVar = this.a;
        suVar.layout(i5, M, suVar.getMeasuredWidth() + i6, pl.M(8.0f) + suVar.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        zu zuVar;
        int M;
        int i3;
        int i4 = 1;
        this.r = true;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockCollage pageblockcollage = this.s;
        if (pageblockcollage != null) {
            int i5 = pageblockcollage.level;
            if (i5 > 0) {
                int M2 = pl.M(18.0f) + pl.M(i5 * 14);
                this.e = M2;
                this.f = M2;
                i3 = xq8.B(18.0f, M2, size);
                M = i3;
            } else {
                this.e = 0;
                this.f = pl.M(18.0f);
                M = size - pl.M(36.0f);
                i3 = size;
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
            su suVar = this.a;
            suVar.measure(makeMeasureSpec, 0);
            int measuredHeight = suVar.getMeasuredHeight();
            int M3 = pl.M(8.0f) + measuredHeight;
            this.h = M3;
            TL_iv.pageBlockCollage pageblockcollage2 = this.s;
            TL_iv.RichText richText = pageblockcollage2.caption.text;
            HashSet hashSet = o.d1;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            o oVar = this.y;
            zuVar = this;
            ow n = o.n(oVar, zuVar, null, richText, M, M3, pageblockcollage2, alignment, 0, this.x);
            zuVar.c = n;
            if (n != null) {
                int height = zuVar.c.d.getHeight() + pl.M(4.0f);
                zuVar.n = height;
                measuredHeight = io9.v(4.0f, height, measuredHeight);
                ow owVar = zuVar.c;
                owVar.s = zuVar.f;
                owVar.w = zuVar.h;
            } else {
                zuVar.n = 0;
            }
            TL_iv.pageBlockCollage pageblockcollage3 = zuVar.s;
            TL_iv.RichText richText2 = pageblockcollage3.caption.credit;
            if (zuVar.x.H) {
                alignment = u7b.a();
            }
            ow n2 = o.n(oVar, zuVar, null, richText2, M, 0, pageblockcollage3, alignment, 0, zuVar.x);
            zuVar.d = n2;
            if (n2 != null) {
                measuredHeight += zuVar.d.d.getHeight() + pl.M(4.0f);
                ow owVar2 = zuVar.d;
                owVar2.s = zuVar.f;
                owVar2.w = zuVar.h + zuVar.n;
            }
            int M4 = pl.M(16.0f) + measuredHeight;
            TL_iv.pageBlockCollage pageblockcollage4 = zuVar.s;
            if (pageblockcollage4.level > 0 && !pageblockcollage4.bottom) {
                i4 = pl.M(8.0f) + M4;
            } else {
                i4 = M4;
            }
        } else {
            zuVar = this;
        }
        zuVar.setMeasuredDimension(size, i4);
        zuVar.r = false;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ow owVar = this.c;
        int i = this.f;
        int i2 = this.h;
        o oVar = this.y;
        if (!o.i(oVar, this.x, motionEvent, this, owVar, i, i2)) {
            if (!o.i(oVar, this.x, motionEvent, this, this.d, this.f, this.h + this.n) && !super.onTouchEvent(motionEvent)) {
                return false;
            }
            return true;
        }
        return true;
    }
}
