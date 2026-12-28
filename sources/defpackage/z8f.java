package defpackage;

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;
public final class z8f extends a9f {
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

    public z8f(z8f z8fVar, bu buVar) {
        b9f b9fVar;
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
        this.c = z8fVar.c;
        this.d = z8fVar.d;
        this.e = z8fVar.e;
        this.f = z8fVar.f;
        this.g = z8fVar.g;
        this.h = z8fVar.h;
        this.i = z8fVar.i;
        String str = z8fVar.k;
        this.k = str;
        if (str != null) {
            buVar.put(str, this);
        }
        matrix.set(z8fVar.j);
        ArrayList arrayList = z8fVar.b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof z8f) {
                this.b.add(new z8f((z8f) obj, buVar));
            } else {
                if (obj instanceof y8f) {
                    y8f y8fVar = (y8f) obj;
                    ?? b9fVar2 = new b9f(y8fVar);
                    b9fVar2.e = 0.0f;
                    b9fVar2.g = 1.0f;
                    b9fVar2.h = 1.0f;
                    b9fVar2.i = 0.0f;
                    b9fVar2.j = 1.0f;
                    b9fVar2.k = 0.0f;
                    b9fVar2.l = Paint.Cap.BUTT;
                    b9fVar2.m = Paint.Join.MITER;
                    b9fVar2.n = 4.0f;
                    b9fVar2.d = y8fVar.d;
                    b9fVar2.e = y8fVar.e;
                    b9fVar2.g = y8fVar.g;
                    b9fVar2.f = y8fVar.f;
                    b9fVar2.c = y8fVar.c;
                    b9fVar2.h = y8fVar.h;
                    b9fVar2.i = y8fVar.i;
                    b9fVar2.j = y8fVar.j;
                    b9fVar2.k = y8fVar.k;
                    b9fVar2.l = y8fVar.l;
                    b9fVar2.m = y8fVar.m;
                    b9fVar2.n = y8fVar.n;
                    b9fVar = b9fVar2;
                } else if (obj instanceof x8f) {
                    b9fVar = new b9f((x8f) obj);
                } else {
                    vce.b("Unknown object in the tree!");
                    throw null;
                }
                this.b.add(b9fVar);
                Object obj2 = b9fVar.b;
                if (obj2 != null) {
                    buVar.put(obj2, b9fVar);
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
            if (((a9f) arrayList.get(i)).a()) {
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
                z |= ((a9f) arrayList.get(i)).b(iArr);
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

    public z8f() {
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
