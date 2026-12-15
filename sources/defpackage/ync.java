package defpackage;

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;
public final class ync extends znc {
    public final Matrix a;
    public final ArrayList b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public final Matrix j;
    public String k;

    public ync(ync yncVar, pt ptVar) {
        aoc aocVar;
        this.a = new Matrix();
        this.b = new ArrayList();
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = 0.0f;
        this.i = 0.0f;
        Matrix matrix = new Matrix();
        this.j = matrix;
        this.k = null;
        this.c = yncVar.c;
        this.d = yncVar.d;
        this.e = yncVar.e;
        this.f = yncVar.f;
        this.g = yncVar.g;
        this.h = yncVar.h;
        this.i = yncVar.i;
        String str = yncVar.k;
        this.k = str;
        if (str != null) {
            ptVar.put(str, this);
        }
        matrix.set(yncVar.j);
        ArrayList arrayList = yncVar.b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof ync) {
                this.b.add(new ync((ync) obj, ptVar));
            } else {
                if (obj instanceof xnc) {
                    xnc xncVar = (xnc) obj;
                    ?? aocVar2 = new aoc(xncVar);
                    aocVar2.e = 0.0f;
                    aocVar2.g = 1.0f;
                    aocVar2.h = 1.0f;
                    aocVar2.i = 0.0f;
                    aocVar2.j = 1.0f;
                    aocVar2.k = 0.0f;
                    aocVar2.l = Paint.Cap.BUTT;
                    aocVar2.m = Paint.Join.MITER;
                    aocVar2.n = 4.0f;
                    aocVar2.d = xncVar.d;
                    aocVar2.e = xncVar.e;
                    aocVar2.g = xncVar.g;
                    aocVar2.f = xncVar.f;
                    aocVar2.c = xncVar.c;
                    aocVar2.h = xncVar.h;
                    aocVar2.i = xncVar.i;
                    aocVar2.j = xncVar.j;
                    aocVar2.k = xncVar.k;
                    aocVar2.l = xncVar.l;
                    aocVar2.m = xncVar.m;
                    aocVar2.n = xncVar.n;
                    aocVar = aocVar2;
                } else if (obj instanceof wnc) {
                    aocVar = new aoc((wnc) obj);
                } else {
                    vrb.b("Unknown object in the tree!");
                    throw null;
                }
                this.b.add(aocVar);
                Object obj2 = aocVar.b;
                if (obj2 != null) {
                    ptVar.put(obj2, aocVar);
                }
            }
        }
    }

    @Override
    public final boolean a() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i >= arrayList.size()) {
                return false;
            }
            if (((znc) arrayList.get(i)).a()) {
                return true;
            }
            i++;
        }
    }

    @Override
    public final boolean b(int[] iArr) {
        int i = 0;
        boolean z = false;
        while (true) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                z |= ((znc) arrayList.get(i)).b(iArr);
                i++;
            } else {
                return z;
            }
        }
    }

    public final void c() {
        Matrix matrix = this.j;
        matrix.reset();
        matrix.postTranslate(-this.d, -this.e);
        matrix.postScale(this.f, this.g);
        matrix.postRotate(this.c, 0.0f, 0.0f);
        matrix.postTranslate(this.h + this.d, this.i + this.e);
    }

    public String getGroupName() {
        return this.k;
    }

    public Matrix getLocalMatrix() {
        return this.j;
    }

    public float getPivotX() {
        return this.d;
    }

    public float getPivotY() {
        return this.e;
    }

    public float getRotation() {
        return this.c;
    }

    public float getScaleX() {
        return this.f;
    }

    public float getScaleY() {
        return this.g;
    }

    public float getTranslateX() {
        return this.h;
    }

    public float getTranslateY() {
        return this.i;
    }

    public void setPivotX(float f) {
        if (f != this.d) {
            this.d = f;
            c();
        }
    }

    public void setPivotY(float f) {
        if (f != this.e) {
            this.e = f;
            c();
        }
    }

    public void setRotation(float f) {
        if (f != this.c) {
            this.c = f;
            c();
        }
    }

    public void setScaleX(float f) {
        if (f != this.f) {
            this.f = f;
            c();
        }
    }

    public void setScaleY(float f) {
        if (f != this.g) {
            this.g = f;
            c();
        }
    }

    public void setTranslateX(float f) {
        if (f != this.h) {
            this.h = f;
            c();
        }
    }

    public void setTranslateY(float f) {
        if (f != this.i) {
            this.i = f;
            c();
        }
    }

    public ync() {
        this.a = new Matrix();
        this.b = new ArrayList();
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = new Matrix();
        this.k = null;
    }
}
