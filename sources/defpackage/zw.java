package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.StaticLayout;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.l;
public final class zw extends FrameLayout implements eqe, zse {
    public final gm5 a;
    public final iy b;
    public final mw c;
    public gx d;
    public final fqe e;
    public int f;
    public int h;
    public int n;
    public boolean r;
    public slc s;
    public final yw w;

    public zw(Activity activity, gm5 gm5Var, iy iyVar) {
        super(activity);
        this.w = new yw(this, (byte) 0);
        this.a = gm5Var;
        this.b = iyVar;
        mw mwVar = new mw(this, activity, gm5Var, (byte) 1);
        this.c = mwVar;
        mwVar.setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
        mwVar.setClipToPadding(false);
        addView(mwVar, g2i.c(-2.0f, -1));
        fqe fqeVar = new fqe(activity, this, ((l) gm5Var).T0);
        this.e = fqeVar;
        fqeVar.setOrientation(0);
        fqeVar.setRowOrderPreserved(true);
        mwVar.addView(fqeVar, new FrameLayout.LayoutParams(-2, -2));
        setWillNotDraw(false);
    }

    public final void a() {
        int i;
        if (this.d == null) {
            i = 0;
        } else {
            i = 1;
        }
        fqe fqeVar = this.e;
        int childCount = fqeVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            zpe e = fqeVar.e(i2);
            ype ypeVar = e.b;
            if (ypeVar != null) {
                ypeVar.l((pm.M(18.0f) + (e.b() + this.f)) - this.c.getScrollX());
                e.b.j(e.c() + this.h);
                e.b.i(e.j + 10);
                e.r = i;
                i++;
            }
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.a.getClass();
        } else if (actionMasked != 2 && (actionMasked == 1 || actionMasked == 3)) {
            removeCallbacks(this.w);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void f(ArrayList arrayList) {
        gx gxVar = this.d;
        if (gxVar != null) {
            arrayList.add(gxVar);
        }
        fqe fqeVar = this.e;
        int childCount = fqeVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            ype ypeVar = fqeVar.e(i).b;
            if (ypeVar != null) {
                arrayList.add(ypeVar);
            }
        }
    }

    public Paint getHalfLinePaint() {
        return l.y1;
    }

    @Override
    public Paint getHeaderPaint() {
        return l.z1;
    }

    @Override
    public Paint getLinePaint() {
        return l.x1;
    }

    @Override
    public Paint getStripPaint() {
        return l.A1;
    }

