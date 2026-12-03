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
public final class yu extends FrameLayout implements xrb {
    public final ru a;
    public final vu b;
    public nw c;
    public nw d;
    public int e;
    public int f;
    public int h;
    public int n;
    public boolean r;
    public TL_iv.pageBlockCollage s;
    public final xu w;
    public final px x;
    public final o y;

    public yu(o oVar, Activity activity, px pxVar) {
        super(activity);
        this.y = oVar;
        this.w = new xu(this);
        this.x = pxVar;
        ru ruVar = new ru((byte) 0, activity, this);
        this.a = ruVar;
        ruVar.i(new su(this));
        tu tuVar = new tu(this);
        tuVar.O = new uu(this);
        ruVar.setLayoutManager(tuVar);
        vu vuVar = new vu(this);
        this.b = vuVar;
        ruVar.setAdapter(vuVar);
        addView(ruVar, sye.c(-2.0f, -1));
        setWillNotDraw(false);
    }

    @Override
    public final void k(ArrayList arrayList) {
        nw nwVar = this.c;
        if (nwVar != null) {
            arrayList.add(nwVar);
        }
        nw nwVar2 = this.d;
        if (nwVar2 != null) {
            arrayList.add(nwVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nw nwVar = this.c;
        if (nwVar != null) {
            nwVar.k(this);
        }
        nw nwVar2 = this.d;
        if (nwVar2 != null) {
            nwVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nw nwVar = this.c;
        if (nwVar != null) {
            nwVar.h(this);
        }
        nw nwVar2 = this.d;
        if (nwVar2 != null) {
            nwVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.s != null) {
            nw nwVar = this.c;
            o oVar = this.y;
            int i = 0;
            if (nwVar != null) {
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
        StringBuilder sb = new StringBuilder(of6.M0(2131754891, null));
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
        int M = ol.M(8.0f);
        int i6 = this.e;
        ru ruVar = this.a;
        ruVar.layout(i5, M, ruVar.getMeasuredWidth() + i6, ol.M(8.0f) + ruVar.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        yu yuVar;
        int M;
        int i3;
        int i4 = 1;
        this.r = true;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockCollage pageblockcollage = this.s;
        if (pageblockcollage != null) {
            int i5 = pageblockcollage.level;
            if (i5 > 0) {
                int M2 = ol.M(18.0f) + ol.M(i5 * 14);
                this.e = M2;
                this.f = M2;
                i3 = np8.B(18.0f, M2, size);
                M = i3;
            } else {
                this.e = 0;
                this.f = ol.M(18.0f);
                M = size - ol.M(36.0f);
                i3 = size;
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
            ru ruVar = this.a;
            ruVar.measure(makeMeasureSpec, 0);
            int measuredHeight = ruVar.getMeasuredHeight();
            int M3 = ol.M(8.0f) + measuredHeight;
            this.h = M3;
            TL_iv.pageBlockCollage pageblockcollage2 = this.s;
            TL_iv.RichText richText = pageblockcollage2.caption.text;
            HashSet hashSet = o.d1;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            o oVar = this.y;
            yuVar = this;
            nw n = o.n(oVar, yuVar, null, richText, M, M3, pageblockcollage2, alignment, 0, this.x);
            yuVar.c = n;
            if (n != null) {
                int height = yuVar.c.d.getHeight() + ol.M(4.0f);
                yuVar.n = height;
                measuredHeight = cn9.w(4.0f, height, measuredHeight);
                nw nwVar = yuVar.c;
                nwVar.s = yuVar.f;
                nwVar.w = yuVar.h;
            } else {
                yuVar.n = 0;
            }
            TL_iv.pageBlockCollage pageblockcollage3 = yuVar.s;
            TL_iv.RichText richText2 = pageblockcollage3.caption.credit;
            if (yuVar.x.H) {
                alignment = f6b.a();
            }
            nw n2 = o.n(oVar, yuVar, null, richText2, M, 0, pageblockcollage3, alignment, 0, yuVar.x);
            yuVar.d = n2;
            if (n2 != null) {
                measuredHeight += yuVar.d.d.getHeight() + ol.M(4.0f);
                nw nwVar2 = yuVar.d;
                nwVar2.s = yuVar.f;
                nwVar2.w = yuVar.h + yuVar.n;
            }
            int M4 = ol.M(16.0f) + measuredHeight;
            TL_iv.pageBlockCollage pageblockcollage4 = yuVar.s;
            if (pageblockcollage4.level > 0 && !pageblockcollage4.bottom) {
                i4 = ol.M(8.0f) + M4;
            } else {
                i4 = M4;
            }
        } else {
            yuVar = this;
        }
        yuVar.setMeasuredDimension(size, i4);
        yuVar.r = false;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        nw nwVar = this.c;
        int i = this.f;
        int i2 = this.h;
        o oVar = this.y;
        if (!o.i(oVar, this.x, motionEvent, this, nwVar, i, i2)) {
            if (!o.i(oVar, this.x, motionEvent, this, this.d, this.f, this.h + this.n) && !super.onTouchEvent(motionEvent)) {
                return false;
            }
            return true;
        }
        return true;
    }
}
