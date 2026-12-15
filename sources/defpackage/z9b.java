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
public final class z9b extends View implements vxb {
    public PorterDuffColorFilter a;
    public int b;
    public final boolean c;
    public final ArrayList d;
    public final ArrayList e;
    public final Paint f;
    public final gn h;
    public float n;
    public y9b r;
    public xmc s;
    public final aab w;

    public z9b(aab aabVar, Context context, boolean z) {
        super(context);
        this.w = aabVar;
        this.d = new ArrayList();
        this.e = new ArrayList();
        Paint paint = new Paint(1);
        this.f = paint;
        this.h = new gn(this, 0L, 320L, f73.h);
        this.c = z;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(bm.M(3.0f));
        paint.setColor(cyb.u0(cyb.b5, aabVar.h1));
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
            ((y9b) arrayList2.get(i)).a(canvas);
            i++;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((y9b) arrayList.get(i2)).a(canvas);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i < arrayList.size()) {
                ((y9b) arrayList.get(i)).k.I();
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
                ((y9b) arrayList.get(i)).k.K();
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        y9b y9bVar;
        xmc xmcVar;
        if (motionEvent.getAction() == 0) {
            y9b y9bVar2 = this.r;
            if (y9bVar2 != null) {
                y9bVar2.q.c(false);
            }
            this.r = null;
            int i = 0;
            while (true) {
                ArrayList arrayList = this.d;
                if (i >= arrayList.size()) {
                    break;
                } else if (((y9b) arrayList.get(i)).b.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.r = (y9b) arrayList.get(i);
                    break;
                } else {
                    i++;
                }
            }
            y9b y9bVar3 = this.r;
            if (y9bVar3 != null) {
                y9bVar3.q.c(true);
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (motionEvent.getAction() == 1 && (y9bVar = this.r) != null && !y9bVar.p && y9bVar.b.contains(motionEvent.getX(), motionEvent.getY()) && (xmcVar = this.s) != null) {
                xmcVar.a(Long.valueOf(this.r.j));
            }
            y9b y9bVar4 = this.r;
            if (y9bVar4 != null) {
                y9bVar4.q.c(false);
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
                y9b y9bVar = (y9b) arrayList.get(i);
                if (y9bVar.i) {
                    y9bVar.b(j);
                    return;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public void setOnSenderClickListener(xmc xmcVar) {
        this.s = xmcVar;
    }

    public void setSenders(ArrayList<v9b> arrayList) {
        ArrayList arrayList2;
        ip2[] ip2VarArr;
        ?? r7;
        ?? r8;
        y9b y9bVar;
        ?? r2;
        String s;
        ArrayList<v9b> arrayList3 = arrayList;
        int i = 0;
        while (true) {
            arrayList2 = this.d;
            int size = arrayList2.size();
            ip2VarArr = null;
            v9b v9bVar = null;
            r7 = this.e;
            r8 = 1;
            if (i >= size) {
                break;
            }
            y9b y9bVar2 = (y9b) arrayList2.get(i);
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                v9b v9bVar2 = arrayList3.get(i2);
                boolean z = v9bVar2.b;
                if ((z && y9bVar2.i) || (!y9bVar2.i && !z && v9bVar2.c == y9bVar2.j)) {
                    v9bVar = arrayList3.get(i2);
                    break;
                }
            }
            if (v9bVar == null) {
                y9bVar2.k.K();
                arrayList2.remove(i);
                i--;
                y9bVar2.a = -1;
                r7.add(y9bVar2);
            }
            i++;
        }
        int i3 = 0;
        while (i3 < arrayList3.size()) {
            v9b v9bVar3 = arrayList3.get(i3);
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                y9b y9bVar3 = (y9b) arrayList2.get(i4);
                if (y9bVar3.i) {
                    if (v9bVar3.b) {
                        y9bVar = (y9b) arrayList2.get(i4);
                        break;
                    }
                } else {
                    if (!v9bVar3.b && y9bVar3.j == v9bVar3.c) {
                        y9bVar = (y9b) arrayList2.get(i4);
                        break;
                    }
                }
            }
            y9bVar = ip2VarArr;
            if (y9bVar == null) {
                for (int i5 = 0; i5 < r7.size(); i5++) {
                    y9b y9bVar4 = (y9b) r7.get(i5);
                    if (y9bVar4.i) {
                        if (v9bVar3.b) {
                            y9bVar = (y9b) r7.get(i5);
                            break;
                        }
                    } else {
                        if (!v9bVar3.b && y9bVar4.j == v9bVar3.c) {
                            y9bVar = (y9b) r7.get(i5);
                            break;
                        }
                    }
                }
                if (y9bVar != null) {
                    r7.remove(y9bVar);
                    y9bVar.k.I();
                    arrayList2.add(y9bVar);
                }
            }
            if (y9bVar == null) {
                y9bVar = new y9b(this, v9bVar3.b, v9bVar3.c);
                y9bVar.d.e(r8, 0.0f);
                arrayList2.add(y9bVar);
                y9bVar.c.e(r8, (arrayList3.size() - r8) - i3);
            }
            z9b z9bVar = y9bVar.w;
            aab aabVar = z9bVar.w;
            y9bVar.a = (arrayList3.size() - r8) - i3;
            long j = v9bVar3.d;
            Paint paint = y9bVar.h;
            y9bVar.o = new tub(j9b.V0("⭐️".concat(hi6.E(j, ',')), 0.85f, ip2VarArr), 12.0f, bm.q1("fonts/num.otf"));
            boolean z2 = z9bVar.c;
            int i6 = aabVar.i1;
            if (z2) {
                int i7 = (int) j;
                y9bVar.f = new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(16.0f), new int[]{nm5.b(i6, i7, 4), nm5.b(i6, i7, 3)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                y9bVar.r = hp2.f(0.5f, nm5.b(i6, i7, 4), nm5.b(i6, i7, 3));
                paint.setShader(y9bVar.f);
            } else {
                paint.setShader(null);
                y9bVar.r = -1002750;
                paint.setColor(-1002750);
            }
            Drawable drawable = y9bVar.s;
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(y9bVar.r, PorterDuff.Mode.SRC_IN));
            }
            if (this.c) {
                int i8 = i3 + 1;
                y9bVar.v = i8;
                y9bVar.u = new tub(String.valueOf(i8), 10.0f, bm.q1("fonts/num.otf"));
                if (i8 > 0 && y9bVar.s == null) {
                    Drawable mutate = z9bVar.getContext().getResources().getDrawable(2131231179).mutate();
                    y9bVar.s = mutate;
                    int i9 = y9bVar.r;
                    PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                    mutate.setColorFilter(new PorterDuffColorFilter(i9, mode));
                    Drawable mutate2 = z9bVar.getContext().getResources().getDrawable(2131231180).mutate();
                    y9bVar.t = mutate2;
                    mutate2.setColorFilter(new PorterDuffColorFilter(cyb.u0(cyb.b5, aabVar.h1), mode));
                }
            }
            if (v9bVar3.b) {
                y9bVar.b(this.w.u1);
            } else {
                boolean z3 = v9bVar3.a;
                if (!y9bVar.i && y9bVar.p != z3) {
                    y9bVar.p = z3;
                    if (z3) {
                        r2 = null;
                        s = hi6.M0(2131744608, null);
                    } else {
                        r2 = null;
                        s = si3.s(y9bVar.j);
                    }
                    y9bVar.n = new tub(s, 12.0f, r2);
                    z9bVar.invalidate();
                    i3++;
                    arrayList3 = arrayList;
                    ip2VarArr = r2;
                    r8 = 1;
                }
            }
            r2 = null;
            i3++;
            arrayList3 = arrayList;
            ip2VarArr = r2;
            r8 = 1;
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        Drawable drawable;
        ArrayList arrayList = this.d;
        try {
            int u0 = cyb.u0(cyb.b5, this.w.h1);
            this.f.setColor(u0);
            if (this.a == null || u0 != this.b) {
                this.b = u0;
                this.a = new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                y9b y9bVar = (y9b) arrayList.get(i);
                if (y9bVar != null && (drawable = y9bVar.t) != null) {
                    ColorFilter colorFilter = drawable.getColorFilter();
                    PorterDuffColorFilter porterDuffColorFilter = this.a;
                    if (colorFilter != porterDuffColorFilter) {
                        y9bVar.t.setColorFilter(porterDuffColorFilter);
                    }
                }
            }
            invalidate();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