    @Override
    public final void h(ype ypeVar, int i) {
        if (ypeVar instanceof gx) {
            gm5 gm5Var = this.a;
            if (!gm5Var.I.isEmpty() && gm5Var.J != null) {
                gx gxVar = (gx) ypeVar;
                String lowerCase = gxVar.d.getText().toString().toLowerCase();
                int i2 = 0;
                while (true) {
                    int indexOf = lowerCase.indexOf(gm5Var.J, i2);
                    if (indexOf >= 0) {
                        int length = gm5Var.J.length() + indexOf;
                        if (indexOf == 0 || pm.M1(lowerCase.charAt(indexOf - 1))) {
                            StaticLayout staticLayout = gxVar.d;
                            this.b.H.put(gm5Var.J + this.s + gxVar.r + indexOf, Integer.valueOf(staticLayout.getLineTop(staticLayout.getLineForOffset(indexOf)) + i));
                        }
                        i2 = length;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        this.e.invalidate();
    }

    @Override
    public final ype j(kmc kmcVar, int i) {
        Layout.Alignment alignment;
        if (kmcVar == null) {
            return null;
        }
        if (kmcVar.align_right) {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        } else if (kmcVar.align_center) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        } else {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        }
        Layout.Alignment alignment2 = alignment;
        return l.n(this.a, this, null, kmcVar.text, i, -1, this.s, alignment2, 0, this.b);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gx gxVar = this.d;
        if (gxVar != null) {
            gxVar.k(this);
        }
        fqe fqeVar = this.e;
        int childCount = fqeVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            ype ypeVar = fqeVar.e(i).b;
            if (ypeVar != null) {
                ypeVar.k(this);
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gx gxVar = this.d;
        if (gxVar != null) {
            gxVar.h(this);
        }
        fqe fqeVar = this.e;
        int childCount = fqeVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            ype ypeVar = fqeVar.e(i).b;
            if (ypeVar != null) {
                ypeVar.h(this);
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.s == null) {
            return;
        }
        gx gxVar = this.d;
        gm5 gm5Var = this.a;
        if (gxVar != null) {
            canvas.save();
            canvas.translate(this.n, 0.0f);
            l.s(gm5Var, canvas, this, 0);
            this.d.d(canvas, this);
            canvas.restore();
        }
        l.r(canvas, gm5Var, this.s, getMeasuredHeight());
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(rf6.M0(2131754850, null));
        if (this.d != null) {
            sb.append(", ");
            sb.append(this.d.d.getText());
        }
        accessibilityNodeInfo.setText(sb);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.f;
        int i6 = this.h;
        mw mwVar = this.c;
        mwVar.layout(i5, i6, mwVar.getMeasuredWidth() + i5, mwVar.getMeasuredHeight() + this.h);
        if (this.r) {
            iy iyVar = this.b;
            if (iyVar != null && iyVar.K) {
                mwVar.setScrollX(pm.M(36.0f) + (this.e.getMeasuredWidth() - mwVar.getMeasuredWidth()));
            } else {
                mwVar.setScrollX(0);
            }
            this.r = false;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        zw zwVar;
        int i3;
        int M;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        slc slcVar = this.s;
        if (slcVar != null) {
            int i5 = slcVar.level;
            gm5 gm5Var = this.a;
            if (i5 > 0) {
                int M2 = pm.M(i5 * 14);
                this.f = M2;
                M = qp8.D(gm5Var, 18.0f, M2);
                this.n = M;
            } else {
                this.f = 0;
                gm5Var.getClass();
                this.n = pm.M(18.0f);
                M = pm.M(36.0f);
            }
            int i6 = size - M;
            slc slcVar2 = this.s;
            zwVar = this;
            gx n = l.n(this.a, zwVar, null, slcVar2.title, i6, 0, slcVar2, Layout.Alignment.ALIGN_CENTER, 0, this.b);
            zwVar.d = n;
            if (n != null) {
                i4 = pm.M(8.0f) + n.d.getHeight();
                zwVar.h = i4;
                gx gxVar = zwVar.d;
                gxVar.s = zwVar.n;
                gxVar.w = 0;
            } else {
                zwVar.h = pm.M(8.0f);
                i4 = 0;
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - zwVar.f, 1073741824);
            mw mwVar = zwVar.c;
            mwVar.measure(makeMeasureSpec, 0);
            i3 = dd8.v(8.0f, mwVar.getMeasuredHeight(), i4);
            slc slcVar3 = zwVar.s;
            if (slcVar3.level > 0 && !slcVar3.bottom) {
                i3 += pm.M(8.0f);
            }
        } else {
            zwVar = this;
            i3 = 1;
        }
        zwVar.setMeasuredDimension(size, i3);
        zwVar.a();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        zw zwVar;
        MotionEvent motionEvent2;
        fqe fqeVar = this.e;
        int childCount = fqeVar.getChildCount();
        int i = 0;
        while (i < childCount) {
            zpe e = fqeVar.e(i);
            ype ypeVar = e.b;
            if (ypeVar instanceof gx) {
                gx gxVar = (gx) ypeVar;
                mw mwVar = this.c;
                zw zwVar2 = this;
                MotionEvent motionEvent3 = motionEvent;
                motionEvent2 = motionEvent3;
                zwVar = zwVar2;
                if (l.i(this.a, this.b, motionEvent3, zwVar2, gxVar, e.b() + (mwVar.getPaddingLeft() - mwVar.getScrollX()) + this.f, e.c() + this.h)) {
                    return true;
                }
            } else {
                zwVar = this;
                motionEvent2 = motionEvent;
            }
            i++;
            motionEvent = motionEvent2;
            this = zwVar;
        }
        zw zwVar3 = this;
        MotionEvent motionEvent4 = motionEvent;
        if (!l.i(zwVar3.a, zwVar3.b, motionEvent4, zwVar3, zwVar3.d, zwVar3.n, 0) && !super.onTouchEvent(motionEvent4)) {
            return false;
        }
        return true;
    }

    public void setBlock(slc slcVar) {
        boolean z;
        int i;
        this.s = slcVar;
        int i2 = ave.X5;
        ((l) this.a).getClass();
        pm.y3(this.c, ave.v0(null, i2, false));
        fqe fqeVar = this.e;
        fqeVar.U.clear();
        fqeVar.O.clear();
        fqeVar.i();
        fqeVar.setDrawLines(this.s.bordered);
        fqeVar.setStriped(this.s.striped);
        iy iyVar = this.b;
        if (iyVar != null && iyVar.K) {
            z = true;
        } else {
            z = false;
        }
        fqeVar.setRtl(z);
        if (!this.s.rows.isEmpty()) {
            lmc lmcVar = this.s.rows.get(0);
            int size = lmcVar.cells.size();
            i = 0;
            for (int i3 = 0; i3 < size; i3++) {
                int i4 = lmcVar.cells.get(i3).colspan;
                if (i4 == 0) {
                    i4 = 1;
                }
                i += i4;
            }
        } else {
            i = 0;
        }
        int size2 = this.s.rows.size();
        for (int i5 = 0; i5 < size2; i5++) {
            lmc lmcVar2 = this.s.rows.get(i5);
            int size3 = lmcVar2.cells.size();
            int i6 = 0;
            for (int i7 = 0; i7 < size3; i7++) {
                kmc kmcVar = lmcVar2.cells.get(i7);
                int i8 = kmcVar.colspan;
                if (i8 == 0) {
                    i8 = 1;
                }
                int i9 = kmcVar.rowspan;
                if (i9 == 0) {
                    i9 = 1;
                }
                if (kmcVar.text != null) {
                    fqeVar.c(kmcVar, i6, i5, i8);
                } else {
                    fqeVar.b(i6, i5, i8, i9);
                }
                i6 += i8;
            }
        }
        fqeVar.setColumnCount(i);
        this.r = true;
        requestLayout();
    }
}
