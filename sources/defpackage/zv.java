package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;
public final class zv extends View implements stb, vw {
    public final gn5 a;
    public final vx b;
    public tw c;
    public tw d;
    public int e;
    public int f;
    public int h;
    public TL_iv.pageBlockPullquote n;

    public zv(Activity activity, gn5 gn5Var, vx vxVar) {
        super(activity);
        this.a = gn5Var;
        this.b = vxVar;
    }

    @Override
    public int getBoundLeft() {
        int i;
        tw twVar = this.c;
        if (twVar != null) {
            i = Math.min(Integer.MAX_VALUE, twVar.m() + twVar.s);
        } else {
            i = Integer.MAX_VALUE;
        }
        tw twVar2 = this.d;
        if (twVar2 != null) {
            i = Math.min(i, twVar2.m() + twVar2.s);
        }
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return er8.h(this.a, 18.0f, i);
    }

    @Override
    public int getBoundRight() {
        int i;
        tw twVar = this.c;
        if (twVar != null) {
            i = Math.max(Integer.MIN_VALUE, twVar.n() + twVar.s);
        } else {
            i = Integer.MIN_VALUE;
        }
        tw twVar2 = this.d;
        if (twVar2 != null) {
            i = Math.max(i, twVar2.n() + twVar2.s);
        }
        if (i == Integer.MIN_VALUE) {
            return -1;
        }
        return er8.C(this.a, 18.0f, i);
    }

    @Override
    public int getLastLineBoundRight() {
        tw twVar = this.d;
        gn5 gn5Var = this.a;
        if (twVar != null) {
            int o = twVar.o() + twVar.s;
            gn5Var.getClass();
            return ul.M(18.0f) + o;
        }
        tw twVar2 = this.c;
        if (twVar2 != null) {
            int o2 = twVar2.o() + twVar2.s;
            gn5Var.getClass();
            return ul.M(18.0f) + o2;
        }
        return -1;
    }

    public int getMinWidth() {
        return er8.a(this);
    }

    @Override
    public final void j(ArrayList arrayList) {
        tw twVar = this.c;
        if (twVar != null) {
            arrayList.add(twVar);
        }
        tw twVar2 = this.d;
        if (twVar2 != null) {
            arrayList.add(twVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        tw twVar = this.c;
        if (twVar != null) {
            twVar.k(this);
        }
        tw twVar2 = this.d;
        if (twVar2 != null) {
            twVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tw twVar = this.c;
        if (twVar != null) {
            twVar.h(this);
        }
        tw twVar2 = this.d;
        if (twVar2 != null) {
            twVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.n != null) {
            tw twVar = this.c;
            gn5 gn5Var = this.a;
            int i = 0;
            if (twVar != null) {
                canvas.save();
                canvas.translate(this.f, this.h);
                o.s(gn5Var, canvas, this, 0);
                this.c.d(canvas, this);
                canvas.restore();
                i = 1;
            }
            if (this.d != null) {
                canvas.save();
                canvas.translate(this.f, this.e);
                o.s(gn5Var, canvas, this, i);
                this.d.d(canvas, this);
                canvas.restore();
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence g;
        CharSequence g2;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.setClickable(false);
        accessibilityNodeInfo.setLongClickable(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        tw twVar = this.c;
        vx vxVar = this.b;
        gn5 gn5Var = this.a;
        if (twVar != null && (g2 = o.g(gn5Var, vxVar, twVar)) != null) {
            spannableStringBuilder.append(g2);
        }
        tw twVar2 = this.d;
        if (twVar2 != null && (g = o.g(gn5Var, vxVar, twVar2)) != null) {
            if (spannableStringBuilder.length() > 0) {
                spannableStringBuilder.append((CharSequence) ", ");
            }
            spannableStringBuilder.append(g);
        }
        if (spannableStringBuilder.length() == 0) {
            return;
        }
        spannableStringBuilder.append((CharSequence) ", ").append((CharSequence) fg6.M0(2131754854, null));
        accessibilityNodeInfo.setText(spannableStringBuilder);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        zv zvVar;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        gn5 gn5Var = this.a;
        gn5Var.getClass();
        this.f = ul.M(18.0f);
        gn5Var.getClass();
        this.h = ul.M(8.0f);
        TL_iv.pageBlockPullquote pageblockpullquote = this.n;
        if (pageblockpullquote != null) {
            TL_iv.RichText richText = pageblockpullquote.text;
            gn5 gn5Var2 = this.a;
            zvVar = this;
            tw m = o.m(gn5Var2, zvVar, null, richText, er8.h(gn5Var2, 36.0f, size), this.h, this.n, this.b);
            zvVar.c = m;
            if (m != null) {
                gn5Var.getClass();
                i4 = zvVar.c.d.getHeight() + ul.M(8.0f);
                tw twVar = zvVar.c;
                twVar.s = zvVar.f;
                twVar.w = zvVar.h;
            } else {
                i4 = 0;
            }
            i3 = i4;
            zvVar.e = ul.M(2.0f) + i3;
            TL_iv.RichText richText2 = zvVar.n.caption;
            gn5 gn5Var3 = zvVar.a;
            tw m2 = o.m(gn5Var3, zvVar, null, richText2, er8.h(gn5Var3, 36.0f, size), zvVar.e, zvVar.n, zvVar.b);
            zvVar.d = m2;
            if (m2 != null) {
                gn5Var.getClass();
                i3 += zvVar.d.d.getHeight() + ul.M(8.0f);
                tw twVar2 = zvVar.d;
                twVar2.s = zvVar.f;
                twVar2.w = zvVar.e;
            }
            if (i3 != 0) {
                i3 = er8.C(gn5Var, 8.0f, i3);
            }
        } else {
            zvVar = this;
            i3 = 1;
        }
        zvVar.setMeasuredDimension(size, i3);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!o.i(this.a, this.b, motionEvent, this, this.c, this.f, this.h)) {
            if (!o.i(this.a, this.b, motionEvent, this, this.d, this.f, this.e) && !super.onTouchEvent(motionEvent)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public void setBlock(TL_iv.pageBlockPullquote pageblockpullquote) {
        this.n = pageblockpullquote;
        requestLayout();
    }
}
