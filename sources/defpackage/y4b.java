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
public final class y4b extends View implements ssb {
    public PorterDuffColorFilter a;
    public int b;
    public final boolean c;
    public final ArrayList d;
    public final ArrayList e;
    public final Paint f;
    public final lm h;
    public float n;
    public x4b r;
    public phc s;
    public final z4b w;

    public y4b(z4b z4bVar, Context context, boolean z) {
        super(context);
        this.w = z4bVar;
        this.d = new ArrayList();
        this.e = new ArrayList();
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new lm(this, 0L, 320L, q53.h);
        this.c = z;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(gl.M(3.0f));
        paint.setColor(zsb.v0(zsb.h5, z4bVar.h1));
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
            ((x4b) arrayList2.get(i)).a(canvas);
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((x4b) arrayList.get(i2)).a(canvas);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i < arrayList.size()) {
                ((x4b) arrayList.get(i)).k.I();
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
                ((x4b) arrayList.get(i)).k.K();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        x4b x4bVar;
        phc phcVar;
        if (motionEvent.getAction() == 0) {
            x4b x4bVar2 = this.r;
            if (x4bVar2 != null) {
                x4bVar2.q.c(false);
            }
            this.r = null;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i >= arrayList.size()) {
                    break;
                } else if (((x4b) arrayList.get(i)).b.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.r = (x4b) arrayList.get(i);
                    break;
                } else {
                    i++;
                }
            }
            x4b x4bVar3 = this.r;
            if (x4bVar3 != null) {
                x4bVar3.q.c(true);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1 && (x4bVar = this.r) != null && !x4bVar.p && x4bVar.b.contains(motionEvent.getX(), motionEvent.getY()) && (phcVar = this.s) != null) {
                phcVar.a(Long.valueOf(this.r.j));
            }
            x4b x4bVar4 = this.r;
            if (x4bVar4 != null) {
                x4bVar4.q.c(false);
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
                x4b x4bVar = (x4b) arrayList.get(i);
                if (x4bVar.i) {
                    x4bVar.b(j);
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public void setOnSenderClickListener(phc phcVar) {
        this.s = phcVar;
    }

    public void setSenders(ArrayList<u4b> arrayList) {
        ArrayList arrayList2;
        zn2[] zn2VarArr;
        ?? r7;
        ?? r8;
        x4b x4bVar;
        ?? r2;
        String s;
        ArrayList<u4b> arrayList3 = arrayList;
        int i = 0;
        while (true) {
            arrayList2 = this.d;
            int size = arrayList2.size();
            zn2VarArr = null;
            u4b u4bVar = null;
            r7 = this.e;
            r8 = 1;
            if (i >= size) {
                break;
            }
            x4b x4bVar2 = (x4b) arrayList2.get(i);
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                u4b u4bVar2 = arrayList3.get(i2);
                boolean z = u4bVar2.b;
                if ((z && x4bVar2.i) || (!x4bVar2.i && !z && u4bVar2.c == x4bVar2.j)) {
                    u4bVar = arrayList3.get(i2);
                    break;
                }
            }
            if (u4bVar == null) {
                x4bVar2.k.K();
                arrayList2.remove(i);
                i--;
                x4bVar2.a = -1;
                r7.add(x4bVar2);
            }
            i++;
        }
        int i3 = 0;
        while (i3 < arrayList3.size()) {
            u4b u4bVar3 = arrayList3.get(i3);
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                x4b x4bVar3 = (x4b) arrayList2.get(i4);
                if (x4bVar3.i) {
                    if (u4bVar3.b) {
                        x4bVar = (x4b) arrayList2.get(i4);
                        break;
                    }
                } else {
                    if (!u4bVar3.b && x4bVar3.j == u4bVar3.c) {
                        x4bVar = (x4b) arrayList2.get(i4);
                        break;
                    }
                }
            }
            x4bVar = zn2VarArr;
            if (x4bVar == null) {
                for (int i5 = 0; i5 < r7.size(); i5++) {
                    x4b x4bVar4 = (x4b) r7.get(i5);
                    if (x4bVar4.i) {
                        if (u4bVar3.b) {
                            x4bVar = (x4b) r7.get(i5);
                            break;
                        }
                    } else {
                        if (!u4bVar3.b && x4bVar4.j == u4bVar3.c) {
                            x4bVar = (x4b) r7.get(i5);
                            break;
                        }
                    }
                }
                if (x4bVar != null) {
                    r7.remove(x4bVar);
                    x4bVar.k.I();
                    arrayList2.add(x4bVar);
                }
            }
            if (x4bVar == null) {
                x4bVar = new x4b(this, u4bVar3.b, u4bVar3.c);
                x4bVar.d.e(r8, 0.0f);
                arrayList2.add(x4bVar);
                x4bVar.c.e(r8, (arrayList3.size() - r8) - i3);
            }
            y4b y4bVar = x4bVar.w;
            z4b z4bVar = y4bVar.w;
            x4bVar.a = (arrayList3.size() - r8) - i3;
            long j = u4bVar3.d;
            Paint paint = x4bVar.h;
            x4bVar.o = new ppb(i4b.T0("⭐️".concat(ue6.E(j, ',')), 0.85f, zn2VarArr), 12.0f, gl.o1("fonts/num.otf"));
            boolean z2 = y4bVar.c;
            int i6 = z4bVar.i1;
            if (z2) {
                int i7 = (int) j;
                x4bVar.f = new LinearGradient(0.0f, 0.0f, 0.0f, gl.M(16.0f), new int[]{dj5.b(i6, i7, 4), dj5.b(i6, i7, 3)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                x4bVar.r = yn2.f(0.5f, dj5.b(i6, i7, 4), dj5.b(i6, i7, 3));
                paint.setShader(x4bVar.f);
            } else {
                paint.setShader(null);
                x4bVar.r = -1002750;
                paint.setColor(-1002750);
            }
            Drawable drawable = x4bVar.s;
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(x4bVar.r, PorterDuff.Mode.SRC_IN));
            }
            if (this.c) {
                int i8 = i3 + 1;
                x4bVar.v = i8;
                x4bVar.u = new ppb(String.valueOf(i8), 10.0f, gl.o1("fonts/num.otf"));
                if (i8 > 0 && x4bVar.s == null) {
                    Drawable mutate = y4bVar.getContext().getResources().getDrawable(2131231179).mutate();
                    x4bVar.s = mutate;
                    int i9 = x4bVar.r;
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                    mutate.setColorFilter(new PorterDuffColorFilter(i9, mode));
                    Drawable mutate2 = y4bVar.getContext().getResources().getDrawable(2131231180).mutate();
                    x4bVar.t = mutate2;
                    mutate2.setColorFilter(new PorterDuffColorFilter(zsb.v0(zsb.h5, z4bVar.h1), mode));
                }
            }
            if (u4bVar3.b) {
                x4bVar.b(this.w.u1);
            } else {
                boolean z3 = u4bVar3.a;
                if (!x4bVar.i && x4bVar.p != z3) {
                    x4bVar.p = z3;
                    if (z3) {
                        r2 = null;
                        s = ue6.M0(2131744697, null);
                    } else {
                        r2 = null;
                        s = bh3.s(x4bVar.j);
                    }
                    x4bVar.n = new ppb(s, 12.0f, r2);
                    y4bVar.invalidate();
                    i3++;
                    arrayList3 = arrayList;
                    zn2VarArr = r2;
                    r8 = 1;
                }
            }
            r2 = null;
            i3++;
            arrayList3 = arrayList;
            zn2VarArr = r2;
            r8 = 1;
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        Drawable drawable;
        ArrayList arrayList = this.d;
        try {
            int v0 = zsb.v0(zsb.h5, this.w.h1);
            this.f.setColor(v0);
            if (this.a == null || v0 != this.b) {
                this.b = v0;
                this.a = new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                x4b x4bVar = (x4b) arrayList.get(i);
                if (x4bVar != null && (drawable = x4bVar.t) != null) {
                    ColorFilter colorFilter = drawable.getColorFilter();
                    PorterDuffColorFilter porterDuffColorFilter = this.a;
                    if (colorFilter != porterDuffColorFilter) {
                        x4bVar.t.setColorFilter(porterDuffColorFilter);
                    }
                }
            }
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
