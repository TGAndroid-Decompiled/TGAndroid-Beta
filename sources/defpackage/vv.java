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
import org.telegram.ui.l;
public final class vv extends FrameLayout implements xje {
    public final ov a;
    public final sv b;
    public kx c;
    public kx d;
    public int e;
    public int f;
    public int h;
    public int n;
    public boolean r;
    public TL_iv.pageBlockCollage s;
    public final uv w;
    public final my x;
    public final l y;

    public vv(l lVar, Activity activity, my myVar) {
        super(activity);
        this.y = lVar;
        this.w = new uv(this);
        this.x = myVar;
        ov ovVar = new ov((byte) 0, activity, this);
        this.a = ovVar;
        ovVar.i(new pv(this));
        qv qvVar = new qv(this);
        qvVar.O = new rv(this);
        ovVar.setLayoutManager(qvVar);
        sv svVar = new sv(this);
        this.b = svVar;
        ovVar.setAdapter(svVar);
        addView(ovVar, euh.c(-2.0f, -1));
        setWillNotDraw(false);
    }

    @Override
    public final void h(ArrayList arrayList) {
        kx kxVar = this.c;
        if (kxVar != null) {
            arrayList.add(kxVar);
        }
        kx kxVar2 = this.d;
        if (kxVar2 != null) {
            arrayList.add(kxVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kx kxVar = this.c;
        if (kxVar != null) {
            kxVar.k(this);
        }
        kx kxVar2 = this.d;
        if (kxVar2 != null) {
            kxVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        kx kxVar = this.c;
        if (kxVar != null) {
            kxVar.h(this);
        }
        kx kxVar2 = this.d;
        if (kxVar2 != null) {
            kxVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.s != null) {
            kx kxVar = this.c;
            l lVar = this.y;
            int i = 0;
            if (kxVar != null) {
                canvas.save();
                canvas.translate(this.f, this.h);
                l.s(lVar, canvas, this, 0);
                this.c.d(canvas, this);
                canvas.restore();
                i = 1;
            }
            if (this.d != null) {
                canvas.save();
                canvas.translate(this.f, this.h + this.n);
                l.s(lVar, canvas, this, i);
                this.d.d(canvas, this);
                canvas.restore();
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(fj6.M0(2131754891, null));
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
        int M = nm.M(8.0f);
        int i6 = this.e;
        ov ovVar = this.a;
        ovVar.layout(i5, M, ovVar.getMeasuredWidth() + i6, nm.M(8.0f) + ovVar.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        vv vvVar;
        int M;
        int i3;
        int i4 = 1;
        this.r = true;
        int size = View.MeasureSpec.getSize(i);
        TL_iv.pageBlockCollage pageblockcollage = this.s;
        if (pageblockcollage != null) {
            int i5 = pageblockcollage.level;
            if (i5 > 0) {
                int M2 = nm.M(18.0f) + nm.M(i5 * 14);
                this.e = M2;
                this.f = M2;
                i3 = nu8.C(18.0f, M2, size);
                M = i3;
            } else {
                this.e = 0;
                this.f = nm.M(18.0f);
                M = size - nm.M(36.0f);
                i3 = size;
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
            ov ovVar = this.a;
            ovVar.measure(makeMeasureSpec, 0);
            int measuredHeight = ovVar.getMeasuredHeight();
            int M3 = nm.M(8.0f) + measuredHeight;
            this.h = M3;
            TL_iv.pageBlockCollage pageblockcollage2 = this.s;
            TL_iv.RichText richText = pageblockcollage2.caption.text;
            HashSet hashSet = l.g1;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            l lVar = this.y;
            vvVar = this;
            kx n = l.n(lVar, vvVar, null, richText, M, M3, pageblockcollage2, alignment, 0, this.x);
            vvVar.c = n;
            if (n != null) {
                int height = vvVar.c.d.getHeight() + nm.M(4.0f);
                vvVar.n = height;
                measuredHeight = y69.v(4.0f, height, measuredHeight);
                kx kxVar = vvVar.c;
                kxVar.s = vvVar.f;
                kxVar.w = vvVar.h;
            } else {
                vvVar.n = 0;
            }
            TL_iv.pageBlockCollage pageblockcollage3 = vvVar.s;
            TL_iv.RichText richText2 = pageblockcollage3.caption.credit;
            if (vvVar.x.K) {
                alignment = mab.a();
            }
            kx n2 = l.n(lVar, vvVar, null, richText2, M, 0, pageblockcollage3, alignment, 0, vvVar.x);
            vvVar.d = n2;
            if (n2 != null) {
                measuredHeight += vvVar.d.d.getHeight() + nm.M(4.0f);
                kx kxVar2 = vvVar.d;
                kxVar2.s = vvVar.f;
                kxVar2.w = vvVar.h + vvVar.n;
            }
            int M4 = nm.M(16.0f) + measuredHeight;
            TL_iv.pageBlockCollage pageblockcollage4 = vvVar.s;
            if (pageblockcollage4.level > 0 && !pageblockcollage4.bottom) {
                i4 = nm.M(8.0f) + M4;
            } else {
                i4 = M4;
            }
        } else {
            vvVar = this;
        }
        vvVar.setMeasuredDimension(size, i4);
        vvVar.r = false;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        kx kxVar = this.c;
        int i = this.f;
        int i2 = this.h;
        l lVar = this.y;
        if (!l.i(lVar, this.x, motionEvent, this, kxVar, i, i2)) {
            if (!l.i(lVar, this.x, motionEvent, this, this.d, this.f, this.h + this.n) && !super.onTouchEvent(motionEvent)) {
                return false;
            }
            return true;
        }
        return true;
    }
}
