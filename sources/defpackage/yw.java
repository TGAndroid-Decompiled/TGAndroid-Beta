package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.i;
import org.telegram.ui.l;
public final class yw extends FrameLayout implements bhe, tie {
    public final l H;
    public int a;
    public final i b;
    public final ww c;
    public final xw d;
    public TL_iv.pageBlockSlideshow e;
    public kx f;
    public kx h;
    public final int n;
    public int r;
    public int s;
    public float w;
    public int x;
    public final my y;

    public yw(l lVar, Activity activity, my myVar) {
        super(activity);
        this.H = lVar;
        this.n = nm.M(18.0f);
        this.y = myVar;
        if (l.G1 == null) {
            Paint paint = new Paint(1);
            l.G1 = paint;
            paint.setColor(-1);
        }
        i iVar = new i(this, activity);
        this.b = iVar;
        iVar.b(new uw(this, (byte) 0));
        ww wwVar = new ww(this);
        this.c = wwVar;
        iVar.setAdapter(wwVar);
        int v0 = aje.v0(null, aje.X5, false);
        this.a = v0;
        nm.B3(iVar, v0);
        addView(iVar);
        xw xwVar = new xw(this, activity);
        this.d = xwVar;
        addView(xwVar);
        setWillNotDraw(false);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.X5));
    }

    @Override
    public final void h(ArrayList arrayList) {
        kx kxVar = this.f;
        if (kxVar != null) {
            arrayList.add(kxVar);
        }
        kx kxVar2 = this.h;
        if (kxVar2 != null) {
            arrayList.add(kxVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kx kxVar = this.f;
        if (kxVar != null) {
            kxVar.k(this);
        }
        kx kxVar2 = this.h;
        if (kxVar2 != null) {
            kxVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        kx kxVar = this.f;
        if (kxVar != null) {
            kxVar.h(this);
        }
        kx kxVar2 = this.h;
        if (kxVar2 != null) {
            kxVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.e != null) {
            kx kxVar = this.f;
            l lVar = this.H;
            int i = this.n;
            int i2 = 0;
            if (kxVar != null) {
                canvas.save();
                canvas.translate(i, this.r);
                l.s(lVar, canvas, this, 0);
                this.f.d(canvas, this);
                canvas.restore();
                i2 = 1;
            }
            if (this.h != null) {
                canvas.save();
                canvas.translate(i, this.r + this.s);
                l.s(lVar, canvas, this, i2);
                this.h.d(canvas, this);
                canvas.restore();
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(ki6.M0(2131754851, null));
        if (this.f != null) {
            sb.append(", ");
            sb.append(this.f.d.getText());
        }
        if (this.h != null) {
            sb.append(", ");
            sb.append(this.h.d.getText());
        }
        accessibilityNodeInfo.setText(sb);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M = nm.M(8.0f);
        i iVar = this.b;
        iVar.layout(0, M, iVar.getMeasuredWidth(), iVar.getMeasuredHeight() + nm.M(8.0f));
        int bottom = iVar.getBottom() - nm.M(23.0f);
        xw xwVar = this.d;
        xwVar.layout(0, bottom, xwVar.getMeasuredWidth(), xwVar.getMeasuredHeight() + bottom);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        yw ywVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        if (this.e != null) {
            int M = nm.M(310.0f);
            this.b.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(M, 1073741824));
            this.e.items.size();
            this.d.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(10.0f), 1073741824));
            int M2 = size - nm.M(36.0f);
            int M3 = nm.M(16.0f) + M;
            this.r = M3;
            TL_iv.pageBlockSlideshow pageblockslideshow = this.e;
            TL_iv.RichText richText = pageblockslideshow.caption.text;
            HashSet hashSet = l.g1;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            l lVar = this.H;
            ywVar = this;
            kx n = l.n(lVar, ywVar, null, richText, M2, M3, pageblockslideshow, alignment, 0, this.y);
            ywVar.f = n;
            int i4 = ywVar.n;
            if (n != null) {
                int height = ywVar.f.d.getHeight() + nm.M(4.0f);
                ywVar.s = height;
                M = g59.v(4.0f, height, M);
                kx kxVar = ywVar.f;
                kxVar.s = i4;
                kxVar.w = ywVar.r;
            } else {
                ywVar.s = 0;
            }
            TL_iv.pageBlockSlideshow pageblockslideshow2 = ywVar.e;
            TL_iv.RichText richText2 = pageblockslideshow2.caption.credit;
            if (ywVar.y.K) {
                alignment = t8b.a();
            }
            kx n2 = l.n(lVar, ywVar, null, richText2, M2, 0, pageblockslideshow2, alignment, 0, ywVar.y);
            ywVar.h = n2;
            if (n2 != null) {
                M += ywVar.h.d.getHeight() + nm.M(4.0f);
                kx kxVar2 = ywVar.h;
                kxVar2.s = i4;
                kxVar2.w = ywVar.r + ywVar.s;
            }
            i3 = nm.M(16.0f) + M;
        } else {
            ywVar = this;
            i3 = 1;
        }
        ywVar.setMeasuredDimension(size, i3);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        kx kxVar = this.f;
        int i = this.n;
        int i2 = this.r;
        l lVar = this.H;
        if (!l.i(lVar, this.y, motionEvent, this, kxVar, i, i2)) {
            if (!l.i(lVar, this.y, motionEvent, this, this.h, this.n, this.r + this.s) && !super.onTouchEvent(motionEvent)) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override
    public final void updateColors() {
        i iVar = this.b;
        if (iVar != null) {
            try {
                int v0 = aje.v0(null, aje.X5, false);
                if (v0 != this.a) {
                    this.a = v0;
                    nm.B3(iVar, v0);
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
    }
}
