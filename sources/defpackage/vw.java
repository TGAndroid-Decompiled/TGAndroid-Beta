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
import org.telegram.ui.i;
import org.telegram.ui.l;
public final class vw extends FrameLayout implements zse, tue {
    public final l H;
    public int a;
    public final i b;
    public final uw c;
    public final wb d;
    public olc e;
    public gx f;
    public gx h;
    public final int n;
    public int r;
    public int s;
    public float w;
    public int x;
    public final iy y;

    public vw(l lVar, Activity activity, iy iyVar) {
        super(activity);
        this.H = lVar;
        this.n = pm.M(18.0f);
        this.y = iyVar;
        if (l.G1 == null) {
            Paint paint = new Paint(1);
            l.G1 = paint;
            paint.setColor(-1);
        }
        i iVar = new i(this, activity);
        this.b = iVar;
        iVar.b(new sw(this, (byte) 0));
        uw uwVar = new uw(this, (byte) 0);
        this.c = uwVar;
        iVar.setAdapter(uwVar);
        int v0 = ave.v0(null, ave.X5, false);
        this.a = v0;
        pm.B3(iVar, v0);
        addView(iVar);
        wb wbVar = new wb((byte) 1, activity, this);
        this.d = wbVar;
        addView(wbVar);
        setWillNotDraw(false);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.X5));
    }

    @Override
    public final void f(ArrayList arrayList) {
        gx gxVar = this.f;
        if (gxVar != null) {
            arrayList.add(gxVar);
        }
        gx gxVar2 = this.h;
        if (gxVar2 != null) {
            arrayList.add(gxVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gx gxVar = this.f;
        if (gxVar != null) {
            gxVar.k(this);
        }
        gx gxVar2 = this.h;
        if (gxVar2 != null) {
            gxVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gx gxVar = this.f;
        if (gxVar != null) {
            gxVar.h(this);
        }
        gx gxVar2 = this.h;
        if (gxVar2 != null) {
            gxVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.e != null) {
            gx gxVar = this.f;
            l lVar = this.H;
            int i = this.n;
            int i2 = 0;
            if (gxVar != null) {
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
        StringBuilder sb = new StringBuilder(rf6.M0(2131754851, null));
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
        int M = pm.M(8.0f);
        i iVar = this.b;
        iVar.layout(0, M, iVar.getMeasuredWidth(), iVar.getMeasuredHeight() + pm.M(8.0f));
        int bottom = iVar.getBottom() - pm.M(23.0f);
        wb wbVar = this.d;
        wbVar.layout(0, bottom, wbVar.getMeasuredWidth(), wbVar.getMeasuredHeight() + bottom);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        vw vwVar;
        int i3;
        int size = View.MeasureSpec.getSize(i);
        if (this.e != null) {
            int M = pm.M(310.0f);
            this.b.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(M, 1073741824));
            this.e.items.size();
            this.d.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(10.0f), 1073741824));
            int M2 = size - pm.M(36.0f);
            int M3 = pm.M(16.0f) + M;
            this.r = M3;
            olc olcVar = this.e;
            urc urcVar = olcVar.caption.text;
            HashSet hashSet = l.g1;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            l lVar = this.H;
            vwVar = this;
            gx n = l.n(lVar, vwVar, null, urcVar, M2, M3, olcVar, alignment, 0, this.y);
            vwVar.f = n;
            int i4 = vwVar.n;
            if (n != null) {
                int height = vwVar.f.d.getHeight() + pm.M(4.0f);
                vwVar.s = height;
                M = dd8.v(4.0f, height, M);
                gx gxVar = vwVar.f;
                gxVar.s = i4;
                gxVar.w = vwVar.r;
            } else {
                vwVar.s = 0;
            }
            olc olcVar2 = vwVar.e;
            urc urcVar2 = olcVar2.caption.credit;
            if (vwVar.y.K) {
                alignment = o3b.a();
            }
            gx n2 = l.n(lVar, vwVar, null, urcVar2, M2, 0, olcVar2, alignment, 0, vwVar.y);
            vwVar.h = n2;
            if (n2 != null) {
                M += vwVar.h.d.getHeight() + pm.M(4.0f);
                gx gxVar2 = vwVar.h;
                gxVar2.s = i4;
                gxVar2.w = vwVar.r + vwVar.s;
            }
            i3 = pm.M(16.0f) + M;
        } else {
            vwVar = this;
            i3 = 1;
        }
        vwVar.setMeasuredDimension(size, i3);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        gx gxVar = this.f;
        int i = this.n;
        int i2 = this.r;
        l lVar = this.H;
        if (!l.i(lVar, this.y, motionEvent, this, gxVar, i, i2)) {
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
                int v0 = ave.v0(null, ave.X5, false);
                if (v0 != this.a) {
                    this.a = v0;
                    pm.B3(iVar, v0);
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }
}
