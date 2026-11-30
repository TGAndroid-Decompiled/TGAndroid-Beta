package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
public final class x3b extends View implements qrb {
    public PorterDuffColorFilter a;
    public int b;
    public final boolean c;
    public final ArrayList d;
    public final ArrayList e;
    public final Paint f;
    public final mm h;
    public float n;
    public w3b r;
    public ngc s;
    public final y3b w;

    public x3b(y3b y3bVar, Context context, boolean z) {
        super(context);
        this.w = y3bVar;
        this.d = new ArrayList();
        this.e = new ArrayList();
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new mm(this, 0L, 320L, v43.h);
        this.c = z;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(hl.M(3.0f));
        paint.setColor(xrb.v0(xrb.h5, y3bVar.l1));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList = this.d;
        this.n = this.h.e(false, arrayList.size());
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.e;
            if (i >= arrayList2.size()) {
                break;
            }
            ((w3b) arrayList2.get(i)).a(canvas);
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((w3b) arrayList.get(i2)).a(canvas);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i < arrayList.size()) {
                ((w3b) arrayList.get(i)).k.I();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i < arrayList.size()) {
                ((w3b) arrayList.get(i)).k.K();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        w3b w3bVar;
        ngc ngcVar;
        if (motionEvent.getAction() == 0) {
            w3b w3bVar2 = this.r;
            if (w3bVar2 != null) {
                w3bVar2.q.c(false);
            }
            this.r = null;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i >= arrayList.size()) {
                    break;
                } else if (((w3b) arrayList.get(i)).b.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.r = (w3b) arrayList.get(i);
                    break;
                } else {
                    i++;
                }
            }
            w3b w3bVar3 = this.r;
            if (w3bVar3 != null) {
                w3bVar3.q.c(true);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1 && (w3bVar = this.r) != null && !w3bVar.p && w3bVar.b.contains(motionEvent.getX(), motionEvent.getY()) && (ngcVar = this.s) != null) {
                ngcVar.a(Long.valueOf(this.r.j));
            }
            w3b w3bVar4 = this.r;
            if (w3bVar4 != null) {
                w3bVar4.q.c(false);
            }
            this.r = null;
        }
        if (this.r == null) {
            return false;
        }
        return true;
    }

    public void setMyPrivacy(long j) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i < arrayList.size()) {
                w3b w3bVar = (w3b) arrayList.get(i);
                if (w3bVar.i) {
                    w3bVar.b(j);
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public void setOnSenderClickListener(ngc ngcVar) {
        this.s = ngcVar;
    }

    public void setSenders(ArrayList<t3b> arrayList) {
        ArrayList arrayList2;
        gn2[] gn2VarArr;
        ?? r7;
        ?? r8;
        w3b w3bVar;
        ?? r2;
        String s;
        ArrayList<t3b> arrayList3 = arrayList;
        int i = 0;
        while (true) {
            arrayList2 = this.d;
            int size = arrayList2.size();
            gn2VarArr = null;
            t3b t3bVar = null;
            r7 = this.e;
            r8 = 1;
            if (i >= size) {
                break;
            }
            w3b w3bVar2 = (w3b) arrayList2.get(i);
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                t3b t3bVar2 = arrayList3.get(i2);
                boolean z = t3bVar2.b;
                if ((z && w3bVar2.i) || (!w3bVar2.i && !z && t3bVar2.c == w3bVar2.j)) {
                    t3bVar = arrayList3.get(i2);
                    break;
                }
            }
            if (t3bVar == null) {
                w3bVar2.k.K();
                arrayList2.remove(i);
                i--;
                w3bVar2.a = -1;
                r7.add(w3bVar2);
            }
            i++;
        }
        int i3 = 0;
        while (i3 < arrayList3.size()) {
            t3b t3bVar3 = arrayList3.get(i3);
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                w3b w3bVar3 = (w3b) arrayList2.get(i4);
                if (w3bVar3.i) {
                    if (t3bVar3.b) {
                        w3bVar = (w3b) arrayList2.get(i4);
                        break;
                    }
                } else {
                    if (!t3bVar3.b && w3bVar3.j == t3bVar3.c) {
                        w3bVar = (w3b) arrayList2.get(i4);
                        break;
                    }
                }
            }
            w3bVar = gn2VarArr;
            if (w3bVar == null) {
                for (int i5 = 0; i5 < r7.size(); i5++) {
                    w3b w3bVar4 = (w3b) r7.get(i5);
                    if (w3bVar4.i) {
                        if (t3bVar3.b) {
                            w3bVar = (w3b) r7.get(i5);
                            break;
                        }
                    } else {
                        if (!t3bVar3.b && w3bVar4.j == t3bVar3.c) {
                            w3bVar = (w3b) r7.get(i5);
                            break;
                        }
                    }
                }
                if (w3bVar != null) {
                    r7.remove(w3bVar);
                    w3bVar.k.I();
                    arrayList2.add(w3bVar);
                }
            }
            if (w3bVar == null) {
                w3bVar = new w3b(this, t3bVar3.b, t3bVar3.c);
                w3bVar.d.e(r8, 0.0f);
                arrayList2.add(w3bVar);
                w3bVar.c.e(r8, (arrayList3.size() - r8) - i3);
            }
            x3b x3bVar = w3bVar.w;
            y3b y3bVar = x3bVar.w;
            w3bVar.a = (arrayList3.size() - r8) - i3;
            long j = t3bVar3.d;
            Paint paint = w3bVar.h;
            w3bVar.o = new mob(h3b.T0("⭐️".concat(xd6.E(j, ',')), 0.85f, gn2VarArr), 12.0f, hl.o1("fonts/num.otf"));
            boolean z2 = x3bVar.c;
            int i6 = y3bVar.m1;
            if (z2) {
                int i7 = (int) j;
                w3bVar.f = new LinearGradient(0.0f, 0.0f, 0.0f, hl.M(16.0f), new int[]{gi5.b(i6, i7, 4), gi5.b(i6, i7, 3)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                w3bVar.r = fn2.f(0.5f, gi5.b(i6, i7, 4), gi5.b(i6, i7, 3));
                paint.setShader(w3bVar.f);
            } else {
                paint.setShader(null);
                w3bVar.r = -1002750;
                paint.setColor(-1002750);
            }
            Drawable drawable = w3bVar.s;
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(w3bVar.r, PorterDuff.Mode.SRC_IN));
            }
            if (this.c) {
                int i8 = i3 + 1;
                w3bVar.v = i8;
                w3bVar.u = new mob(String.valueOf(i8), 10.0f, hl.o1("fonts/num.otf"));
                if (i8 > 0 && w3bVar.s == null) {
                    Drawable mutate = x3bVar.getContext().getResources().getDrawable(2131231179).mutate();
                    w3bVar.s = mutate;
                    int i9 = w3bVar.r;
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                    mutate.setColorFilter(new PorterDuffColorFilter(i9, mode));
                    Drawable mutate2 = x3bVar.getContext().getResources().getDrawable(2131231180).mutate();
                    w3bVar.t = mutate2;
                    mutate2.setColorFilter(new PorterDuffColorFilter(xrb.v0(xrb.h5, y3bVar.l1), mode));
                }
            }
            if (t3bVar3.b) {
                w3bVar.b(this.w.y1);
            } else {
                boolean z3 = t3bVar3.a;
                if (!w3bVar.i && w3bVar.p != z3) {
                    w3bVar.p = z3;
                    if (z3) {
                        r2 = null;
                        s = xd6.M0(2131744697, null);
                    } else {
                        r2 = null;
                        s = ig3.s(w3bVar.j);
                    }
                    w3bVar.n = new mob(s, 12.0f, r2);
                    x3bVar.invalidate();
                    i3++;
                    arrayList3 = arrayList;
                    gn2VarArr = r2;
                    r8 = 1;
                }
            }
            r2 = null;
            i3++;
            arrayList3 = arrayList;
            gn2VarArr = r2;
            r8 = 1;
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        Drawable drawable;
        ArrayList arrayList = this.d;
        try {
            int v0 = xrb.v0(xrb.h5, this.w.l1);
            this.f.setColor(v0);
            if (this.a == null || v0 != this.b) {
                this.b = v0;
                this.a = new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                w3b w3bVar = (w3b) arrayList.get(i);
                if (w3bVar != null && (drawable = w3bVar.t) != null) {
                    ColorFilter colorFilter = drawable.getColorFilter();
                    PorterDuffColorFilter porterDuffColorFilter = this.a;
                    if (colorFilter != porterDuffColorFilter) {
                        w3bVar.t.setColorFilter(porterDuffColorFilter);
                    }
                }
            }
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
